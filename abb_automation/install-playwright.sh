#!/bin/bash

# Playwright Installation Script for Unified Console AI Admin
# This script installs Playwright browsers and sets up the environment

echo "🚀 Installing Playwright for Unified Console AI Admin..."

# Check if Java 17+ is installed
echo "📋 Checking Java version..."
java_version=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2 | cut -d'.' -f1)
if [ "$java_version" -lt 17 ]; then
    echo "❌ Error: Java 17 or higher is required. Current version: $java_version"
    echo "Please install Java 17+ and try again."
    exit 1
else
    echo "✅ Java version check passed: $(java -version 2>&1 | head -n 1)"
fi

# Check if Maven is installed
echo "📋 Checking Maven installation..."
if ! command -v mvn &> /dev/null; then
    echo "❌ Error: Maven is not installed or not in PATH"
    echo "Please install Maven and try again."
    exit 1
else
    echo "✅ Maven found: $(mvn -version | head -n 1)"
fi

# Navigate to project directory
cd "$(dirname "$0")"

# Clean and compile the project
echo "🔨 Compiling the project..."
mvn clean compile

if [ $? -ne 0 ]; then
    echo "❌ Error: Project compilation failed"
    exit 1
fi

# Install Playwright browsers
echo "🌐 Installing Playwright browsers..."
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"

if [ $? -ne 0 ]; then
    echo "❌ Error: Playwright browser installation failed"
    exit 1
fi

# Install specific browsers
echo "🌐 Installing Chromium browser..."
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"

echo "🌐 Installing Firefox browser..."
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install firefox"

echo "🌐 Installing WebKit browser..."
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install webkit"

# Create necessary directories
echo "📁 Creating necessary directories..."
mkdir -p test-output/screenshots
mkdir -p test-output/videos
mkdir -p test-output/ExtentReports
mkdir -p target/cucumber-reports

# Set permissions
chmod -R 755 test-output
chmod -R 755 target

# Run a quick test to verify installation
echo "🧪 Running quick verification test..."
mvn test -Dcucumber.filter.tags="@Smoke" -Dtest=TestRunner

if [ $? -eq 0 ]; then
    echo "✅ Playwright installation and verification completed successfully!"
    echo ""
    echo "🎉 Setup Summary:"
    echo "   ✅ Java 17+ installed"
    echo "   ✅ Maven installed"
    echo "   ✅ Project compiled"
    echo "   ✅ Playwright browsers installed"
    echo "   ✅ Directories created"
    echo "   ✅ Verification test passed"
    echo ""
    echo "🚀 You can now run tests using:"
    echo "   mvn clean test"
    echo "   mvn clean test -Dcucumber.filter.tags=\"@Smoke\""
    echo "   mvn clean test -Denv=qa"
    echo ""
    echo "📊 Reports will be available in:"
    echo "   test-output/ExtentReports/ExtentReport.html"
    echo "   target/cucumber-reports/"
else
    echo "⚠️  Warning: Verification test failed, but installation completed"
    echo "You may need to check your configuration or run tests manually"
fi

echo ""
echo "📚 For more information, see:"
echo "   README.md - Project documentation"
echo "   MIGRATION_GUIDE.md - Migration details"
echo "   TECHNICAL_DOCUMENTATION.md - Technical details" 