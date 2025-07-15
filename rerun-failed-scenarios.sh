#!/bin/bash

# Script to rerun failed scenarios
# This script checks if there are failed scenarios and reruns them

echo "Checking for failed scenarios..."

# Check if failed scenarios file exists
if [ ! -f "target/failed_scenarios.txt" ]; then
    echo "No failed scenarios file found. All tests passed!"
    exit 0
fi

# Check if the file is empty
if [ ! -s "target/failed_scenarios.txt" ]; then
    echo "Failed scenarios file is empty. All tests passed!"
    exit 0
fi

echo "Found failed scenarios. Rerunning them..."

# Count failed scenarios
FAILED_COUNT=$(wc -l < "target/failed_scenarios.txt")
echo "Number of failed scenarios: $FAILED_COUNT"

# Display failed scenarios
echo "Failed scenarios:"
cat "target/failed_scenarios.txt"

# Rerun failed scenarios
echo "Starting rerun execution..."
mvn test -Dtest=RerunTestRunner -DsuiteXmlFile=testng-rerun.xml

echo "Rerun execution completed!" 