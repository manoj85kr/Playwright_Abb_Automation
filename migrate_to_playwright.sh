#!/bin/bash

# Complete Selenium to Playwright Migration Script
# This script helps execute the step-by-step migration plan

echo "🚀 Complete Selenium to Playwright Migration Script"
echo "=================================================="

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
PURPLE='\033[0;35m'
CYAN='\033[0;36m'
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

print_step() {
    echo -e "${PURPLE}[STEP]${NC} $1"
}

print_success() {
    echo -e "${CYAN}[SUCCESS]${NC} $1"
}

# Check if we're in the right directory
if [ ! -f "pom.xml" ]; then
    print_error "Please run this script from the project root directory (where pom.xml is located)"
    exit 1
fi

# Create migration log
MIGRATION_LOG="migration_log_$(date +%Y%m%d_%H%M%S).txt"
print_status "Creating migration log: $MIGRATION_LOG"

# Function to log migration steps
log_step() {
    echo "$(date '+%Y-%m-%d %H:%M:%S') - $1" >> "$MIGRATION_LOG"
    print_step "$1"
}

# Function to check compilation
check_compilation() {
    print_status "Checking compilation..."
    if mvn compile -q; then
        print_success "Compilation successful"
        return 0
    else
        print_error "Compilation failed"
        return 1
    fi
}

# Function to analyze a class
analyze_class() {
    local class_name=$1
    local class_file="src/test/java/com/automation/pages/${class_name}.java"
    
    if [ -f "$class_file" ]; then
        local line_count=$(wc -l < "$class_file")
        local method_count=$(grep -c "public.*(" "$class_file" || echo "0")
        local locator_count=$(grep -c "@FindBy\|By\." "$class_file" || echo "0")
        local selenium_count=$(grep -c "WebDriver\|WebElement\|By\." "$class_file" || echo "0")
        
        echo "  - Lines: $line_count"
        echo "  - Public methods: $method_count"
        echo "  - Locators: $locator_count"
        echo "  - Selenium usages: $selenium_count"
        
        return 0
    else
        print_warning "Class file not found: $class_file"
        return 1
    fi
}

# Function to migrate a single class
migrate_class() {
    local class_name=$1
    local selenium_file="src/test/java/com/automation/pages/${class_name}.java"
    local playwright_file="src/test/java/com/automation/pages/${class_name}Playwright.java"
    
    log_step "Starting migration of $class_name"
    
    # Check if original file exists
    if [ ! -f "$selenium_file" ]; then
        print_error "Original file not found: $selenium_file"
        return 1
    fi
    
    # Check if Playwright template exists
    if [ ! -f "$playwright_file" ]; then
        print_error "Playwright template not found: $playwright_file"
        return 1
    fi
    
    # Create backup
    cp "$selenium_file" "backup_${class_name}_$(date +%Y%m%d_%H%M%S).java"
    
    # Analyze original class
    print_status "Analyzing $class_name:"
    analyze_class "$class_name"
    
    # Extract methods to migrate
    print_status "Extracting methods from $class_name..."
    grep -n "public.*(" "$selenium_file" | head -10
    
    log_step "Manual migration required for $class_name"
    print_warning "Please manually migrate the business logic from $selenium_file to $playwright_file"
    print_warning "Follow the refactoring checklist: REFACTORING_CHECKLIST_${class_name}.md"
    
    return 0
}

# Function to check migration progress
check_progress() {
    print_header "Migration Progress Check"
    
    local selenium_classes=$(find src/test/java/com/automation/pages -name "*.java" -exec grep -l "WebDriver\|WebElement\|By\." {} \; | wc -l)
    local playwright_classes=$(find src/test/java/com/automation/pages -name "*Playwright.java" | wc -l)
    local total_classes=14
    
    echo "Selenium classes remaining: $selenium_classes"
    echo "Playwright classes created: $playwright_classes"
    echo "Migration progress: $(( (total_classes - selenium_classes) * 100 / total_classes ))%"
    
    if [ $selenium_classes -eq 0 ]; then
        print_success "All classes migrated to Playwright!"
        return 0
    else
        print_warning "Still $selenium_classes classes need migration"
        return 1
    fi
}

# Function to find test classes using Selenium
find_selenium_tests() {
    print_header "Finding test classes using Selenium page objects"
    
    local test_files=$(find src/test/java -name "*Test.java" -exec grep -l "WebDriver\|WebElement\|By\." {} \; 2>/dev/null)
    
    if [ -n "$test_files" ]; then
        echo "Test files using Selenium:"
        echo "$test_files"
        echo ""
        print_warning "These test files need to be updated to use Playwright page objects"
    else
        print_success "No test files found using Selenium page objects"
    fi
}

# Function to show migration priority
show_priority() {
    print_header "Migration Priority Order"
    
    echo "1. BasePage.java (3805 lines) - Foundation class"
    echo "2. GenericWorkspacePage.java (4253 lines) - Largest class"
    echo "3. CommerceWorkspacePage.java (3179 lines) - High usage"
    echo "4. WorkspaceAuditConsumptionAIExportPage.java (3594 lines)"
    echo "5. ImportExportIntentEntitiesPage.java (2073 lines)"
    echo "6. CreateEntitiesPage.java (1902 lines) - Already started"
    echo "7. CreateIntentPage.java (1324 lines)"
    echo "8. ValidateWorkspacePage.java (1124 lines)"
    echo "9. SkillSettingsPage.java (1112 lines)"
    echo "10. AIAgentsPage.java (1264 lines) - Already started"
    echo "11. UntrainingTeachPage.java (608 lines)"
    echo "12. UntrainingIntentPage.java (461 lines)"
    echo "13. TeachScreenPage.java (394 lines)"
    echo "14. MultiWorkspaceFailedValidationPage.java (135 lines)"
}

# Function to show conversion patterns
show_patterns() {
    print_header "Selenium to Playwright Conversion Patterns"
    
    cat << 'EOF'
| Selenium Method | Playwright Method | BasePagePlaywright Method |
|----------------|------------------|---------------------------|
| driver.findElement(By.xpath("//button")) | page.locator("//button") | waitForElementPresent("//button") |
| element.click() | element.click() | click("//button") |
| element.sendKeys("text") | element.fill("text") | sendKeys("//input", "text") |
| element.getText() | element.textContent() | getText("//element") |
| element.isDisplayed() | element.isVisible() | isVisible("//element") |
| wait.until(ExpectedConditions.elementToBeClickable()) | page.waitForSelector() | waitForElementClickable("//element") |
| driver.navigate().to() | page.navigate() | navigateTo(url) |

Constructor Conversion:
// Selenium
public class ClassName extends BasePage {
    public ClassName(WebDriver driver) {
        super(driver);
    }
}

// Playwright
public class ClassNamePlaywright extends BasePagePlaywright {
    public ClassNamePlaywright(Page page) {
        super(page);
        // Initialize Playwright locators
    }
}
EOF
}

# Function to run tests
run_tests() {
    local test_name=$1
    print_status "Running tests for $test_name"
    
    if [ -n "$test_name" ]; then
        mvn test -Dtest="$test_name" -q
    else
        mvn test -q
    fi
}

# Main menu
show_menu() {
    echo ""
    print_header "Migration Menu"
    echo "1. Check migration progress"
    echo "2. Show migration priority"
    echo "3. Show conversion patterns"
    echo "4. Analyze specific class"
    echo "5. Migrate specific class"
    echo "6. Find Selenium test classes"
    echo "7. Check compilation"
    echo "8. Run tests"
    echo "9. Show all Selenium classes"
    echo "10. Exit"
    echo ""
}

# Main execution
main() {
    print_header "Starting Complete Selenium to Playwright Migration"
    
    # Check current state
    check_progress
    
    # Show priority
    show_priority
    
    # Interactive menu
    while true; do
        show_menu
        read -p "Enter your choice (1-10): " choice
        
        case $choice in
            1)
                check_progress
                ;;
            2)
                show_priority
                ;;
            3)
                show_patterns
                ;;
            4)
                read -p "Enter class name (without .java): " class_name
                if [ -n "$class_name" ]; then
                    print_header "Analyzing $class_name"
                    analyze_class "$class_name"
                fi
                ;;
            5)
                read -p "Enter class name to migrate (without .java): " class_name
                if [ -n "$class_name" ]; then
                    migrate_class "$class_name"
                fi
                ;;
            6)
                find_selenium_tests
                ;;
            7)
                check_compilation
                ;;
            8)
                read -p "Enter test name (optional): " test_name
                run_tests "$test_name"
                ;;
            9)
                print_header "All Selenium Classes"
                find src/test/java/com/automation/pages -name "*.java" -exec grep -l "WebDriver\|WebElement\|By\." {} \; | sort
                ;;
            10)
                print_success "Migration script completed"
                print_status "Migration log saved to: $MIGRATION_LOG"
                exit 0
                ;;
            *)
                print_error "Invalid choice. Please enter 1-10."
                ;;
        esac
        
        echo ""
        read -p "Press Enter to continue..."
    done
}

# Check if script is run with arguments
if [ $# -gt 0 ]; then
    case $1 in
        "progress")
            check_progress
            ;;
        "priority")
            show_priority
            ;;
        "patterns")
            show_patterns
            ;;
        "analyze")
            if [ -n "$2" ]; then
                analyze_class "$2"
            else
                print_error "Please provide class name: $0 analyze ClassName"
            fi
            ;;
        "migrate")
            if [ -n "$2" ]; then
                migrate_class "$2"
            else
                print_error "Please provide class name: $0 migrate ClassName"
            fi
            ;;
        "tests")
            find_selenium_tests
            ;;
        "compile")
            check_compilation
            ;;
        "run-tests")
            run_tests "$2"
            ;;
        "list")
            find src/test/java/com/automation/pages -name "*.java" -exec grep -l "WebDriver\|WebElement\|By\." {} \; | sort
            ;;
        *)
            print_error "Unknown argument: $1"
            echo "Usage: $0 [progress|priority|patterns|analyze|migrate|tests|compile|run-tests|list]"
            exit 1
            ;;
    esac
else
    main
fi 