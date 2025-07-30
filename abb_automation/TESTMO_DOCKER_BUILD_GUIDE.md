# TestMo Cookies Docker Build Guide

This guide explains how to build and run the Playwright automation framework Docker image with TestMo cookies integrated.

## Overview

The Docker build process has been updated to include TestMo cookies as build arguments and environment variables. This allows the TestMo integration to work seamlessly within the containerized environment.

## Files Modified

1. **Dockerfile** - Added `TESTMO_COOKIES` as build argument and environment variable
2. **build-docker.sh** - Updated to pass TestMo cookies as build argument
3. **docker-compose.yml** - Added TestMo cookies as environment variable
4. **build-with-testmo.sh** - New script for ARM64 builds with TestMo cookies
5. **build-with-testmo-amd64.sh** - New script for AMD64 builds with TestMo cookies

## TestMo Cookies

The following TestMo cookies are integrated:

```bash
testmo_mix={"treeVisible":false,"treeWidth":250,"detailsWidth":840}
testmo_sidebar={"forceCollapsed":true,"userStatePreference":"expanded","compactMenu":false}
testmo_session=eyJpdiI6IjJRb0h2bDZUaXhnaEUrRzMvZmw3S0E9PSIsInZhbHVlIjoiRisvY1hZdFl3Z29iaHM5dWtqakkwcWlYTVdLemtlbEpYU0FiNyttZkpWWCswbk95bWl2Zm1PZW5KWDlLYkJPSkJZSEZnWUJVRG5kaW5ycUJBbS9ubmgvam5ZRjBwSjNKWFdPdlQyUnBZWFhIWWxZZGppazJuSHhjd1BWeTNCZk8iLCJtYWMiOiI2NzJiNWI0NjM2MWZlYjZlNzkzZjIwNGVjNTQwMWEzZjU4ODYxOTUzZDgyMTYyOTlkNDgzYjU0NDYwYzY3YmViIiwidGFnIjoiIn0%3D
testmo_iframe=eyJpdiI6IlBsTlVKL2ZVQ3VhR2xtUkcxM1Y4S1E9PSIsInZhbHVlIjoiM0xFaE1DbU50VXpMTEdYOE5YN0Uyd1dicjNjNzJIQ1IvTW5pZHBpU005dFNsTGJoTHFUdHh1dm9NY2o0TGxsZVkxWnRpanlEamhvbEVTRkRaNExWTzZmWXJOTjhUSUNLVk84UUpHdzFUVWlqNllNdlJDVzlESnpZbFd0aCtwREgiLCJtYWMiOiIxMjAyMzg4NzBjZDY1YzBlOTQ1NmIwMTY4YTI4Nzk2NDQ1NTY4YmE5ODM4NzcyYmRmMzM2ZmJjZjMyY2NmNDBiIiwidGFnIjoiIn0%3D
```

## Building with TestMo Cookies

### Option 1: Using the TestMo Build Scripts with Parameters

#### For ARM64 (Apple Silicon):
```bash
# Pass cookies as parameter
./build-with-testmo.sh -c "testmo_mix={\"treeVisible\":false}; testmo_session=eyJ...; testmo_iframe=eyJ..."

# Or prompt for cookies interactively
./build-with-testmo.sh

# Build only (don't run container)
./build-with-testmo.sh -c "your_cookies_here" --build-only
```

#### For AMD64:
```bash
# Pass cookies as parameter
./build-with-testmo-amd64.sh -c "testmo_mix={\"treeVisible\":false}; testmo_session=eyJ...; testmo_iframe=eyJ..."

# Or prompt for cookies interactively
./build-with-testmo-amd64.sh

# Build only (don't run container)
./build-with-testmo-amd64.sh -c "your_cookies_here" --build-only
```

### Option 2: Using the Main Build Script with Parameters

Use the main build script with TestMo cookies as a parameter:

```bash
# Pass cookies directly as parameter
./build-docker.sh -t "testmo_mix={\"treeVisible\":false}; testmo_session=eyJ...; testmo_iframe=eyJ..." --platform linux/arm64

# For AMD64
./build-docker.sh -t "your_testmo_cookies_here" --platform linux/amd64

# Build only
./build-docker.sh -t "your_cookies_here" --platform linux/arm64 --build-only
```

### Option 3: Using Environment Variables

Set the TestMo cookies as environment variable and use the standard build script:

```bash
export TESTMO_COOKIES="testmo_mix={\"treeVisible\":false,\"treeWidth\":250,\"detailsWidth\":840}; testmo_sidebar={\"forceCollapsed\":true,\"userStatePreference\":\"expanded\",\"compactMenu\":false}; testmo_session=eyJpdiI6IjJRb0h2bDZUaXhnaEUrRzMvZmw3S0E9PSIsInZhbHVlIjoiRisvY1hZdFl3Z29iaHM5dWtqakkwcWlYTVdLemtlbEpYU0FiNyttZkpWWCswbk95bWl2Zm1PZW5KWDlLYkJPSkJZSEZnWUJVRG5kaW5ycUJBbS9ubmgvam5ZRjBwSjNKWFdPdlQyUnBZWFhIWWxZZGppazJuSHhjd1BWeTNCZk8iLCJtYWMiOiI2NzJiNWI0NjM2MWZlYjZlNzkzZjIwNGVjNTQwMWEzZjU4ODYxOTUzZDgyMTYyOTlkNDgzYjU0NDYwYzY3YmViIiwidGFnIjoiIn0%3D; testmo_iframe=eyJpdiI6IlBsTlVKL2ZVQ3VhR2xtUkcxM1Y4S1E9PSIsInZhbHVlIjoiM0xFaE1DbU50VXpMTEdYOE5YN0Uyd1dicjNjNzJIQ1IvTW5pZHBpU005dFNsTGJoTHFUdHh1dm9NY2o0TGxsZVkxWnRpanlEamhvbEVTRkRaNExWTzZmWXJOTjhUSUNLVk84UUpHdzFUVWlqNllNdlJDVzlESnpZbFd0aCtwREgiLCJtYWMiOiIxMjAyMzg4NzBjZDY1YzBlOTQ1NmIwMTY4YTI4Nzk2NDQ1NTY4YmE5ODM4NzcyYmRmMzM2ZmJjZjMyY2NmNDBiIiwidGFnIjoiIn0%3D"

# Then build for your desired platform
./build-docker.sh --platform linux/arm64 --build-only
# or
./build-docker.sh --platform linux/amd64 --build-only
```

### Option 4: Using Docker Compose

The docker-compose.yml file has been updated with default TestMo cookies:

```bash
docker-compose up --build
```

## Running Tests with TestMo Integration

After building the image with TestMo cookies, you can run tests that will automatically update TestMo scenario status:

```bash
# Run the container
./build-docker.sh --run-only

# Execute tests inside the container
docker exec -it playwright-automation-arm64 mvn test -Dcucumber.filter.tags="@sanity"
```

## Verification

To verify that TestMo cookies are properly set in the container:

```bash
# Check environment variables
docker exec playwright-automation-arm64 env | grep TESTMO_COOKIES

# Check if the cookies are accessible in the application
docker exec playwright-automation-arm64 echo $TESTMO_COOKIES
```

## Troubleshooting

### Issue: TestMo cookies not being passed to container
**Solution**: Ensure the environment variable is properly exported before building:
```bash
export TESTMO_COOKIES="your_cookies_here"
./build-docker.sh --build-only
```

### Issue: Container not starting with TestMo cookies
**Solution**: Check if the cookies are too long or contain special characters. The current implementation handles URL-encoded cookies properly.

### Issue: TestMo integration not working in tests
**Solution**: Verify that the TestMo integration code in `CucumberExtentListener.java` is properly accessing the environment variable:
```java
String testmoCookies = System.getenv("TESTMO_COOKIES");
```

## Architecture Support

- **ARM64**: Optimized for Apple Silicon Macs
- **AMD64**: Compatible with Intel/AMD processors and cloud environments

Both architectures support the same TestMo cookie integration.

## Security Notes

- TestMo cookies contain session information and should be treated as sensitive data
- The cookies are stored as environment variables in the container
- Consider using Docker secrets for production deployments
- Regularly rotate TestMo session cookies for security

## Next Steps

1. Build the image with TestMo cookies using one of the provided scripts
2. Run your test suite to verify TestMo integration
3. Monitor TestMo dashboard for automatic status updates
4. Configure additional TestMo settings as needed 