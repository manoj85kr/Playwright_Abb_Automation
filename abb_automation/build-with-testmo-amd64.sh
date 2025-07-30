#!/bin/bash

# Build Docker image with TestMo cookies for AMD64
# This script sets the TestMo cookies and builds the Docker image for AMD64 architecture

set -e

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Function to print colored output
print_status() {
    echo -e "${BLUE}[INFO]${NC} $1"
}

print_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

print_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Function to show usage
show_usage() {
    echo "Usage: $0 [OPTIONS]"
    echo ""
    echo "Options:"
    echo "  -h, --help              Show this help message"
    echo "  -c, --cookies COOKIES   TestMo cookies string"
    echo "  -p, --platform PLATFORM Set platform (default: linux/amd64)"
    echo "  --build-only            Only build the image, don't run"
    echo "  --run-only              Only run existing image, don't build"
    echo ""
    echo "Examples:"
    echo "  $0 -c \"testmo_mix=...; testmo_session=...\""
    echo "  $0 --cookies \"your_testmo_cookies_here\""
    echo ""
    echo "Note: If no cookies are provided, the script will prompt for them"
}

# Default values
PLATFORM="linux/amd64"
BUILD_ONLY=false
RUN_ONLY=false
TESTMO_COOKIES=""

# Parse command line arguments
while [[ $# -gt 0 ]]; do
    case $1 in
        -h|--help)
            show_usage
            exit 0
            ;;
        -c|--cookies)
            TESTMO_COOKIES="$2"
            shift 2
            ;;
        -p|--platform)
            PLATFORM="$2"
            shift 2
            ;;
        --build-only)
            BUILD_ONLY=true
            shift
            ;;
        --run-only)
            RUN_ONLY=true
            shift
            ;;
        *)
            print_error "Unknown option: $1"
            show_usage
            exit 1
            ;;
    esac
done

# If no cookies provided, prompt for them
if [ -z "$TESTMO_COOKIES" ]; then
    print_status "No TestMo cookies provided. Please enter them:"
    echo "Example format: testmo_mix={\"treeVisible\":false}; testmo_session=eyJ...; testmo_iframe=eyJ..."
    echo ""
    read -p "Enter TestMo cookies: " TESTMO_COOKIES
    
    if [ -z "$TESTMO_COOKIES" ]; then
        print_error "No cookies provided. Exiting."
        exit 1
    fi
fi

# Export the cookies as environment variable
export TESTMO_COOKIES="$TESTMO_COOKIES"

print_status "Setting TestMo cookies for Docker build (AMD64)"
print_status "Platform: $PLATFORM"
print_status "Cookies length: ${#TESTMO_COOKIES} characters"

# Check if build-docker.sh exists
if [ ! -f "build-docker.sh" ]; then
    print_error "build-docker.sh not found in current directory"
    exit 1
fi

# Make build-docker.sh executable
chmod +x build-docker.sh

print_status "Building Docker image with TestMo cookies for AMD64..."

# Run the build script with specified platform
if [ "$BUILD_ONLY" = true ]; then
    ./build-docker.sh --platform "$PLATFORM" --build-only
elif [ "$RUN_ONLY" = true ]; then
    ./build-docker.sh --platform "$PLATFORM" --run-only
else
    ./build-docker.sh --platform "$PLATFORM"
fi

if [ $? -eq 0 ]; then
    print_success "Docker image built successfully with TestMo cookies for AMD64!"
    if [ "$BUILD_ONLY" = false ]; then
        print_status "Container is running. Use 'docker logs -f playwright-automation-amd64' to view logs"
    fi
else
    print_error "Failed to build Docker image"
    exit 1
fi 