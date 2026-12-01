@echo off
REM Quick local check of RuntimeInfo on the multicore device with a heap limit.
if not exist bin mkdir bin
javac -cp "%MPJ_HOME%\lib\mpj.jar" -d bin src\RuntimeInfo.java || exit /b 1
cd bin
call mpjrun.bat -np 4 -dev multicore -jvmargs -Xmx512m RuntimeInfo alpha beta
cd ..
