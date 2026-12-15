
@echo off
setlocal EnableExtensions EnableDelayedExpansion

REM ==========================================
REM Java Compile, Run and Output Automation
REM ==========================================

REM Configure Java JDK
if defined JAVA_HOME (
    set "PATH=%JAVA_HOME%\bin;%PATH%"
)

REM Check Java file argument
if "%~1"=="" (
    echo ERROR: Please provide a Java file name.
    echo Usage: run-java.bat FileName.java
    exit /b 1
)

REM Get Java file details
set "JAVA_FILE=%~f1"
set "JAVA_NAME=%~nx1"
set "CLASS_NAME=%~n1"
set "JAVA_DIR=%~dp1"
set "JAVA_PACKAGE="
set "JAVA_ROOT=%JAVA_DIR%"
set "JAVA_CLASS=%CLASS_NAME%"

REM Check Java file exists
if not exist "%JAVA_FILE%" (
    echo ERROR: Java file not found!
    exit /b 1
)

REM Move to Java file directory
pushd "%JAVA_DIR%"

REM Resolve the package name and classpath root for packaged Java files
for /f "tokens=2" %%P in ('findstr /r /c:"^[ ]*package[ ]" "%JAVA_FILE%"') do set "JAVA_PACKAGE=%%P"
if defined JAVA_PACKAGE for /f "tokens=1 delims=;" %%P in ("!JAVA_PACKAGE!") do set "JAVA_PACKAGE=%%P"
if defined JAVA_PACKAGE (
    set "JAVA_CLASS=%JAVA_PACKAGE%.%CLASS_NAME%"
    set "JAVA_PACKAGE_PATH=!JAVA_PACKAGE:.=\!"
    call set "JAVA_ROOT=%%JAVA_ROOT:!JAVA_PACKAGE_PATH!\=%%"
)

echo.
echo ==========================================
echo STEP 1: Compiling Java File
echo ==========================================

javac -encoding UTF-8 "%JAVA_NAME%"

if errorlevel 1 (
    echo.
    echo COMPILATION FAILED!
    popd
    exit /b 1
)

echo.
echo CLASS FILE GENERATED: %CLASS_NAME%.class

echo.
echo ==========================================
echo STEP 2: Running Java Program
echo ==========================================
echo Main class: %JAVA_CLASS%
echo Classpath root: %JAVA_ROOT%.

java -cp "%JAVA_ROOT%." "%JAVA_CLASS%" > "%JAVA_DIR%output.txt" 2>&1

if errorlevel 1 (
    echo JAVA PROGRAM FAILED!
    echo Check output.txt for details.
    popd
    exit /b 1
)

echo.
echo ==========================================
echo STEP 3: OUTPUT SAVED
echo ==========================================

echo Output saved successfully to output.txt

echo.
echo -------- PROGRAM OUTPUT --------
type output.txt
echo ---------------------------------

popd
endlocal
