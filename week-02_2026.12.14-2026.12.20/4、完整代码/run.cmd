@echo off
setlocal
cd /d "%~dp0"
chcp 65001 >nul
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" set "PATH=%JAVA_HOME%\bin;%PATH%"
if exist "%ProgramFiles%\Java\jdk-21\bin\javac.exe" set "PATH=%ProgramFiles%\Java\jdk-21\bin;%PATH%"
where javac >nul 2>&1 || (echo JDK 21 required & exit /b 1)
set "OUT=build\complete"
if not exist "%OUT%" mkdir "%OUT%"
javac --release 21 -encoding UTF-8 -d "%OUT%" src\com\itheima\App.java src\com\itheima\bean\*.java src\com\itheima\ui\*.java checks\Check.java
if errorlevel 1 exit /b 1
set "MAIN=com.itheima.App"
if /i "%~1"=="check" set "MAIN=Check"
java -ea -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp "%OUT%" %MAIN%
exit /b %errorlevel%
