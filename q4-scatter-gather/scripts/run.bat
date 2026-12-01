@echo off
REM Compile and run ScatterGather with 4 processes on the multicore device.
if not exist bin mkdir bin
javac -cp "%MPJ_HOME%\lib\mpj.jar" -d bin src\ScatterGather.java || exit /b 1
cd bin
call mpjrun.bat -np 4 -dev multicore ScatterGather
cd ..
