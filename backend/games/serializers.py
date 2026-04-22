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
    board = serializers.SerializerMethodField()
    host_username = serializers.SerializerMethodField()
    guest_username = serializers.SerializerMethodField()
    room_name = serializers.SerializerMethodField()

    class Meta:
        model = Game
        fields = ('id', 'room', 'room_name', 'board', 'current_turn', 'status',
                  'winner', 'host_username', 'guest_username', 'created_at', 'updated_at')

    def get_board(self, obj):
        return list(obj.board_state)

    def get_host_username(self, obj):
        return obj.room.host.username if obj.room.host else ''

    def get_guest_username(self, obj):
        return obj.room.guest.username if obj.room.guest else None

    def get_room_name(self, obj):
        return obj.room.name
