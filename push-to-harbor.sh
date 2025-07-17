#!/bin/bash

# Harbor Docker Push Script for Unified Console AI Admin Automation Framework
# This script builds and pushes the Docker image to Harbor registry

set -e  # Exit on any error

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Harbor Configuration
HARBOR_HOST="docker-registry.devops.gupshup.me"
HARBOR_PROJECT="testautomationprod/ai-admin-automation-prod"
HARBOR_USERNAME="manoj.kr"
HARBOR_PASSWORD="Gup\$hup.i0"

# Image Configuration
IMAGE_NAME="unified-console-ai-admin"
TAG="latest"
PLATFORM="linux/amd64"
FULL_IMAGE_NAME="${IMAGE_NAME}:${TAG}"
HARBOR_IMAGE_NAME="${HARBOR_HOST}/${HARBOR_PROJECT}/${FULL_IMAGE_NAME}"

# TestMo Configuration
TESTMO_COOKIES=""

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
    echo "  -h, --help                    Show this help message"
    echo "  -u, --username USERNAME       Harbor username"
    echo "  -p, --password PASSWORD      Harbor password"
    echo "  -t, --tag TAG                 Image tag (default: latest)"
    echo "  -c, --cookies COOKIES        TestMo cookies string"
    echo "  --platform PLATFORM          Platform (default: linux/amd64)"
    echo "  --build-only                  Only build, don't push"
    echo "  --push-only                   Only push existing image"
    echo "  --no-login                    Skip Harbor login"
    echo ""
    echo "Environment Variables:"
    echo "  HARBOR_USERNAME               Harbor username"
    echo "  HARBOR_PASSWORD               Harbor password"
    echo "  TESTMO_COOKIES                TestMo cookies"
    echo ""
    echo "Examples:"
    echo "  $0 -u myuser -p mypass"
    echo "  $0 -u myuser -p mypass -t v1.0.0"
    echo "  $0 -c \"testmo_mix=...; testmo_session=...\""
    echo "  $0 --build-only"
    echo "  $0 --push-only"
    echo ""
    echo "Note: If credentials are not provided, the script will prompt for them"
}

# Function to check if Docker is running
check_docker() {
    if ! docker info > /dev/null 2>&1; then
        print_error "Docker is not running. Please start Docker and try again."
        exit 1
    fi
    print_success "Docker is running"
}

# Function to check if buildx is available
check_buildx() {
    if ! docker buildx version > /dev/null 2>&1; then
        print_warning "Docker Buildx not available. Installing..."
        docker buildx install
    fi
    print_success "Docker Buildx is available"
}

# Function to get Harbor credentials
get_harbor_credentials() {
    if [ -z "$HARBOR_USERNAME" ]; then
        read -p "Enter Harbor username: " HARBOR_USERNAME
    fi
    
    if [ -z "$HARBOR_PASSWORD" ]; then
        read -s -p "Enter Harbor password: " HARBOR_PASSWORD
        echo ""
    fi
    
    if [ -z "$HARBOR_USERNAME" ] || [ -z "$HARBOR_PASSWORD" ]; then
        print_error "Harbor credentials are required"
        exit 1
    fi
}

# Function to login to Harbor
login_to_harbor() {
    if [ "$SKIP_LOGIN" = true ]; then
        print_warning "Skipping Harbor login"
        return 0
    fi
    
    print_status "Logging in to Harbor registry..."
    echo "$HARBOR_PASSWORD" | docker login "$HARBOR_HOST" -u "$HARBOR_USERNAME" --password-stdin
    
    if [ $? -eq 0 ]; then
        print_success "Successfully logged in to Harbor"
    else
        print_error "Failed to login to Harbor"
        exit 1
    fi
}

# Function to build the Docker image
build_image() {
    print_status "Building Docker image..."
    print_status "Platform: $PLATFORM"
    print_status "Image: $FULL_IMAGE_NAME"
    print_status "Harbor Image: $HARBOR_IMAGE_NAME"
    
    if [ -n "$TESTMO_COOKIES" ]; then
        print_status "TestMo cookies provided (length: ${#TESTMO_COOKIES} characters)"
    fi
    
    # Build the image
    docker buildx build \
        --platform "$PLATFORM" \
        --tag "$FULL_IMAGE_NAME" \
        --tag "$HARBOR_IMAGE_NAME" \
        --file Dockerfile \
        --build-arg TESTMO_COOKIES="$TESTMO_COOKIES" \
        --progress=plain \
        .
    
    if [ $? -eq 0 ]; then
        print_success "Docker image built successfully"
        print_status "Local image: $FULL_IMAGE_NAME"
        print_status "Harbor image: $HARBOR_IMAGE_NAME"
    else
        print_error "Failed to build Docker image"
        exit 1
    fi
}

# Function to push image to Harbor
push_to_harbor() {
    print_status "Pushing image to Harbor..."
    print_status "Target: $HARBOR_IMAGE_NAME"
    
    docker push "$HARBOR_IMAGE_NAME"
    
    if [ $? -eq 0 ]; then
        print_success "Image pushed successfully to Harbor"
        print_status "Image available at: $HARBOR_IMAGE_NAME"
    else
        print_error "Failed to push image to Harbor"
        exit 1
    fi
}

# Function to clean up local image
cleanup_local_image() {
    print_status "Cleaning up local image..."
    docker rmi "$FULL_IMAGE_NAME" 2>/dev/null || print_warning "Local image not found or already removed"
    print_success "Cleanup completed"
}

# Parse command line arguments
BUILD_ONLY=false
PUSH_ONLY=false
SKIP_LOGIN=false

while [[ $# -gt 0 ]]; do
    case $1 in
        -h|--help)
            show_usage
            exit 0
            ;;
        -u|--username)
            HARBOR_USERNAME="$2"
            shift 2
            ;;
        -p|--password)
            HARBOR_PASSWORD="$2"
            shift 2
            ;;
        -t|--tag)
            TAG="$2"
            FULL_IMAGE_NAME="${IMAGE_NAME}:${TAG}"
            HARBOR_IMAGE_NAME="${HARBOR_HOST}/${HARBOR_PROJECT}/${FULL_IMAGE_NAME}"
            shift 2
            ;;
        -c|--cookies)
            TESTMO_COOKIES="$2"
            shift 2
            ;;
        --platform)
            PLATFORM="$2"
            shift 2
            ;;
        --build-only)
            BUILD_ONLY=true
            shift
            ;;
        --push-only)
            PUSH_ONLY=true
            shift
            ;;
        --no-login)
            SKIP_LOGIN=true
            shift
            ;;
        *)
            print_error "Unknown option: $1"
            show_usage
            exit 1
            ;;
    esac
done

# Main execution
main() {
    print_status "=== Harbor Docker Push Script ==="
    print_status "Harbor Host: $HARBOR_HOST"
    print_status "Harbor Project: $HARBOR_PROJECT"
    print_status "Image Name: $FULL_IMAGE_NAME"
    print_status "Platform: $PLATFORM"
    echo ""
    
    # Check prerequisites
    check_docker
    check_buildx
    
    # Get credentials if not provided
    get_harbor_credentials
    
    # Login to Harbor
    login_to_harbor
    
    # Build image if not push-only
    if [ "$PUSH_ONLY" = false ]; then
        build_image
    fi
    
    # Push image if not build-only
    if [ "$BUILD_ONLY" = false ]; then
        push_to_harbor
    fi
    
    # Cleanup if both build and push completed
    if [ "$BUILD_ONLY" = false ] && [ "$PUSH_ONLY" = false ]; then
        cleanup_local_image
    fi
    
    print_success "=== Harbor push completed successfully ==="
    print_status "Image available at: $HARBOR_IMAGE_NAME"
}

# Run main function
main 