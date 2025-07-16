#!/bin/bash

# Enhanced script to rerun failed scenarios
# This script checks if there are failed scenarios and reruns them with better error handling

set -e  # Exit on any error

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Function to print colored output
print_status() {
    echo -e "${BLUE}[INFO]${NC} $1"
}

print_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

print_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Function to check if Maven is available
check_maven() {
    if ! command -v mvn &> /dev/null; then
        print_error "Maven is not installed or not in PATH"
        exit 1
    fi
    print_success "Maven found: $(mvn --version | head -n 1)"
}

# Function to check if failed scenarios file exists and has content
check_failed_scenarios() {
    local failed_file="target/failed_scenarios.txt"
    
    if [ ! -f "$failed_file" ]; then
        print_success "No failed scenarios file found. All tests passed!"
        exit 0
    fi

    if [ ! -s "$failed_file" ]; then
        print_success "Failed scenarios file is empty. All tests passed!"
        exit 0
    fi
    
    return 0
}

# Function to display failed scenarios
display_failed_scenarios() {
    local failed_file="target/failed_scenarios.txt"
    local failed_count=$(wc -l < "$failed_file")
    
    print_status "Found $failed_count failed scenario(s):"
    echo "----------------------------------------"
    cat "$failed_file" | while IFS= read -r line; do
        echo -e "${YELLOW}•${NC} $line"
    done
    echo "----------------------------------------"
}

# Function to run the rerun execution
run_rerun_execution() {
    print_status "Starting rerun execution..."
    
    # Check if RerunTestRunner class exists
    if [ ! -f "src/test/java/com/automation/runners/RerunTestRunner.java" ]; then
        print_error "RerunTestRunner class not found. Please ensure it exists."
        exit 1
    fi
    
    # Check if testng-rerun.xml exists
    if [ ! -f "src/test/resources/testng-rerun.xml" ]; then
        print_error "testng-rerun.xml not found. Please ensure it exists."
        exit 1
    fi
    
    # Run the rerun execution
    print_status "Executing: mvn test -Dtest=RerunTestRunner -DsuiteXmlFile=testng-rerun.xml"
    
    if mvn test -Dtest=RerunTestRunner -DsuiteXmlFile=testng-rerun.xml; then
        print_success "Rerun execution completed successfully!"
        
        # Check if there are still failed scenarios after rerun
        if [ -f "target/failed_scenarios.txt" ] && [ -s "target/failed_scenarios.txt" ]; then
            local still_failed=$(wc -l < "target/failed_scenarios.txt")
            print_warning "Still have $still_failed failed scenario(s) after rerun"
            print_status "You may want to investigate these failures manually"
        else
            print_success "All scenarios passed after rerun!"
        fi
    else
        print_error "Rerun execution failed!"
        exit 1
    fi
}

# Function to cleanup old files
cleanup_old_files() {
    print_status "Cleaning up old rerun files..."
    
    # Remove old failed scenarios file if it exists
    if [ -f "target/failed_scenarios.txt" ]; then
        rm -f "target/failed_scenarios.txt"
        print_status "Removed old failed_scenarios.txt"
    fi
    
    # Clean Maven target directory
    print_status "Cleaning Maven target directory..."
    mvn clean -q
}

# Main execution
main() {
    echo "=========================================="
    echo "    Failed Scenarios Retry Script"
    echo "=========================================="
    echo ""
    
    # Check prerequisites
    check_maven
    
    # Check if we're in the right directory
    if [ ! -f "pom.xml" ]; then
        print_error "pom.xml not found. Please run this script from the project root directory."
        exit 1
    fi
    
    # Check for failed scenarios
    if ! check_failed_scenarios; then
        exit 0
    fi
    
    # Display failed scenarios
    display_failed_scenarios
    
    # Ask for confirmation (optional)
    read -p "Do you want to proceed with rerunning failed scenarios? (y/N): " -n 1 -r
    echo
    if [[ ! $REPLY =~ ^[Yy]$ ]]; then
        print_status "Rerun cancelled by user"
        exit 0
    fi
    
    # Run rerun execution
    run_rerun_execution
    
    print_success "Retry process completed!"
}

# Run main function
main "$@" 