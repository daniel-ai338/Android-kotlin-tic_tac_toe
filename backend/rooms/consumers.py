import json
from channels.generic.websocket import AsyncWebsocketConsumer
from channels.db import database_sync_to_async
from .models import Room
from games.models import Game, Move


class GameConsumer(AsyncWebsocketConsumer):
    async def connect(self):
        self.room_id = self.scope['url_route']['kwargs']['room_id']
        self.room_group_name = f'game_{self.room_id}'
        self.user = await self.get_authenticated_user()

        if self.user is None:
            await self.close(code=4001)
            return

        await self.channel_layer.group_add(self.room_group_name, self.channel_name)
        await self.accept()

        game_state = await self.get_game_state()
        await self.send(text_data=json.dumps({'type': 'game_state', 'data': game_state}))

    async def disconnect(self, close_code):
        await self.channel_layer.group_discard(self.room_group_name, self.channel_name)

    async def receive(self, text_data):
        data = json.loads(text_data)
        msg_type = data.get('type')

        if msg_type == 'make_move':
            await self.handle_move(data.get('position'))

    async def handle_move(self, position):
        result = await self.apply_move(position)
        if result.get('error'):
            await self.send(text_data=json.dumps({'type': 'error', 'message': result['error']}))
            return

        await self.channel_layer.group_send(
            self.room_group_name,
            {'type': 'game_update', 'data': result}
        )

    async def game_update(self, event):
        await self.send(text_data=json.dumps({'type': 'game_update', 'data': event['data']}))

    @database_sync_to_async
    def get_authenticated_user(self):
        # Try JWT from query string first, then fall back to scope user
        from urllib.parse import parse_qs
        query_string = self.scope.get('query_string', b'').decode()
        params = parse_qs(query_string)
        token_list = params.get('token', [])

        if token_list:
            try:
                from rest_framework_simplejwt.tokens import AccessToken
                from accounts.models import User
                token = AccessToken(token_list[0])
                return User.objects.get(id=token['user_id'])
            except Exception:
                return None

        # Fall back to session/header auth
        user = self.scope.get('user')
        if user and user.is_authenticated:
            return user
        return None

    @database_sync_to_async
    def get_game_state(self):
        try:
            room = Room.objects.select_related('host', 'guest').get(pk=self.room_id)
            game, _ = Game.objects.get_or_create(room=room)
            return game.to_dict()
        except Room.DoesNotExist:
            return {}

    @database_sync_to_async
    def apply_move(self, position):
        try:
            room = Room.objects.select_related('host', 'guest').get(pk=self.room_id)
            game, _ = Game.objects.get_or_create(room=room)

            if game.status != Game.STATUS_ONGOING:
                return {'error': 'Game is not ongoing.'}

            if self.user == room.host:
                symbol = 'X'
            elif self.user == room.guest:
                symbol = 'O'
            else:
                return {'error': 'You are not a player in this room.'}

            if game.current_turn != symbol:
                return {'error': 'Not your turn.'}

            board = list(game.board_state)
            if position < 0 or position > 8 or board[position] != '-':
                return {'error': 'Invalid move.'}

            board[position] = symbol
            game.board_state = ''.join(board)
            Move.objects.create(game=game, player=self.user, position=position, symbol=symbol)

            winner = self._check_winner(board)
            if winner:
                game.status = Game.STATUS_FINISHED
                game.winner = self.user
                self._update_stats(room, winner)
            elif '-' not in board:
                game.status = Game.STATUS_DRAW
                self._update_draw_stats(room)
            else:
                game.current_turn = 'O' if symbol == 'X' else 'X'

            game.save()
            return game.to_dict()
        except Exception as e:
            return {'error': str(e)}

    def _check_winner(self, board):
        wins = [(0,1,2),(3,4,5),(6,7,8),(0,3,6),(1,4,7),(2,5,8),(0,4,8),(2,4,6)]
        for a, b, c in wins:
            if board[a] != '-' and board[a] == board[b] == board[c]:
                return board[a]
        return None

    def _update_stats(self, room, winner_symbol):
        if winner_symbol == 'X':
            room.host.wins += 1
            room.host.save()
            if room.guest:
                room.guest.losses += 1
                room.guest.save()
        else:
            if room.guest:
                room.guest.wins += 1
                room.guest.save()
            room.host.losses += 1
            room.host.save()
        room.status = Room.STATUS_FINISHED
        room.save()

    def _update_draw_stats(self, room):
        room.host.draws += 1
        room.host.save()
        if room.guest:
            room.guest.draws += 1
            room.guest.save()
        room.status = Room.STATUS_FINISHED
        room.save()
