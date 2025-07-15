#!/bin/bash

# Test Email Functionality in Docker Container
# This script tests the email configuration and functionality in the Docker container

set -e

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

CONTAINER_NAME="playwright-automation-amd64"

echo -e "${BLUE}[INFO] Testing Email Functionality in Docker Container${NC}"
echo -e "${BLUE}[INFO] Container: ${CONTAINER_NAME}${NC}"

# Check if container is running
if ! docker ps --format "table {{.Names}}" | grep -q "^${CONTAINER_NAME}$"; then
    echo -e "${RED}[ERROR] Container ${CONTAINER_NAME} is not running${NC}"
    exit 1
fi

echo -e "${GREEN}[SUCCESS] Container is running${NC}"

# Test 1: Check if email config file exists
echo -e "${BLUE}[INFO] Test 1: Checking email config file${NC}"
docker exec ${CONTAINER_NAME} ls -la /app/email-config.properties
if [ $? -eq 0 ]; then
    echo -e "${GREEN}[SUCCESS] Email config file found${NC}"
else
    echo -e "${RED}[ERROR] Email config file not found${NC}"
fi

# Test 2: Check email config content
echo -e "${BLUE}[INFO] Test 2: Checking email config content${NC}"
docker exec ${CONTAINER_NAME} cat /app/email-config.properties

# Test 3: Test Java classpath and dependencies
echo -e "${BLUE}[INFO] Test 3: Checking Java dependencies${NC}"
docker exec ${CONTAINER_NAME} java -cp "/app/target/classes:/app/target/test-classes" com.automation.utils.EmailConfigLoader

# Test 4: Run a simple test to trigger email
echo -e "${BLUE}[INFO] Test 4: Running a simple test to trigger email${NC}"
docker exec ${CONTAINER_NAME} mvn test -Dtest=TestRunner -Dcucumber.filter.tags="@sanity" -Dcucumber.options="--dry-run"

# Test 5: Check container logs for email-related messages
echo -e "${BLUE}[INFO] Test 5: Checking container logs for email messages${NC}"
docker logs ${CONTAINER_NAME} | grep -i email

echo -e "${GREEN}[SUCCESS] Email functionality tests completed${NC}"
echo -e "${BLUE}[INFO] Check the output above for any errors or issues${NC}" 