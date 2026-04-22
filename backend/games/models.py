from django.db import models
from accounts.models import User
from rooms.models import Room


class Game(models.Model):
    STATUS_ONGOING = 'ongoing'
    STATUS_FINISHED = 'finished'
    STATUS_DRAW = 'draw'
    STATUS_CHOICES = [
        (STATUS_ONGOING, 'Ongoing'),
        (STATUS_FINISHED, 'Finished'),
        (STATUS_DRAW, 'Draw'),
    ]

    room = models.OneToOneField(Room, on_delete=models.CASCADE, related_name='game')
    board_state = models.CharField(max_length=9, default='---------')  # 9 cells, '-' = empty
    current_turn = models.CharField(max_length=1, default='X')  # 'X' = host, 'O' = guest
    status = models.CharField(max_length=10, choices=STATUS_CHOICES, default=STATUS_ONGOING)
    winner = models.ForeignKey(User, on_delete=models.SET_NULL, null=True, blank=True, related_name='won_games')
    created_at = models.DateTimeField(auto_now_add=True)
    updated_at = models.DateTimeField(auto_now=True)

    def __str__(self):
        return f"Game in Room({self.room.name})"

    def to_dict(self):
        return {
            'id': self.id,
            'room_id': self.room_id,
            'board': list(self.board_state),
            'current_turn': self.current_turn,
            'status': self.status,
            'winner': self.winner.username if self.winner else None,
            'host': self.room.host.username,
            'guest': self.room.guest.username if self.room.guest else None,
        }


class Move(models.Model):
    game = models.ForeignKey(Game, on_delete=models.CASCADE, related_name='moves')
    player = models.ForeignKey(User, on_delete=models.CASCADE)
    position = models.PositiveSmallIntegerField()  # 0-8
    symbol = models.CharField(max_length=1)  # 'X' or 'O'
    created_at = models.DateTimeField(auto_now_add=True)

    class Meta:
        ordering = ['created_at']
