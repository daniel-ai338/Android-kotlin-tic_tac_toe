@echo off
echo ========================================
echo  TicTacToe Backend - Admin Launcher
echo ========================================

echo [1/2] Opening firewall port 8000...
netsh advfirewall firewall delete rule name="TicTacToe Backend 8000" >nul 2>&1
netsh advfirewall firewall add rule name="TicTacToe Backend 8000" dir=in action=allow protocol=TCP localport=8000
echo Port 8000 firewall rule applied.

echo [2/2] Starting backend server...
cd /d "D:\Android Studio\kiro\backend"
venv\Scripts\daphne.exe -b 0.0.0.0 -p 8000 config.asgi:application
