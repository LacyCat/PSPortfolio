@echo off
setlocal EnableDelayedExpansion

if "%~2"=="" (
    echo Usage: %~nx0 ^<platform first letter^> ^<ID^> [flags...]
    exit /b 1
)

set "P=%~1"
set "P=!P:~0,1!"
set "ID=%~2"

rem ---- uppercase the platform letter (substitution is case-insensitive) ----
for %%A in (A B C D E F G H I J K L M N O P Q R S T U V W X Y Z) do set "P=!P:%%A=%%A!"

rem ---- validate ID (positive integer, no leading zero) ----
echo !ID!| findstr /r "^[1-9][0-9]*$" >nul || (
    echo [ERROR] ID must be a positive integer: !ID!
    exit /b 1
)

rem ---- flags (reserved for later) ----
shift /1
shift /1
:flags
if "%~1"=="" goto flags_done
rem  example: if /i "%~1"=="-c" set "OPT_COPY=1"
shift /1
goto flags
:flags_done

rem ---- ID length ----
set "LEN=0"
:lenloop
if not "!ID:~%LEN%,1!"=="" (
    set /a LEN+=1
    goto lenloop
)

rem ---- level 1: XXXX / XXXXX
rem ---- level 2: first digit + XXX / XXXX
rem ---- level 3 (5 digits only): first two digits + XXX
set "XS="
for /l %%i in (1,1,!LEN!) do set "XS=!XS!X"
set "L2=!ID:~0,1!!XS:~1!"
set "L3="
if !LEN! equ 5 set "L3=!ID:~0,2!!XS:~2!"

rem ---- find the platform folder under source (starts with the letter), else create it ----
set "PDIR="
for /d %%D in (source\*) do (
    set "N=%%~nxD"
    if "!N:~0,1!"=="!P!" if not defined PDIR set "PDIR=!N!"
)
if not defined PDIR set "PDIR=!P!"

set "SRC=src\main\java\Main.java"
if defined L3 (
    set "DST=source\!PDIR!\!XS!\!L2!\!L3!\!ID!"
) else (
    set "DST=source\!PDIR!\!XS!\!L2!\!ID!"
)

if not exist "!SRC!" (
    echo [ERROR] Source not found: !SRC!
    exit /b 1
)

if not exist "!DST!" mkdir "!DST!"

move /y "!SRC!" "!DST!\Main.java" >nul && echo Moved: !SRC! -^> !DST!\Main.java
endlocal