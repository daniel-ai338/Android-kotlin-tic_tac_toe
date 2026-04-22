# Tic-Tac-Toe — Django + Android

## Backend Setup

### Prerequisites
- Python 3.11+
- PostgreSQL running locally
- Redis running locally (for WebSocket)

### Steps

```bash
cd backend
python -m venv venv
venv\Scripts\activate        # Windows
pip install -r requirements.txt

# Edit .env with your DB credentials
# Then:
python manage.py migrate
python manage.py createsuperuser  # optional
daphne -b 0.0.0.0 -p 8000 config.asgi:application
```

### Install Redis (Windows)
Download from: https://github.com/microsoftarchive/redis/releases
Or use WSL: `sudo apt install redis-server && redis-server`

### Install PostgreSQL
Create a database named `tictactoe_db` and update `.env` accordingly.

---

## Android Setup

1. Open the `android/` folder in Android Studio
2. Update `BASE_URL` and `WS_BASE_URL` in `NetworkModule.kt`:
   - Emulator: `http://10.0.2.2:8000/`
   - Physical device: `http://<your-local-ip>:8000/`
3. Build and run

---

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| POST | /api/accounts/register/ | Register |
| POST | /api/accounts/login/ | Login (JWT) |
| GET  | /api/accounts/profile/ | My profile |
| GET  | /api/accounts/leaderboard/ | Top players |
| GET  | /api/rooms/ | List open rooms |
| POST | /api/rooms/create/ | Create room |
| POST | /api/rooms/{id}/join/ | Join room |
| GET  | /api/games/history/ | My game history |

## WebSocket
`ws://localhost:8000/ws/game/{room_id}/`

Send: `{"type": "make_move", "position": 0-8}`
