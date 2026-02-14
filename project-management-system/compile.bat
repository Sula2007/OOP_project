@echo off
echo Compiling Project Management System...
cd src
javac app/Main.java
if %errorlevel% == 0 (
    echo.
    echo Compilation successful!
    echo To run the program, type: java app.Main
) else (
    echo.
    echo Compilation failed! Check for errors above.
)
pause
