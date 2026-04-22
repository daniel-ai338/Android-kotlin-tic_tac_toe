from django.urls import path
from .views import GameHistoryView, GameDetailView

urlpatterns = [
    path('history/', GameHistoryView.as_view(), name='game-history'),
    path('<int:pk>/', GameDetailView.as_view(), name='game-detail'),
]
