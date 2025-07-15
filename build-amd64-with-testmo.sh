#!/bin/bash

# Docker Build Script for Playwright Automation Framework (AMD64) with TestMo Integration
# This script builds and runs the Docker container for AMD64 architecture with TestMo cookies

set -e

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Configuration
IMAGE_NAME="playwright-automation-amd64"
CONTAINER_NAME="playwright-automation-amd64"
PLATFORM="linux/amd64"

echo -e "${BLUE}[INFO] Docker Build Script for Playwright Automation Framework (AMD64) with TestMo${NC}"
echo -e "${BLUE}[INFO] Image: ${IMAGE_NAME}:latest${NC}"
echo -e "${BLUE}[INFO] Platform: ${PLATFORM}${NC}"
echo -e "${BLUE}[INFO] Container: ${CONTAINER_NAME}${NC}"

# Check if Docker is running
if ! docker info > /dev/null 2>&1; then
    echo -e "${RED}[ERROR] Docker is not running. Please start Docker and try again.${NC}"
    exit 1
fi

echo -e "${GREEN}[SUCCESS] Docker is running${NC}"

# Get TestMo cookies from user
echo -e "${YELLOW}[INFO] No TestMo cookies provided. Please enter them:${NC}"
echo -e "${YELLOW}Example format: testmo_mix={\"treeVisible\":false}; testmo_session=eyJ...; testmo_iframe=eyJ...${NC}"
echo ""
read -p "Enter TestMo cookies: " TESTMO_COOKIES

if [ -z "$TESTMO_COOKIES" ]; then
    echo -e "${RED}[ERROR] TestMo cookies are required for this build${NC}"
    exit 1
fi

echo -e "${BLUE}[INFO] Setting TestMo cookies for Docker build (AMD64)${NC}"
echo -e "${BLUE}[INFO] Platform: ${PLATFORM}${NC}"
echo -e "${BLUE}[INFO] Cookies length: ${#TESTMO_COOKIES} characters${NC}"

# Build Docker image with TestMo cookies
echo -e "${BLUE}[INFO] Building Docker image with TestMo cookies for AMD64...${NC}"

docker build \
    --platform ${PLATFORM} \
    --file Dockerfile.amd64 \
    --build-arg TESTMO_COOKIES="${TESTMO_COOKIES}" \
    --tag ${IMAGE_NAME}:latest \
    .

if [ $? -eq 0 ]; then
    echo -e "${GREEN}[SUCCESS] Image built successfully: ${IMAGE_NAME}:latest${NC}"
else
    echo -e "${RED}[ERROR] Failed to build Docker image${NC}"
    exit 1
fi

# Stop and remove existing container if it exists
echo -e "${BLUE}[INFO] Running container: ${CONTAINER_NAME}${NC}"
if docker ps -a --format "table {{.Names}}" | grep -q "^${CONTAINER_NAME}$"; then
    echo -e "${BLUE}[INFO] Stopping container: ${CONTAINER_NAME}${NC}"
    docker stop ${CONTAINER_NAME}
    docker rm ${CONTAINER_NAME}
    echo -e "${GREEN}[SUCCESS] Container stopped and removed${NC}"
fi

# Run the container with TestMo cookies
echo -e "${BLUE}[INFO] Starting container: ${CONTAINER_NAME}${NC}"
CONTAINER_ID=$(docker run -d \
    --name ${CONTAINER_NAME} \
    --platform ${PLATFORM} \
    -e TESTMO_COOKIES="${TESTMO_COOKIES}" \
    -p 8080:8080 \
    -v $(pwd)/test-output:/app/test-output \
    -v $(pwd)/logs:/app/logs \
    ${IMAGE_NAME}:latest)

if [ $? -eq 0 ]; then
    echo -e "${GREEN}[SUCCESS] Container started successfully: ${CONTAINER_NAME}${NC}"
    echo -e "${BLUE}[INFO] Container ID: ${CONTAINER_ID}${NC}"
    echo -e "${BLUE}[INFO] To view logs: docker logs -f ${CONTAINER_NAME}${NC}"
    echo -e "${BLUE}[INFO] To exec into container: docker exec -it ${CONTAINER_NAME} /bin/bash${NC}"
else
    echo -e "${RED}[ERROR] Failed to start container${NC}"
    exit 1
fi

echo -e "${GREEN}[SUCCESS] Build and run completed successfully!${NC}"
echo -e "${BLUE}[INFO] Container is running. Use 'docker logs -f ${CONTAINER_NAME}' to view logs${NC}"
echo -e "${GREEN}[SUCCESS] Docker image built successfully with TestMo cookies for AMD64!${NC}"
echo -e "${BLUE}[INFO] Container is running. Use 'docker logs -f ${CONTAINER_NAME}' to view logs${NC}" 