#!/bin/bash

# TestMo Configuration Script
# This script helps configure TestMo enable/disable settings and cookies

set -e

# Colors for output
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
RED='\033[0;31m'
NC='\033[0m' # No Color

CONFIG_FILE="src/test/resources/config.properties"

echo -e "${BLUE}==========================================${NC}"
echo -e "${BLUE}    TestMo Configuration Utility${NC}"
echo -e "${BLUE}==========================================${NC}"
echo ""

# Function to show current TestMo configuration
show_current_config() {
    echo -e "${BLUE}Current TestMo Configuration:${NC}"
    echo ""
    
    if [ -f "$CONFIG_FILE" ]; then
        # Extract TestMo settings
        ENABLED=$(grep "^testmo.enabled=" "$CONFIG_FILE" | cut -d'=' -f2 || echo "false")
        COOKIES=$(grep "^testmo.cookies=" "$CONFIG_FILE" | cut -d'=' -f2- || echo "not set")
        
        echo "  • Enabled: $ENABLED"
        echo "  • Cookies: ${COOKIES:0:50}..."
        echo "  • Config File: $CONFIG_FILE"
        echo ""
    else
        echo -e "${RED}❌ Config file not found: $CONFIG_FILE${NC}"
        exit 1
    fi
}

# Function to enable TestMo
enable_testmo() {
    echo -e "${BLUE}Enabling TestMo...${NC}"
    
    # Update the enabled flag
    if [[ "$OSTYPE" == "darwin"* ]]; then
        # macOS
        sed -i '' 's/^testmo.enabled=.*/testmo.enabled=true/' "$CONFIG_FILE"
    else
        # Linux
        sed -i 's/^testmo.enabled=.*/testmo.enabled=true/' "$CONFIG_FILE"
    fi
    
    echo -e "${GREEN}✅ TestMo enabled successfully${NC}"
}

# Function to disable TestMo
disable_testmo() {
    echo -e "${BLUE}Disabling TestMo...${NC}"
    
    # Update the enabled flag
    if [[ "$OSTYPE" == "darwin"* ]]; then
        # macOS
        sed -i '' 's/^testmo.enabled=.*/testmo.enabled=false/' "$CONFIG_FILE"
    else
        # Linux
        sed -i 's/^testmo.enabled=.*/testmo.enabled=false/' "$CONFIG_FILE"
    fi
    
    echo -e "${GREEN}✅ TestMo disabled successfully${NC}"
}

# Function to set TestMo cookies
set_cookies() {
    local cookies="$1"
    
    if [ -z "$cookies" ]; then
        echo -e "${YELLOW}Please provide TestMo cookies:${NC}"
        echo "Example: testmo_mix={\"treeVisible\":false}; testmo_session=eyJ...; testmo_iframe=eyJ..."
        echo ""
        read -p "Enter TestMo cookies: " cookies
        
        if [ -z "$cookies" ]; then
            echo -e "${RED}❌ No cookies provided${NC}"
            exit 1
        fi
    fi
    
    echo -e "${BLUE}Setting TestMo cookies...${NC}"
    
    # Update the cookies
    if [[ "$OSTYPE" == "darwin"* ]]; then
        # macOS
        sed -i '' "s|^testmo.cookies=.*|testmo.cookies=$cookies|" "$CONFIG_FILE"
    else
        # Linux
        sed -i "s|^testmo.cookies=.*|testmo.cookies=$cookies|" "$CONFIG_FILE"
    fi
    
    echo -e "${GREEN}✅ TestMo cookies set successfully${NC}"
}

# Function to show help
show_help() {
    echo -e "${BLUE}Usage:${NC}"
    echo "  $0 [command] [options]"
    echo ""
    echo -e "${BLUE}Commands:${NC}"
    echo "  status              Show current TestMo configuration"
    echo "  enable              Enable TestMo integration"
    echo "  disable             Disable TestMo integration"
    echo "  set-cookies [cookies]  Set TestMo cookies"
    echo "  help                Show this help message"
    echo ""
    echo -e "${BLUE}Examples:${NC}"
    echo "  $0 status"
    echo "  $0 enable"
    echo "  $0 disable"
    echo "  $0 set-cookies \"testmo_mix={\\\"treeVisible\\\":false}; testmo_session=eyJ...\""
    echo ""
    echo -e "${BLUE}Environment Variables:${NC}"
    echo "  TESTMO_COOKIES      Override cookies from environment variable"
    echo ""
}

# Main script logic
case "${1:-help}" in
    "status")
        show_current_config
        ;;
    "enable")
        show_current_config
        enable_testmo
        show_current_config
        ;;
    "disable")
        show_current_config
        disable_testmo
        show_current_config
        ;;
    "set-cookies")
        set_cookies "$2"
        show_current_config
        ;;
    "help"|*)
        show_help
        ;;
esac

echo ""
echo -e "${BLUE}==========================================${NC}"
echo -e "${BLUE}    Configuration Complete${NC}"
echo -e "${BLUE}==========================================${NC}" 