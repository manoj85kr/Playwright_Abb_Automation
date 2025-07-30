#!/bin/bash

# Script to run sanity tests with TestMo cookies
# Usage: ./run-sanity-tests.sh [cookies]

set -e

# Colors for output
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

echo -e "${BLUE}==========================================${NC}"
echo -e "${BLUE}    Sanity Tests with TestMo Cookies${NC}"
echo -e "${BLUE}==========================================${NC}"
echo ""

# Check if cookies are provided as argument
if [ -n "$1" ]; then
    TESTMO_COOKIES="$1"
    echo -e "${GREEN}✓ Using provided TestMo cookies${NC}"
else
    # Use default cookies if provided
    TESTMO_COOKIES="testmo_mix={\"treeVisible\":false,\"treeWidth\":250,\"detailsWidth\":567}; testmo_sidebar={\"forceCollapsed\":true,\"userStatePreference\":\"expanded\",\"compactMenu\":false}; testmo_session=eyJpdiI6IlJ5OHh3RTc0c2hMeUdtWitsNTFYNUE9PSIsInZhbHVlIjoiaEJsMmc5ZWJuZHRZYlZoSGtiT01nYmJaaTl2dExtRC96ZFFmR0tRWWF5cnBYSEpIRW91bVgvc0prUjMvbG1WeWZOL2YwVzAwQVBERGhFM0o1dVlOeExGUjNUeXFiSHlMbWpEVlhjRUJRdjk0NzdqQUc1TGFWanFIOXI4UVlhNzgiLCJtYWMiOiI1ZDY5ODRiNTY1MWZlZWYzOTA3NTBiNGYwYzE0YzQ4MWU1YTJhYmUyODdlMGQyMzRkZWEwN2YyZDcyZjBhNGQ0IiwidGFnIjoiIn0%3D; testmo_iframe=eyJpdiI6InNkSGh6clpsc3JVNG90Z2IwYlpOWUE9PSIsInZhbHVlIjoidEdvUkpWbXhCczZpd09XblRDNUM5c3VpS1V1Uno0aTdYclNiSkZJaFFGdTVpYTM3RFdlRzhzSWhwVkpiQmxFWmoxNlN4eXNzd1BydFphMThKeFNKY0ZqUW44UDAxUmw4R2pCR1dRQlhNdEMzamRvTmRDYjVCM3lOMWx4V3V3c1YiLCJtYWMiOiI5ZjQxY2IzNTE1ZmQ3OGNiNGMyMTFmMzYxYzBhNWQ3OWI2YzA3NjE5MWY4ODc3NDE0Njc5ZTc3MjI3NjkwODRhIiwidGFnIjoiIn0%3D"
    echo -e "${YELLOW}⚠ Using default TestMo cookies${NC}"
fi

# Export environment variables
export TESTMO_COOKIES="$TESTMO_COOKIES"
export TESTMO_ENABLED=true

echo -e "${BLUE}🔧 Configuration:${NC}"
echo "  • TestMo Cookies: ${TESTMO_COOKIES:0:50}..."
echo "  • TestMo Enabled: true"
echo "  • Test Tags: @sanity"
echo "  • Retry Framework: Enabled"
echo ""

echo -e "${BLUE}🚀 Starting test execution...${NC}"
echo ""

# Run the tests
mvn test -Dtest=TestRunner -DsuiteXmlFile=testng.xml -Dtestmo.enabled=true

echo ""
echo -e "${GREEN}✅ Test execution completed!${NC}"
echo ""
echo -e "${BLUE}📊 Reports generated:${NC}"
echo "  • Extent Reports: target/test-output/"
echo "  • Cucumber Reports: target/cucumber-reports/"
echo "  • Failed Scenarios: target/failed_scenarios.txt"
echo ""
echo -e "${BLUE}🔄 To rerun failed tests:${NC}"
echo "  ./rerun-failed-scenarios.sh" 