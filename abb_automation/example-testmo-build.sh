#!/bin/bash

# Example script showing how to use TestMo cookies with Docker build
# This script demonstrates different ways to pass TestMo cookies

set -e

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

echo -e "${BLUE}=== TestMo Cookies Docker Build Examples ===${NC}"
echo ""

# Example TestMo cookies (replace with your actual cookies)
EXAMPLE_COOKIES="testmo_mix={\"treeVisible\":false,\"treeWidth\":250,\"detailsWidth\":840}; testmo_sidebar={\"forceCollapsed\":true,\"userStatePreference\":\"expanded\",\"compactMenu\":false}; testmo_session=eyJpdiI6IjJRb0h2bDZUaXhnaEUrRzMvZmw3S0E9PSIsInZhbHVlIjoiRisvY1hZdFl3Z29iaHM5dWtqakkwcWlYTVdLemtlbEpYU0FiNyttZkpWWCswbk95bWl2Zm1PZW5KWDlLYkJPSkJZSEZnWUJVRG5kaW5ycUJBbS9ubmgvam5ZRjBwSjNKWFdPdlQyUnBZWFhIWWxZZGppazJuSHhjd1BWeTNCZk8iLCJtYWMiOiI2NzJiNWI0NjM2MWZlYjZlNzkzZjIwNGVjNTQwMWEzZjU4ODYxOTUzZDgyMTYyOTlkNDgzYjU0NDYwYzY3YmViIiwidGFnIjoiIn0%3D; testmo_iframe=eyJpdiI6IlBsTlVKL2ZVQ3VhR2xtUkcxM1Y4S1E9PSIsInZhbHVlIjoiM0xFaE1DbU50VXpMTEdYOE5YN0Uyd1dicjNjNzJIQ1IvTW5pZHBpU005dFNsTGJoTHFUdHh1dm9NY2o0TGxsZVkxWnRpanlEamhvbEVTRkRaNExWTzZmWXJOTjhUSUNLVk84UUpHdzFUVWlqNllNdlJDVzlESnpZbFd0aCtwREgiLCJtYWMiOiIxMjAyMzg4NzBjZDY1YzBlOTQ1NmIwMTY4YTI4Nzk2NDQ1NTY4YmE5ODM4NzcyYmRmMzM2ZmJjZjMyY2NmNDBiIiwidGFnIjoiIn0%3D"

echo -e "${GREEN}Example 1: Build for ARM64 with TestMo cookies as parameter${NC}"
echo "./build-with-testmo.sh -c \"$EXAMPLE_COOKIES\" --build-only"
echo ""

echo -e "${GREEN}Example 2: Build for AMD64 with TestMo cookies as parameter${NC}"
echo "./build-with-testmo-amd64.sh -c \"$EXAMPLE_COOKIES\" --build-only"
echo ""

echo -e "${GREEN}Example 3: Use main build script with TestMo cookies${NC}"
echo "./build-docker.sh -t \"$EXAMPLE_COOKIES\" --platform linux/arm64 --build-only"
echo ""

echo -e "${GREEN}Example 4: Interactive mode (prompts for cookies)${NC}"
echo "./build-with-testmo.sh"
echo ""

echo -e "${GREEN}Example 5: Using environment variable${NC}"
echo "export TESTMO_COOKIES=\"$EXAMPLE_COOKIES\""
echo "./build-docker.sh --platform linux/arm64 --build-only"
echo ""

echo -e "${BLUE}=== Usage Notes ===${NC}"
echo "• Use -c or --cookies to pass TestMo cookies as parameter"
echo "• Use -p or --platform to specify architecture (linux/arm64 or linux/amd64)"
echo "• Use --build-only to only build without running the container"
echo "• Use --run-only to run existing image without building"
echo "• If no cookies provided, scripts will prompt interactively"
echo ""

echo -e "${BLUE}=== Your TestMo Cookies ===${NC}"
echo "testmo_mix={\"treeVisible\":false,\"treeWidth\":250,\"detailsWidth\":840}"
echo "testmo_sidebar={\"forceCollapsed\":true,\"userStatePreference\":\"expanded\",\"compactMenu\":false}"
echo "testmo_session=eyJpdiI6IjJRb0h2bDZUaXhnaEUrRzMvZmw3S0E9PSIsInZhbHVlIjoiRisvY1hZdFl3Z29iaHM5dWtqakkwcWlYTVdLemtlbEpYU0FiNyttZkpWWCswbk95bWl2Zm1PZW5KWDlLYkJPSkJZSEZnWUJVRG5kaW5ycUJBbS9ubmgvam5ZRjBwSjNKWFdPdlQyUnBZWFhIWWxZZGppazJuSHhjd1BWeTNCZk8iLCJtYWMiOiI2NzJiNWI0NjM2MWZlYjZlNzkzZjIwNGVjNTQwMWEzZjU4ODYxOTUzZDgyMTYyOTlkNDgzYjU0NDYwYzY3YmViIiwidGFnIjoiIn0%3D"
echo "testmo_iframe=eyJpdiI6IlBsTlVKL2ZVQ3VhR2xtUkcxM1Y4S1E9PSIsInZhbHVlIjoiM0xFaE1DbU50VXpMTEdYOE5YN0Uyd1dicjNjNzJIQ1IvTW5pZHBpU005dFNsTGJoTHFUdHh1dm9NY2o0TGxsZVkxWnRpanlEamhvbEVTRkRaNExWTzZmWXJOTjhUSUNLVk84UUpHdzFUVWlqNllNdlJDVzlESnpZbFd0aCtwREgiLCJtYWMiOiIxMjAyMzg4NzBjZDY1YzBlOTQ1NmIwMTY4YTI4Nzk2NDQ1NTY4YmE5ODM4NzcyYmRmMzM2ZmJjZjMyY2NmNDBiIiwidGFnIjoiIn0%3D" 