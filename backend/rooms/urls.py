from django.urls import path
from .views import RoomListView, RoomCreateView, RoomJoinView, RoomDetailView

urlpatterns = [
    path('', RoomListView.as_view(), name='room-list'),
    path('create/', RoomCreateView.as_view(), name='room-create'),
    path('<int:pk>/', RoomDetailView.as_view(), name='room-detail'),
    path('<int:pk>/join/', RoomJoinView.as_view(), name='room-join'),
]
