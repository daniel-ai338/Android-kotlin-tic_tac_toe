from rest_framework import generics, permissions, status
from rest_framework.response import Response
from rest_framework.views import APIView
from .models import Room
from .serializers import RoomSerializer, RoomCreateSerializer


class RoomListView(generics.ListAPIView):
    serializer_class = RoomSerializer
    permission_classes = [permissions.IsAuthenticated]

    def get_queryset(self):
        return Room.objects.filter(status=Room.STATUS_WAITING).exclude(host=self.request.user).order_by('-created_at')


class RoomPlayingListView(generics.ListAPIView):
    serializer_class = RoomSerializer
    permission_classes = [permissions.IsAuthenticated]

    def get_queryset(self):
        return Room.objects.filter(status=Room.STATUS_PLAYING).order_by('-created_at')


class RoomCreateView(generics.CreateAPIView):
    serializer_class = RoomCreateSerializer
    permission_classes = [permissions.IsAuthenticated]

    def perform_create(self, serializer):
        serializer.save(host=self.request.user)

    def create(self, request, *args, **kwargs):
        serializer = self.get_serializer(data=request.data)
        serializer.is_valid(raise_exception=True)
        self.perform_create(serializer)
        room = Room.objects.get(pk=serializer.instance.pk)
        return Response(RoomSerializer(room).data, status=status.HTTP_201_CREATED)


class RoomJoinView(APIView):
    permission_classes = [permissions.IsAuthenticated]

    def post(self, request, pk):
        try:
            room = Room.objects.get(pk=pk, status=Room.STATUS_WAITING)
        except Room.DoesNotExist:
            return Response({'detail': 'Room not found or not available.'}, status=status.HTTP_404_NOT_FOUND)

        if room.host == request.user:
            return Response({'detail': 'You are the host of this room.'}, status=status.HTTP_400_BAD_REQUEST)

        if room.is_full:
            return Response({'detail': 'Room is full.'}, status=status.HTTP_400_BAD_REQUEST)

        room.guest = request.user
        room.status = Room.STATUS_PLAYING
        room.save()
        return Response(RoomSerializer(room).data)


class RoomDetailView(generics.RetrieveAPIView):
    serializer_class = RoomSerializer
    permission_classes = [permissions.IsAuthenticated]
    queryset = Room.objects.all()
