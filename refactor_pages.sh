#!/bin/bash

# Playwright Page Refactoring Script
# This script helps automate the refactoring process for remaining page classes

echo "🚀 Playwright Page Refactoring Script"
echo "====================================="

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Function to print colored output
print_status() {
    echo -e "${GREEN}[INFO]${NC} $1"
}

print_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

print_header() {
    echo -e "${BLUE}[HEADER]${NC} $1"
}

# Check if we're in the right directory
if [ ! -f "pom.xml" ]; then
    print_error "Please run this script from the project root directory (where pom.xml is located)"
    exit 1
fi

# Create backup directory
BACKUP_DIR="backup_$(date +%Y%m%d_%H%M%S)"
print_status "Creating backup directory: $BACKUP_DIR"
mkdir -p "$BACKUP_DIR"

# List of page classes to refactor
PAGE_CLASSES=(
    "BasePage"
    "WorkspaceAuditConsumptionAIExportPage"
    "GenericWorkspacePage"
    "CommerceWorkspacePage"
    "ImportExportIntentEntitiesPage"
    "ValidateWorkspacePage"
    "SkillSettingsPage"
    "CreateIntentPage"
    "UntrainingTeachPage"
    "TeachScreenPage"
    "UntrainingIntentPage"
    "MultiWorkspaceFailedValidationPage"
    "TestContext"
)

print_header "Page Classes to Refactor:"
for class in "${PAGE_CLASSES[@]}"; do
    echo "  - $class"
done

# Function to create Playwright page class template
create_playwright_template() {
    local class_name=$1
    local template_file="src/test/java/com/automation/pages/${class_name}Playwright.java"
    
    print_status "Creating Playwright template for $class_name"
    
    cat > "$template_file" << EOF
package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Playwright-based page object for $class_name
 * This class extends BasePagePlaywright to provide common Playwright functionality
 */
public class ${class_name}Playwright extends BasePagePlaywright {
    
    private static final Logger logger = LogManager.getLogger(${class_name}Playwright.class);
    
    // Playwright Locators
    // TODO: Add your locators here
    // private final Locator exampleLocator;
    
    public ${class_name}Playwright(Page page) {
        super(page);
        
        // Initialize Playwright locators
        // TODO: Initialize your locators here
        // this.exampleLocator = page.locator("//example-selector");
    }
    
    // TODO: Add your page methods here
    // Example methods:
    
    /**
     * Example method - replace with actual functionality
     */
    public boolean exampleMethod() {
        try {
            logger.info("Executing example method");
            // TODO: Implement actual functionality
            return true;
        } catch (Exception e) {
            logger.error("Error in example method: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Example navigation method
     */
    public void navigateToPage() {
        logger.info("Navigating to $class_name page");
        // TODO: Implement navigation logic
    }
    
    /**
     * Example validation method
     */
    public boolean isPageLoaded() {
        logger.info("Checking if $class_name page is loaded");
        // TODO: Implement page load validation
        return true;
    }
    
    // TODO: Add more methods based on the original $class_name functionality
    // Convert Selenium methods to Playwright equivalents
    // Use BasePagePlaywright helper methods for common operations
    
}
EOF
    
    print_status "Created template: $template_file"
}

# Function to backup original file
backup_original_file() {
    local class_name=$1
    local original_file="src/test/java/com/automation/pages/${class_name}.java"
    
    if [ -f "$original_file" ]; then
        print_status "Backing up original file: $original_file"
        cp "$original_file" "$BACKUP_DIR/"
    else
        print_warning "Original file not found: $original_file"
    fi
}

# Function to analyze original file
analyze_original_file() {
    local class_name=$1
    local original_file="src/test/java/com/automation/pages/${class_name}.java"
    
    if [ -f "$original_file" ]; then
        local line_count=$(wc -l < "$original_file")
        local method_count=$(grep -c "public.*(" "$original_file" || echo "0")
        local locator_count=$(grep -c "@FindBy\|By\." "$original_file" || echo "0")
        
        print_status "Analysis of $class_name:"
        echo "  - Lines of code: $line_count"
        echo "  - Public methods: $method_count"
        echo "  - Locators: $locator_count"
    else
        print_warning "Cannot analyze $original_file - file not found"
    fi
}

# Function to create refactoring checklist
create_checklist() {
    local class_name=$1
    local checklist_file="REFACTORING_CHECKLIST_${class_name}.md"
    
    print_status "Creating refactoring checklist for $class_name"
    
    cat > "$checklist_file" << EOF
# Refactoring Checklist: $class_name

## Pre-Refactoring Analysis
- [ ] Analyze original file structure
- [ ] Identify all public methods
- [ ] List all locators and selectors
- [ ] Understand business logic
- [ ] Identify dependencies

## Refactoring Tasks
- [ ] Create ${class_name}Playwright.java
- [ ] Extend BasePagePlaywright
- [ ] Convert Selenium locators to Playwright locators
- [ ] Convert Selenium methods to Playwright methods
- [ ] Update error handling
- [ ] Add proper logging
- [ ] Test individual methods
- [ ] Update test classes to use new page object

## Method Conversion Checklist
- [ ] Convert constructor
- [ ] Convert navigation methods
- [ ] Convert input methods
- [ ] Convert validation methods
- [ ] Convert utility methods
- [ ] Convert business logic methods

## Testing Checklist
- [ ] Unit test individual methods
- [ ] Integration test with other pages
- [ ] Regression test against original functionality
- [ ] Performance test
- [ ] Error handling test

## Documentation
- [ ] Update method documentation
- [ ] Add usage examples
- [ ] Update README if needed

## Notes
- Original file: src/test/java/com/automation/pages/${class_name}.java
- New file: src/test/java/com/automation/pages/${class_name}Playwright.java
- Backup location: $BACKUP_DIR/${class_name}.java

EOF
    
    print_status "Created checklist: $checklist_file"
}

# Main refactoring process
print_header "Starting refactoring process..."

for class in "${PAGE_CLASSES[@]}"; do
    print_header "Processing $class..."
    
    # Backup original file
    backup_original_file "$class"
    
    # Analyze original file
    analyze_original_file "$class"
    
    # Create Playwright template
    create_playwright_template "$class"
    
    # Create refactoring checklist
    create_checklist "$class"
    
    echo ""
done

print_header "Refactoring setup completed!"

echo ""
print_status "Next steps:"
echo "1. Review the generated templates in src/test/java/com/automation/pages/"
echo "2. Follow the refactoring checklists for each class"
echo "3. Convert Selenium methods to Playwright equivalents"
echo "4. Test the refactored classes"
echo "5. Update test classes to use new page objects"

echo ""
print_status "Useful commands:"
echo "- Compile: mvn compile"
echo "- Test: mvn test"
echo "- Check for errors: mvn compile -X"

echo ""
print_warning "Remember to:"
echo "- Preserve all business logic during refactoring"
echo "- Add proper error handling and logging"
echo "- Test thoroughly before committing changes"
echo "- Keep the original files as backup"

print_status "Backup files are stored in: $BACKUP_DIR"
print_status "Refactoring checklists are created for each class" 