#!/bin/bash

# Usage: ./run_dynamic_test.sh <featureFileName>
if [ -z "$1" ]; then
  echo "Usage: $0 <featureFileName>"
  exit 1
fi

FEATURE_NAME="$1"

# Compile the Java generator if needed
javac TestNGXmlGenerator.java

# Generate testng.xml with dynamic test name
java TestNGXmlGenerator "$FEATURE_NAME"

# Clean previous reports
echo "Cleaning previous reports..."
rm -rf target/ test-output/ Test_Execution_Report.html

# Run tests
echo "Running tests with testng.xml (test name: $FEATURE_NAME)"
mvn test -DsuiteXmlFile=testng.xml 