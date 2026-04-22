@echo off
setlocal enabledelayedexpansion

echo ============================
echo MCreator Auto Fix Script
echo ============================

set SRC_DIR=src

echo.
echo Fixing setValue generics...

for /r %SRC_DIR% %%f in (*.java) do (
    powershell -Command "(Get-Content '%%f') -replace 'setValue\(([^,]+),\s*([^)]+)\)', 'setValue((Property)$1, (Comparable)$2)' | Set-Content '%%f'"
)

echo.
echo Fixing BlockPos casts...

for /r %SRC_DIR% %%f in (*.java) do (
    powershell -Command "(Get-Content '%%f') -replace 'new BlockPos\(\(int\)\s*([^,]+),\s*\(int\)\s*([^,]+),\s*\(int\)\s*([^)]+)\)', 'BlockPos.containing($1, $2, $3)' | Set-Content '%%f'"
)

echo.
echo Fixing isClientSide...

for /r %SRC_DIR% %%f in (*.java) do (
    powershell -Command "(Get-Content '%%f') -replace '!world\.isClientSide\(\)', 'world instanceof Level level ^&^& !level.isClientSide()' | Set-Content '%%f'"
)

echo.
echo Done!
pause