#!/bin/bash

# ARM Docker Build Script for Unified Console AI Admin Automation Framework
# This script builds and runs the ARM-compatible Docker image

set -e  # Exit on any error

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Configuration
IMAGE_NAME="unified-console-ai-admin"
TAG="arm64"
FULL_IMAGE_NAME="${IMAGE_NAME}:${TAG}"

# GitLab configuration (optional)
GITLAB_USER_EMAIL=""
CI_JOB_TOKEN=""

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

# Function to build the Docker image
build_image() {
    local use_gitlab=${1:-false}
    
    print_status "Building ARM64 Docker image..."
    print_status "Image: ${FULL_IMAGE_NAME}"
    
    if [ "$use_gitlab" = true ]; then
        if [ -z "$GITLAB_USER_EMAIL" ] || [ -z "$CI_JOB_TOKEN" ]; then
            print_error "GitLab credentials required for GitLab build"
            print_status "Please set GITLAB_USER_EMAIL and CI_JOB_TOKEN environment variables"
            print_status "Example: GITLAB_USER_EMAIL=your@email.com CI_JOB_TOKEN=your_token ./build-docker.sh build gitlab"
            exit 1
        fi
        
        print_status "Building with GitLab integration..."
        docker buildx build \
            --platform linux/arm64 \
            --tag "${FULL_IMAGE_NAME}" \
            --file Dockerfile \
            --build-arg GITLAB_USER_EMAIL="${GITLAB_USER_EMAIL}" \
            --build-arg CI_JOB_TOKEN="${CI_JOB_TOKEN}" \
            --progress=plain \
            .
    else
        print_status "Building without GitLab integration..."
        docker buildx build \
            --platform linux/arm64 \
            --tag "${FULL_IMAGE_NAME}" \
            --file Dockerfile \
            --progress=plain \
            .
    fi
    
    if [ $? -eq 0 ]; then
        print_success "Docker image built successfully: ${FULL_IMAGE_NAME}"
    else
        print_error "Failed to build Docker image"
        exit 1
    fi
}

# Function to run the Docker container
run_container() {
    local test_tag=${1:-"@sanity"}
    local testmo_enabled=${2:-"false"}
    
    print_status "Running Docker container with test tag: ${test_tag}"
    print_status "TestMo enabled: ${testmo_enabled}"
    
    # Create output directory for reports
    mkdir -p test-output/docker-reports
    
    # Run the container
    docker run --rm \
        --platform linux/arm64 \
        --name "automation-test-$(date +%s)" \
        -v "$(pwd)/test-output/docker-reports:/app/test-output" \
        -e "CUCUMBER_FILTER_TAGS=${test_tag}" \
        -e "TESTMO_ENABLED=${testmo_enabled}" \
        "${FULL_IMAGE_NAME}" \
        mvn test \
        -Dtest=TestRunner \
        -Dcucumber.filter.tags="${test_tag}" \
        -Dtestmo.enabled="${testmo_enabled}"
    
    if [ $? -eq 0 ]; then
        print_success "Tests completed successfully"
        print_status "Reports available in: test-output/docker-reports/"
    else
        print_error "Tests failed"
        exit 1
    fi
}

# Function to run interactive container
run_interactive() {
    print_status "Starting interactive Docker container..."
    
    docker run -it --rm \
        --platform linux/arm64 \
        --name "automation-interactive-$(date +%s)" \
        -v "$(pwd)/test-output/docker-reports:/app/test-output" \
        "${FULL_IMAGE_NAME}" \
        /bin/bash
}

# Function to show usage
show_usage() {
    echo "Usage: $0 [COMMAND] [OPTIONS]"
    echo ""
    echo "Commands:"
    echo "  build [gitlab]              Build the ARM64 Docker image"
    echo "  run [TAG] [TESTMO]          Run tests in Docker container"
    echo "  build-and-run [TAG]         Build and run tests"
    echo "  interactive                  Start interactive container"
    echo "  clean                       Remove Docker image"
    echo "  help                        Show this help message"
    echo ""
    echo "Options:"
    echo "  TAG                         Cucumber tag to run (default: @sanity)"
    echo "  TESTMO                      Enable TestMo integration (true/false, default: false)"
    echo "  gitlab                      Use GitLab build arguments (requires GITLAB_USER_EMAIL and CI_JOB_TOKEN)"
    echo ""
    echo "Environment Variables:"
    echo "  GITLAB_USER_EMAIL           Your GitLab email for private repository access"
    echo "  CI_JOB_TOKEN                Your GitLab Personal Access Token (PAT)"
    echo ""
    echo "Examples:"
    echo "  $0 build"
    echo "  $0 build gitlab"
    echo "  $0 run @regression"
    echo "  $0 run @sanity true"
    echo "  $0 build-and-run @smoke"
    echo "  $0 interactive"
    echo "  $0 clean"
    echo ""
    echo "GitLab Build Example:"
    echo "  GITLAB_USER_EMAIL=your@email.com CI_JOB_TOKEN=your_token $0 build gitlab"
}

# Function to clean up Docker image
clean_image() {
    print_status "Removing Docker image: ${FULL_IMAGE_NAME}"
    docker rmi "${FULL_IMAGE_NAME}" 2>/dev/null || print_warning "Image not found or already removed"
    print_success "Cleanup completed"
}

# Main script logic
main() {
    case "${1:-help}" in
        "build")
            check_docker
            check_buildx
            local use_gitlab=${2:-false}
            build_image "$use_gitlab"
            ;;
        "run")
            check_docker
            local test_tag=${2:-"@sanity"}
            local testmo_enabled=${3:-"false"}
            run_container "$test_tag" "$testmo_enabled"
            ;;
        "build-and-run")
            check_docker
            check_buildx
            build_image false
            local test_tag=${2:-"@sanity"}
            local testmo_enabled=${3:-"false"}
            run_container "$test_tag" "$testmo_enabled"
            ;;
        "interactive")
            check_docker
            run_interactive
            ;;
        "clean")
            clean_image
            ;;
        "help"|*)
            show_usage
            ;;
    esac
}

# Run main function with all arguments
main "$@" 