#!/bin/bash

# Quick Harbor Push Script for Unified Console AI Admin
# This script quickly builds and pushes the Docker image to Harbor

set -e

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
NC='\033[0m'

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

echo -e "${BLUE}=== Quick Harbor Push Script ===${NC}"
echo "Harbor Host: $HARBOR_HOST"
echo "Harbor Project: $HARBOR_PROJECT"
echo "Image: $HARBOR_IMAGE_NAME"
echo "Platform: $PLATFORM"
echo ""

# Check Docker
if ! docker info > /dev/null 2>&1; then
    echo -e "${RED}[ERROR] Docker is not running${NC}"
    exit 1
fi

# Build Docker image
echo -e "${BLUE}Building Docker image for AMD64...${NC}"
docker build --platform $PLATFORM -t $FULL_IMAGE_NAME .

# Tag image for Harbor
echo -e "${BLUE}Tagging image for Harbor...${NC}"
docker tag $FULL_IMAGE_NAME $HARBOR_IMAGE_NAME

# Login to Harbor
echo -e "${BLUE}Logging into Harbor...${NC}"
echo $HARBOR_PASSWORD | docker login $HARBOR_HOST -u $HARBOR_USERNAME --password-stdin

if [ $? -ne 0 ]; then
    echo -e "${RED}[ERROR] Failed to login to Harbor${NC}"
    exit 1
fi

echo -e "${GREEN}[SUCCESS] Logged in to Harbor${NC}"

# Push to Harbor
echo -e "${BLUE}Pushing image to Harbor...${NC}"
docker push $HARBOR_IMAGE_NAME

if [ $? -ne 0 ]; then
    echo -e "${RED}[ERROR] Failed to push image to Harbor${NC}"
    exit 1
fi

echo -e "${GREEN}[SUCCESS] Image pushed successfully to Harbor!${NC}"
echo -e "${BLUE}[INFO] Image available at: $HARBOR_IMAGE_NAME${NC}"

# Cleanup local image
echo -e "${BLUE}[INFO] Cleaning up local image...${NC}"
docker rmi "$FULL_IMAGE_NAME" 2>/dev/null || echo "Local image not found or already removed"

echo -e "${GREEN}=== Harbor push completed successfully ===${NC}" 