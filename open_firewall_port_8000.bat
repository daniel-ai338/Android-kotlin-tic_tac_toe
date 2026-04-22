@echo off
echo Opening port 8000 for TicTacToe backend...
netsh advfirewall firewall delete rule name="TicTacToe Backend 8000" >nul 2>&1
netsh advfirewall firewall add rule name="TicTacToe Backend 8000" dir=in action=allow protocol=TCP localport=8000
echo Done. Port 8000 is now open for inbound connections.
pause
