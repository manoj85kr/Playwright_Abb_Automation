#!/bin/bash

# Docker Build Script for Playwright Automation Framework (ARM64)
# This script builds and runs the Docker image for ARM64 architecture (Apple Silicon)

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

# Default values
IMAGE_NAME="playwright-automation"
TAG="latest"
PLATFORM="linux/arm64"
CONTAINER_NAME="playwright-automation-arm64"
TESTMO_COOKIES=""

# Function to show usage
show_usage() {
    echo "Usage: $0 [OPTIONS]"
    echo ""
    echo "Options:"
    echo "  -h, --help              Show this help message"
    echo "  -i, --image-name NAME   Set image name (default: playwright-automation)"
    echo "  -t, --tag TAG           Set image tag (default: latest)"
    echo "  -p, --platform PLATFORM Set platform (default: linux/arm64)"
    echo "  -c, --container NAME    Set container name (default: playwright-automation-arm64)"
    echo "  -t, --testmo-cookies    TestMo cookies string"
    echo "  --build-only            Only build the image, don't run"
    echo "  --run-only              Only run existing image, don't build"
    echo "  --stop                  Stop and remove the container"
    echo "  --clean                 Remove all related images and containers"
    echo ""
    echo "Examples:"
    echo "  $0                      # Build and run with defaults"
    echo "  $0 --build-only         # Only build the image"
    echo "  $0 --run-only           # Only run existing image"
    echo "  $0 --stop               # Stop the container"
    echo "  $0 --clean              # Clean up everything"
}

# Parse command line arguments
BUILD_ONLY=false
RUN_ONLY=false
STOP_CONTAINER=false
CLEAN_UP=false

while [[ $# -gt 0 ]]; do
    case $1 in
        -h|--help)
            show_usage
            exit 0
            ;;
        -i|--image-name)
            IMAGE_NAME="$2"
            shift 2
            ;;
        -t|--tag)
            TAG="$2"
            shift 2
            ;;
        -p|--platform)
            PLATFORM="$2"
            shift 2
            ;;
        -c|--container)
            CONTAINER_NAME="$2"
            shift 2
            ;;
        -t|--testmo-cookies)
            TESTMO_COOKIES="$2"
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
        --stop)
            STOP_CONTAINER=true
            shift
            ;;
        --clean)
            CLEAN_UP=true
            shift
            ;;
        *)
            print_error "Unknown option: $1"
            show_usage
            exit 1
            ;;
    esac
done

# Function to check if Docker is running
check_docker() {
    if ! docker info > /dev/null 2>&1; then
        print_error "Docker is not running. Please start Docker and try again."
        exit 1
    fi
    print_success "Docker is running"
}

# Function to stop and remove container
stop_container() {
    print_status "Stopping container: $CONTAINER_NAME"
    if docker ps -q -f name="$CONTAINER_NAME" | grep -q .; then
        docker stop "$CONTAINER_NAME"
        docker rm "$CONTAINER_NAME"
        print_success "Container stopped and removed"
    else
        print_warning "Container $CONTAINER_NAME is not running"
    fi
}

# Function to clean up everything
clean_up() {
    print_status "Cleaning up Docker resources"
    
    # Stop and remove container
    stop_container
    
    # Remove image
    if docker images -q "$IMAGE_NAME:$TAG" | grep -q .; then
        docker rmi "$IMAGE_NAME:$TAG"
        print_success "Image removed: $IMAGE_NAME:$TAG"
    else
        print_warning "Image $IMAGE_NAME:$TAG not found"
    fi
    
    # Remove dangling images
    docker image prune -f
    
    print_success "Cleanup completed"
}

# Function to build the image
build_image() {
    print_status "Building Docker image: $IMAGE_NAME:$TAG"
    print_status "Platform: $PLATFORM"
    
    # Create necessary directories
    mkdir -p test-output videos screenshots logs
    
    # Build the image
    docker build \
        --platform "$PLATFORM" \
        --tag "$IMAGE_NAME:$TAG" \
        --build-arg GITLAB_PRIVATE_TOKEN="${GITLAB_PRIVATE_TOKEN:-}" \
        --build-arg CI_JOB_TOKEN="${CI_JOB_TOKEN:-}" \
        --build-arg GITLAB_USER_EMAIL="${GITLAB_USER_EMAIL:-}" \
        --build-arg TESTMO_COOKIES="$TESTMO_COOKIES" \
        .
    
    if [ $? -eq 0 ]; then
        print_success "Image built successfully: $IMAGE_NAME:$TAG"
    else
        print_error "Failed to build image"
        exit 1
    fi
}

# Function to run the container
run_container() {
    print_status "Running container: $CONTAINER_NAME"
    
    # Stop existing container if running
    stop_container
    
    # Run the container
    docker run -d \
        --name "$CONTAINER_NAME" \
        --platform "$PLATFORM" \
        -p 8080:8080 \
        -v "$(pwd)/test-output:/app/test-output" \
        -v "$(pwd)/screenshots:/app/screenshots" \
        -v "$(pwd)/videos:/app/videos" \
        -v "$(pwd)/logs:/app/logs" \
        -v "$(pwd)/src:/app/src" \
        -e TESTMO_COOKIES="$TESTMO_COOKIES" \
        -e audience=oauth-automation \
        -e console_auth_url_ext=https://console-be-da-ext.smsgupshup.dev \
        -e console_auth_url_int=https://console-be-da-int.smsgupshup.dev \
        -e console_password=Gupshup@123 \
        -e console_url=https://console-be-da.smsgupshup.dev \
        -e console_user=eks@gupshup.io \
        -e cucumber.filter.tags="@Api and @Console" \
        -e DB_HOST=wass1-mysql.cluster-cxkqykw4of35.ap-south-1.rds.amazonaws.com \
        -e DB_NAME=wass_console-be-da \
        -e DB_PASSWORD=TheR0ck.2024 \
        -e DB_USERNAME=devops \
        -e environment=console \
        -e HOST=https://console-be-da-ext.smsgupshup.dev \
        -e PHONE_NUMBER=919355044894 \
        -e REDIS_HOST=console-be-da-ec-dev-ec-cluster-ynthlm.serverless.aps1.cache.amazonaws.com \
        -e REDIS_PASSWORD=EawnUmOnd2024012 \
        -e RMQ_HOST=10.232.159.3 \
        -e RMQ_PASSWORD=EawnUmOnd \
        -e RMQ_QUEUE_NAME=k8s-ss-automation-q \
        -e RMQ_USERNAME=rmq_readwrite \
        -e RUN_PRECONDITIONS=true \
        -e SERVICE_HOST=console-be-da-ext.smsgupshup.dev \
        -e PLAYWRIGHT_BROWSERS_PATH=/ms-playwright \
        -e PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD=0 \
        "$IMAGE_NAME:$TAG"
    
    if [ $? -eq 0 ]; then
        print_success "Container started successfully: $CONTAINER_NAME"
        print_status "Container ID: $(docker ps -q -f name=$CONTAINER_NAME)"
        print_status "To view logs: docker logs -f $CONTAINER_NAME"
        print_status "To exec into container: docker exec -it $CONTAINER_NAME /bin/bash"
    else
        print_error "Failed to start container"
        exit 1
    fi
}

# Main execution
main() {
    print_status "Docker Build Script for Playwright Automation Framework"
    print_status "Image: $IMAGE_NAME:$TAG"
    print_status "Platform: $PLATFORM"
    print_status "Container: $CONTAINER_NAME"
    
    # Check Docker
    check_docker
    
    # Handle different modes
    if [ "$CLEAN_UP" = true ]; then
        clean_up
        exit 0
    fi
    
    if [ "$STOP_CONTAINER" = true ]; then
        stop_container
        exit 0
    fi
    
    if [ "$BUILD_ONLY" = true ]; then
        build_image
        exit 0
    fi
    
    if [ "$RUN_ONLY" = true ]; then
        run_container
        exit 0
    fi
    
    # Default: build and run
    build_image
    run_container
    
    print_success "Build and run completed successfully!"
    print_status "Container is running. Use 'docker logs -f $CONTAINER_NAME' to view logs"
}

# Run main function
main "$@" 