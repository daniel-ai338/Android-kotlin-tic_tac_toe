from rest_framework import generics, permissions
from django.db import models
from .models import Game
from .serializers import GameSerializer


class GameHistoryView(generics.ListAPIView):
    serializer_class = GameSerializer
    permission_classes = [permissions.IsAuthenticated]

    def get_queryset(self):
        user = self.request.user
        return Game.objects.filter(
            models.Q(room__host=user) | models.Q(room__guest=user),
            status__in=[Game.STATUS_FINISHED, Game.STATUS_DRAW]
        ).order_by('-updated_at')


class GameDetailView(generics.RetrieveAPIView):
    serializer_class = GameSerializer
    permission_classes = [permissions.IsAuthenticated]
    queryset = Game.objects.all()
