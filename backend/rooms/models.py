from django.db import models
from accounts.models import User


class Room(models.Model):
    STATUS_WAITING = 'waiting'
    STATUS_PLAYING = 'playing'
    STATUS_FINISHED = 'finished'
    STATUS_CHOICES = [
        (STATUS_WAITING, 'Waiting'),
        (STATUS_PLAYING, 'Playing'),
        (STATUS_FINISHED, 'Finished'),
    ]

    name = models.CharField(max_length=50)
    host = models.ForeignKey(User, on_delete=models.CASCADE, related_name='hosted_rooms')
    guest = models.ForeignKey(User, on_delete=models.SET_NULL, null=True, blank=True, related_name='joined_rooms')
    status = models.CharField(max_length=10, choices=STATUS_CHOICES, default=STATUS_WAITING)
    created_at = models.DateTimeField(auto_now_add=True)

    def __str__(self):
        return f"Room({self.name}) - {self.status}"

    @property
    def is_full(self):
        return self.guest is not None
