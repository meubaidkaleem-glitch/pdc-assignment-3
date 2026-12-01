@echo off
REM Compile and run PingPong with 2 processes on the multicore device.
if not exist bin mkdir bin
javac -cp "%MPJ_HOME%\lib\mpj.jar" -d bin src\PingPong.java || exit /b 1
cd bin
call mpjrun.bat -np 2 -dev multicore PingPong
cd ..
