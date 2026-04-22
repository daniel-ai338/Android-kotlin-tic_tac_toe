from rest_framework import serializers
from django.contrib.auth.password_validation import validate_password
from .models import User


class RegisterSerializer(serializers.ModelSerializer):
    password = serializers.CharField(write_only=True, validators=[validate_password])
    password2 = serializers.CharField(write_only=True)

    class Meta:
        model = User
        fields = ('username', 'password', 'password2', 'email', 'nickname')

    def validate(self, attrs):
        if attrs['password'] != attrs['password2']:
            raise serializers.ValidationError({'password': 'Passwords do not match.'})
        return attrs

    def create(self, validated_data):
        validated_data.pop('password2')
        user = User.objects.create_user(**validated_data)
        return user


class UserProfileSerializer(serializers.ModelSerializer):
    win_rate = serializers.ReadOnlyField()
    total_games = serializers.ReadOnlyField()

    class Meta:
        model = User
        fields = ('id', 'username', 'nickname', 'email', 'wins', 'losses', 'draws', 'total_games', 'win_rate', 'created_at')
        read_only_fields = ('wins', 'losses', 'draws', 'created_at')
