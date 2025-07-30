@echo off
REM Playwright Installation Script for Unified Console AI Admin (Windows)
REM This script installs Playwright browsers and sets up the environment

echo 🚀 Installing Playwright for Unified Console AI Admin...

REM Check if Java 17+ is installed
echo 📋 Checking Java version...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Error: Java is not installed or not in PATH
    echo Please install Java 17+ and try again.
    pause
    exit /b 1
)

for /f "tokens=3" %%g in ('java -version 2^>^&1 ^| findstr /i "version"') do (
    set JAVA_VERSION=%%g
    set JAVA_VERSION=!JAVA_VERSION:"=!
    for /f "tokens=1 delims=." %%a in ("!JAVA_VERSION!") do set JAVA_MAJOR=%%a
)

if !JAVA_MAJOR! lss 17 (
    echo ❌ Error: Java 17 or higher is required. Current version: !JAVA_VERSION!
    echo Please install Java 17+ and try again.
    pause
    exit /b 1
) else (
    echo ✅ Java version check passed: !JAVA_VERSION!
)

REM Check if Maven is installed
echo 📋 Checking Maven installation...
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Error: Maven is not installed or not in PATH
    echo Please install Maven and try again.
    pause
    exit /b 1
) else (
    echo ✅ Maven found
)

REM Navigate to project directory
cd /d "%~dp0"

REM Clean and compile the project
echo 🔨 Compiling the project...
mvn clean compile

if %errorlevel% neq 0 (
    echo ❌ Error: Project compilation failed
    pause
    exit /b 1
)

REM Install Playwright browsers
echo 🌐 Installing Playwright browsers...
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"

if %errorlevel% neq 0 (
    echo ❌ Error: Playwright browser installation failed
    pause
    exit /b 1
)

REM Install specific browsers
echo 🌐 Installing Chromium browser...
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"

echo 🌐 Installing Firefox browser...
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install firefox"

echo 🌐 Installing WebKit browser...
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install webkit"

REM Create necessary directories
echo 📁 Creating necessary directories...
if not exist "test-output\screenshots" mkdir "test-output\screenshots"
if not exist "test-output\videos" mkdir "test-output\videos"
if not exist "test-output\ExtentReports" mkdir "test-output\ExtentReports"
if not exist "target\cucumber-reports" mkdir "target\cucumber-reports"

REM Run a quick test to verify installation
echo 🧪 Running quick verification test...
mvn test -Dcucumber.filter.tags="@Smoke" -Dtest=TestRunner

if %errorlevel% equ 0 (
    echo ✅ Playwright installation and verification completed successfully!
    echo.
    echo 🎉 Setup Summary:
    echo    ✅ Java 17+ installed
    echo    ✅ Maven installed
    echo    ✅ Project compiled
    echo    ✅ Playwright browsers installed
    echo    ✅ Directories created
    echo    ✅ Verification test passed
    echo.
    echo 🚀 You can now run tests using:
    echo    mvn clean test
    echo    mvn clean test -Dcucumber.filter.tags="@Smoke"
    echo    mvn clean test -Denv=qa
    echo.
    echo 📊 Reports will be available in:
    echo    test-output\ExtentReports\ExtentReport.html
    echo    target\cucumber-reports\
) else (
    echo ⚠️  Warning: Verification test failed, but installation completed
    echo You may need to check your configuration or run tests manually
)

echo.
echo 📚 For more information, see:
echo    README.md - Project documentation
echo    MIGRATION_GUIDE.md - Migration details
echo    TECHNICAL_DOCUMENTATION.md - Technical details

pause 