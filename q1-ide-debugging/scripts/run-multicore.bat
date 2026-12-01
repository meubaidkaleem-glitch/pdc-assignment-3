@echo off
REM Compile and run DebugSum on the multicore device (4 processes).
if "%MPJ_HOME%"=="" (
  echo MPJ_HOME is not set
  exit /b 1
)
if not exist bin mkdir bin
javac -cp "%MPJ_HOME%\lib\mpj.jar" -d bin src\DebugSum.java || exit /b 1
cd bin
call mpjrun.bat -np 4 -dev multicore DebugSum
cd ..
