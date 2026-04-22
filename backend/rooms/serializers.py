from rest_framework import serializers
from .models import Room
from accounts.serializers import UserProfileSerializer


class RoomSerializer(serializers.ModelSerializer):
    host = UserProfileSerializer(read_only=True)
    guest = UserProfileSerializer(read_only=True)
    is_full = serializers.ReadOnlyField()

    class Meta:
        model = Room
        fields = ('id', 'name', 'host', 'guest', 'status', 'is_full', 'created_at')
        read_only_fields = ('host', 'status', 'created_at')


class RoomCreateSerializer(serializers.ModelSerializer):
    class Meta:
        model = Room
        fields = ('name',)
