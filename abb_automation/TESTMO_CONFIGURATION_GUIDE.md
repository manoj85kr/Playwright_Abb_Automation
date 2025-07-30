# TestMo Configuration Guide

This guide explains how to configure TestMo integration with enable/disable functionality in the Playwright automation framework.

## Overview

The TestMo integration has been enhanced to support:
- **Enable/Disable Flag**: Control TestMo integration via configuration
- **Cookie Management**: Automatic cookie configuration from config file or environment variables
- **Graceful Handling**: Proper error handling when TestMo is disabled
- **Environment Override**: Support for environment variable overrides

## Configuration Options

### 1. Configuration File Settings

Add the following section to `src/test/resources/config.properties`:

```properties
# TestMo Configuration
testmo.enabled=false
testmo.cookies=testmo_mix={"treeVisible":false,"treeWidth":250,"detailsWidth":840}; testmo_sidebar={"forceCollapsed":true,"userStatePreference":"expanded","compactMenu":false}; testmo_session=eyJpdiI6IjJRb0h2bDZUaXhnaEUrRzMvZmw3S0E9PSIsInZhbHVlIjoiRisvY1hZdFl3Z29iaHM5dWtqakkwcWlYTVdLemtlbEpYU0FiNyttZkpWWCswbk95bWl2Zm1PZW5KWDlLYkJPSkJZSEZnWUJVRG5kaW5ycUJBbS9ubmgvam5ZRjBwSjNKWFdPdlQyUnBZWFhIWWxZZGppazJuSHhjd1BWeTNCZk8iLCJtYWMiOiI2NzJiNWI0NjM2MWZlYjZlNzkzZjIwNGVjNTQwMWEzZjU4ODYxOTUzZDgyMTYyOTlkNDgzYjU0NDYwYzY3YmViIiwidGFnIjoiIn0%3D; testmo_iframe=eyJpdiI6IlBsTlVKL2ZVQ3VhR2xtUkcxM1Y4S1E9PSIsInZhbHVlIjoiM0xFaE1DbU50VXpMTEdYOE5YN0Uyd1dicjNjNzJIQ1IvTW5pZHBpU005dFNsTGJoTHFUdHh1dm9NY2o0TGxsZVkxWnRpanlEamhvbEVTRkRaNExWTzZmWXJOTjhUSUNLVk84UUpHdzFUVWlqNllNdlJDVzlESnpZbFd0aCtwREgiLCJtYWMiOiIxMjAyMzg4NzBjZDY1YzBlOTQ1NmIwMTY4YTI4Nzk2NDQ1NTY4YmE5ODM4NzcyYmRmMzM2ZmJjZjMyY2NmNDBiIiwidGFnIjoiIn0%3D
```

### 2. Environment Variables

You can override TestMo cookies using environment variables:

```bash
export TESTMO_COOKIES="testmo_mix={\"treeVisible\":false}; testmo_session=eyJ...; testmo_iframe=eyJ..."
```

## Usage Methods

### Method 1: Using the Configuration Script

The framework includes a convenient script to manage TestMo settings:

```bash
# Show current configuration
./configure-testmo.sh status

# Enable TestMo
./configure-testmo.sh enable

# Disable TestMo
./configure-testmo.sh disable

# Set cookies
./configure-testmo.sh set-cookies "your_cookies_here"

# Set cookies interactively
./configure-testmo.sh set-cookies
```

### Method 2: Manual Configuration

#### Enable TestMo:
1. Edit `src/test/resources/config.properties`
2. Set `testmo.enabled=true`
3. Ensure `testmo.cookies` contains valid TestMo cookies

#### Disable TestMo:
1. Edit `src/test/resources/config.properties`
2. Set `testmo.enabled=false`

### Method 3: Environment Variable Override

Set the `TESTMO_COOKIES` environment variable to override config file cookies:

```bash
export TESTMO_COOKIES="your_testmo_cookies_here"
mvn test
```

## Configuration Priority

The framework follows this priority order for TestMo configuration:

1. **Environment Variable** (`TESTMO_COOKIES`) - Highest priority
2. **Configuration File** (`testmo.cookies`) - Fallback
3. **Enabled Flag** (`testmo.enabled`) - Controls whether TestMo is active

## Code Integration

### Java Configuration Class

The `Configuration` class now includes TestMo methods:

```java
Configuration config = Configuration.getInstance();

// Check if TestMo is enabled
boolean isEnabled = config.isTestMoEnabled();

// Get TestMo cookies
String cookies = config.getTestMoCookies();

// Check if cookies are configured
boolean hasCookies = config.hasTestMoCookies();
```

### TestMoConfig Utility

The `TestMoConfig` class provides comprehensive TestMo management:

```java
// Initialize TestMo
TestMoConfig.initializeTestMo();

// Check if TestMo is enabled and configured
boolean isEnabled = TestMoConfig.isTestMoEnabled();
boolean isConfigured = TestMoConfig.isTestMoConfigured();

// Get TestMo instance
TestMo testMo = TestMoConfig.getTestMoInstance();

// Get status information
String status = TestMoConfig.getStatus();
```

## Test Execution Behavior

### When TestMo is Enabled:
- TestMo instance is created and configured
- Cookies are set from config or environment variables
- Test case status updates are sent to TestMo
- Detailed logging of TestMo operations

### When TestMo is Disabled:
- No TestMo instance is created
- Test execution continues normally
- TestMo-related operations are skipped
- Informational logs indicate TestMo is disabled

## Error Handling

The framework gracefully handles various TestMo scenarios:

- **TestMo Disabled**: Skips TestMo operations with info logs
- **Missing Cookies**: Warns about missing cookies but continues
- **Invalid Cookies**: Logs errors but doesn't fail tests
- **Network Issues**: Handles TestMo API failures gracefully

## Examples

### Example 1: Enable TestMo with Config File Cookies

```bash
# Enable TestMo
./configure-testmo.sh enable

# Run tests
mvn test
```

### Example 2: Enable TestMo with Environment Variable

```bash
# Set cookies via environment variable
export TESTMO_COOKIES="testmo_mix={\"treeVisible\":false}; testmo_session=eyJ...; testmo_iframe=eyJ..."

# Enable TestMo
./configure-testmo.sh enable

# Run tests
mvn test
```

### Example 3: Disable TestMo

```bash
# Disable TestMo
./configure-testmo.sh disable

# Run tests (TestMo will be skipped)
mvn test
```

## Troubleshooting

### Issue: TestMo not updating test cases
**Solution**: Check if TestMo is enabled and cookies are valid
```bash
./configure-testmo.sh status
```

### Issue: TestMo cookies not working
**Solution**: Verify cookies format and try environment variable override
```bash
export TESTMO_COOKIES="your_cookies_here"
mvn test
```

### Issue: TestMo causing test failures
**Solution**: Disable TestMo temporarily
```bash
./configure-testmo.sh disable
mvn test
```

## Logging

TestMo operations are logged with appropriate levels:

- **INFO**: TestMo enabled/disabled status
- **DEBUG**: Cookie configuration details
- **WARN**: Missing or invalid cookies
- **ERROR**: TestMo initialization failures

## Best Practices

1. **Start Disabled**: Begin with `testmo.enabled=false` for initial setup
2. **Use Environment Variables**: For sensitive cookies, use environment variables
3. **Test Configuration**: Use `./configure-testmo.sh status` to verify settings
4. **Monitor Logs**: Check logs for TestMo-related messages during test execution
5. **Graceful Fallback**: The framework continues working even if TestMo fails

## Migration from Previous Version

If you're upgrading from a previous version:

1. Add the TestMo configuration section to your `config.properties`
2. Set `testmo.enabled=false` initially
3. Configure your TestMo cookies
4. Test with a small test suite
5. Enable TestMo when ready

The framework maintains backward compatibility while adding the new enable/disable functionality. 