# ABB Automation Framework

A robust, maintainable, and reusable automation framework built with Playwright for ABB applications.

## 🏗️ Framework Structure

```
Working_Console_PlayWright/
├── abb_automation/           # Main automation framework
│   ├── src/                 # Source code
│   ├── pom.xml             # Maven configuration
│   ├── testng.xml          # TestNG configuration
│   ├── Dockerfile          # Docker configuration
│   ├── docker-compose.yml  # Docker compose setup
│   ├── scripts/            # Build and deployment scripts
│   └── docs/              # Documentation
├── .gitignore             # Git ignore rules
└── README.md              # This file
```

## 🚀 Features

- **Robust Architecture**: Built with software engineering best practices
- **Maintainable Code**: Well-structured with comprehensive comments
- **User-Friendly**: Easy to use and extend
- **Reusable Components**: Modular design for maximum reusability
- **Cross-Platform**: Supports Windows, macOS, and Linux
- **Docker Support**: Containerized execution environment
- **CI/CD Ready**: Integrated with GitLab CI/CD

## 🛠️ Prerequisites

- Java 11 or higher
- Maven 3.6+
- Node.js 16+ (for Playwright)
- Docker (optional, for containerized execution)

## 📦 Installation

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd Working_Console_PlayWright
   ```

2. **Install Playwright**:
   ```bash
   cd abb_automation
   ./install-playwright.sh
   ```

3. **Build the project**:
   ```bash
   mvn clean install
   ```

## 🏃‍♂️ Running Tests

### Local Execution
```bash
cd abb_automation
mvn test
```

### Docker Execution
```bash
cd abb_automation
./build-docker.sh
```

### Sanity Tests
```bash
cd abb_automation
./run-sanity-tests.sh
```

## 📚 Documentation

- [TestMo Configuration Guide](abb_automation/TESTMO_CONFIGURATION_GUIDE.md)
- [Docker Build Guide](abb_automation/TESTMO_DOCKER_BUILD_GUIDE.md)
- [Retry Framework Guide](abb_automation/RETRY_FRAMEWORK_README.md)
- [Docker README](abb_automation/DOCKER_README.md)

## 🔧 Configuration

### TestMo Integration
Follow the [TestMo Configuration Guide](abb_automation/TESTMO_CONFIGURATION_GUIDE.md) for setting up TestMo integration.

### Docker Configuration
Refer to [Docker README](abb_automation/DOCKER_README.md) for Docker setup and configuration.

## 📊 Test Reports

Test results are generated in:
- `test-output/` - TestNG reports
- `screenshots/` - Test screenshots
- `Test_Results/` - Detailed test results

## 🤝 Contributing

1. Follow the existing code structure and naming conventions
2. Add comprehensive comments to all methods
3. Ensure all tests pass before submitting
4. Update documentation as needed

## 📄 License

This project is proprietary to ABB.

## 🆘 Support

For issues and questions, please refer to the documentation or contact the development team. 