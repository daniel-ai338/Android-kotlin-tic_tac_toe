from rest_framework import serializers
from .models import Game, Move
from accounts.serializers import UserProfileSerializer


class MoveSerializer(serializers.ModelSerializer):
    player = UserProfileSerializer(read_only=True)

    class Meta:
        model = Move
        fields = ('id', 'player', 'position', 'symbol', 'created_at')


class GameSerializer(serializers.ModelSerializer):
    winner = UserProfileSerializer(read_only=True)
    moves = MoveSerializer(many=True, read_only=True)
    board = serializers.SerializerMethodField()

    class Meta:
        model = Game
        fields = ('id', 'room', 'board', 'current_turn', 'status', 'winner', 'moves', 'created_at', 'updated_at')

    def get_board(self, obj):
        return list(obj.board_state)
