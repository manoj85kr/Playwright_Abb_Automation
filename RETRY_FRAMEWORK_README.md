# Retry Framework Documentation

## Overview

The Unified Console AI Admin automation framework includes a robust retry mechanism designed to handle transient failures and improve test reliability. The retry framework consists of multiple components working together to provide comprehensive retry functionality.

## Architecture

### Core Components

#### 1. `RetryConfig.java`
- **Purpose**: Centralized configuration for all retry settings
- **Location**: `src/test/java/com/automation/config/RetryConfig.java`
- **Features**:
  - Configurable retry count and delay
  - Error type-specific retry behavior
  - Logging configuration
  - Global retry enable/disable

#### 2. `RetryAnalyzer.java`
- **Purpose**: TestNG's retry mechanism implementation
- **Location**: `src/test/java/com/automation/utils/RetryAnalyzer.java`
- **Features**:
  - Implements `IRetryAnalyzer` interface
  - Thread-safe retry counters
  - Error type filtering
  - Detailed logging and statistics

#### 3. `CucumberRetryHooks.java`
- **Purpose**: Cucumber-specific retry tracking
- **Location**: `src/test/java/com/automation/hooks/CucumberRetryHooks.java`
- **Features**:
  - Scenario-level retry tracking
  - Cucumber lifecycle integration
  - Enhanced logging with emojis
  - Coordination with TestNG retry

#### 4. `RetryManager.java`
- **Purpose**: Failed scenario management and reporting
- **Location**: `src/test/java/com/automation/utils/RetryManager.java`
- **Features**:
  - Failed scenario tracking
  - File-based retry reporting
  - Statistics generation
  - Cleanup utilities

#### 5. `TestListener.java`
- **Purpose**: TestNG listener with retry integration
- **Location**: `src/test/java/com/automation/listeners/TestListener.java`
- **Features**:
  - Retry attempt logging
  - Extent Reports integration
  - TestMo integration
  - Statistics reporting

## Configuration

### Retry Settings

```java
// In RetryConfig.java
public static final int MAX_RETRY_COUNT = 2;           // Maximum retry attempts
public static final int RETRY_DELAY_MS = 1000;         // Delay between retries
public static final boolean ENABLE_RETRY = true;       // Global retry enable/disable
public static final boolean LOG_RETRY_ATTEMPTS = true; // Retry logging
public static final boolean LOG_FAILURE_DETAILS = true; // Detailed error logging
```

### Error Type Filtering

The framework can be configured to retry only specific error types:

```java
public static final boolean RETRY_ON_ASSERTION_ERROR = true;    // AssertionError
public static final boolean RETRY_ON_TIMEOUT_ERROR = true;      // TimeoutException
public static final boolean RETRY_ON_ELEMENT_NOT_FOUND = true;  // NoSuchElementException
public static final boolean RETRY_ON_NETWORK_ERROR = true;      // WebDriverException
```

## Usage

### Basic Setup

1. **Test Runner Configuration**:
```java
@Test(retryAnalyzer = com.automation.utils.RetryAnalyzer.class)
public class TestRunner extends AbstractTestNGCucumberTests {
    // Your test runner implementation
}
```

2. **Listeners Registration**:
```java
@Listeners({
    com.automation.listeners.TestListener.class,
    com.automation.listeners.RetryListener.class
})
```

### Customizing Retry Behavior

#### Modify Retry Count
```java
// In RetryConfig.java
public static final int MAX_RETRY_COUNT = 3; // Change from 2 to 3
```

#### Modify Retry Delay
```java
// In RetryConfig.java
public static final int RETRY_DELAY_MS = 2000; // Change from 1000ms to 2000ms
```

#### Disable Retry for Specific Error Types
```java
// In RetryConfig.java
public static final boolean RETRY_ON_ASSERTION_ERROR = false; // Disable retry for assertions
```

## Logging and Reporting

### Console Logging

The framework provides detailed logging with emojis for better visibility:

```
🔄 RetryAnalyzer: Retrying test: Verify user able to create a commerce workspace (Attempt 2/3)
❌ Scenario failed, will retry: Verify user able to create a commerce workspace (Attempt 1/3)
✅ Test passed after retry: Verify user able to create a commerce workspace (Retry attempts: 1)
```

### Extent Reports Integration

Retry attempts are automatically logged in Extent Reports:
- Retry attempt numbers
- Failure reasons
- Success after retry indicators
- Execution time tracking

### Statistics Reporting

The framework generates comprehensive retry statistics:

```
=== RETRY ANALYZER STATISTICS ===
Total tests with retry counters: 2
Total retry attempts: 3
Tests with retry attempts:
  - com.automation.runners.TestRunner.runScenario: 2 attempts
  - com.automation.runners.TestRunner.runScenario: 1 attempts
==================================
```

## Troubleshooting

### Common Issues

#### 1. Retry Not Working
**Symptoms**: Tests fail without retry attempts
**Solutions**:
- Check `ENABLE_RETRY = true` in `RetryConfig.java`
- Verify `@Test(retryAnalyzer = RetryAnalyzer.class)` is present
- Check listener registration in test runner

#### 2. Excessive Retries
**Symptoms**: Tests retry too many times
**Solutions**:
- Reduce `MAX_RETRY_COUNT` in `RetryConfig.java`
- Configure error type filtering
- Check error type qualification logic

#### 3. No Retry Logging
**Symptoms**: Missing retry attempt logs
**Solutions**:
- Enable `LOG_RETRY_ATTEMPTS = true`
- Check log level configuration
- Verify logger setup

### Debug Mode

Enable detailed logging by setting log level to DEBUG:

```properties
# In logback.xml or application.properties
logging.level.com.automation.utils.RetryAnalyzer=DEBUG
logging.level.com.automation.hooks.CucumberRetryHooks=DEBUG
```

## Best Practices

### 1. Error Type Selection
- Only retry on transient failures (network, timeout, element not found)
- Avoid retrying on assertion errors unless they're flaky
- Configure retry behavior based on your application's characteristics

### 2. Retry Count and Delay
- Start with 2-3 retry attempts
- Use 1-2 second delays for web applications
- Adjust based on application response times

### 3. Monitoring
- Monitor retry statistics regularly
- Track which scenarios retry most frequently
- Use retry data to identify flaky tests

### 4. Performance
- Keep retry counts reasonable to avoid long test runs
- Use appropriate delays to balance reliability vs speed
- Consider parallel execution impact

## Integration with Other Components

### TestMo Integration
- Retry attempts are tracked in TestMo
- Failed scenarios are reported with retry information
- Success after retry is properly recorded

### Extent Reports
- Retry attempts are visually indicated
- Failure reasons are preserved
- Statistics are included in reports

### Email Reporting
- Retry statistics are included in email reports
- Failed scenarios with retry attempts are highlighted

## Migration from Old Retry System

If migrating from the old retry system:

1. **Remove old exception throwing**:
   - Remove `CucumberRetryException` usage
   - Update `CucumberRetryHooks` to not throw exceptions

2. **Update configuration**:
   - Use `RetryConfig` for all settings
   - Remove hardcoded retry values

3. **Verify integration**:
   - Check TestNG retry analyzer registration
   - Verify listener setup
   - Test retry functionality

## Support

For issues with the retry framework:

1. Check the troubleshooting section above
2. Review logs for detailed error information
3. Verify configuration settings
4. Test with a simple scenario first

## Version History

- **v2.0**: Enhanced retry framework with centralized configuration
- **v1.0**: Basic retry functionality with CucumberRetryHooks 