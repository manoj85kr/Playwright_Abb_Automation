# ARM Docker Image for Unified Console AI Admin Automation Framework

This document explains how to build and run the ARM-compatible Docker image for the automation framework.

## 🏗️ Architecture

The Docker image is built using a **multi-stage build** approach:

- **Stage 1 (Builder)**: Compiles Java code and downloads Maven dependencies
- **Stage 2 (Runtime)**: Contains only runtime dependencies and Playwright browsers

## 📋 Prerequisites

- Docker Desktop with Buildx support
- ARM64 architecture (Apple Silicon Mac, ARM64 Linux, etc.)
- At least 4GB RAM available for Docker
- GitLab credentials (for private repository access)

## 🚀 Quick Start

### 1. Build the Docker Image

```bash
# Build the ARM64 image (without GitLab)
./build-docker.sh build

# Build with GitLab integration
GITLAB_USER_EMAIL=your@email.com CI_JOB_TOKEN=your_token ./build-docker.sh build gitlab
```

### 2. Run Tests in Docker

```bash
# Run sanity tests
./build-docker.sh run @sanity

# Run regression tests
./build-docker.sh run @regression

# Run with TestMo integration
./build-docker.sh run @sanity true
```

### 3. Build and Run in One Command

```bash
# Build and run sanity tests
./build-docker.sh build-and-run @sanity
```

### 4. Interactive Mode

```bash
# Start interactive container for debugging
./build-docker.sh interactive
```

## 📦 Docker Image Features

### ✅ **Optimized for ARM64**
- Uses `arm64v8/openjdk:17-jdk` base image
- Multi-stage build for smaller final image size
- ARM64-specific Playwright browser installations

### ✅ **Security Best Practices**
- Non-root user (`automation`) for running tests
- Minimal attack surface with slim base images
- Health checks to verify container status

### ✅ **Complete Test Environment**
- All Playwright browser dependencies installed
- Maven wrapper for consistent builds
- TestNG and Cucumber support
- Extent Reports integration

### ✅ **Flexible Configuration**
- Environment variables for test configuration
- Volume mounting for test reports
- Support for different test tags and TestMo integration
- GitLab integration for private repositories

## 🔧 Build Script Commands

The `build-docker.sh` script provides several commands:

| Command | Description | Example |
|---------|-------------|---------|
| `build` | Build the ARM64 Docker image | `./build-docker.sh build` |
| `build gitlab` | Build with GitLab integration | `./build-docker.sh build gitlab` |
| `run [TAG] [TESTMO]` | Run tests in Docker container | `./build-docker.sh run @sanity` |
| `build-and-run [TAG]` | Build and run tests | `./build-docker.sh build-and-run @smoke` |
| `interactive` | Start interactive container | `./build-docker.sh interactive` |
| `clean` | Remove Docker image | `./build-docker.sh clean` |
| `help` | Show help message | `./build-docker.sh help` |

## 🏷️ Test Tags

Common test tags you can use:

- `@sanity` - Sanity tests
- `@regression` - Regression tests  
- `@smoke` - Smoke tests
- `@api` - API tests
- `@ui` - UI tests

## 🔄 Environment Variables

The Docker container supports these environment variables:

| Variable | Default | Description |
|----------|---------|-------------|
| `JAVA_OPTS` | `-Xmx2g -Xms1g` | JVM memory settings |
| `PLAYWRIGHT_BROWSERS_PATH` | `/app/.cache/ms-playwright` | Playwright browsers location |
| `DISPLAY` | `:99` | X11 display for GUI tests |
| `CUCUMBER_FILTER_TAGS` | `@sanity` | Cucumber test tags |
| `TESTMO_ENABLED` | `false` | Enable TestMo integration |
| `TESTMO_COOKIES` | `""` | TestMo cookies for authentication |

## 🔑 GitLab Integration

For private repositories, you need GitLab credentials:

### Environment Variables
- `GITLAB_USER_EMAIL`: Your GitLab email address
- `CI_JOB_TOKEN`: Your GitLab Personal Access Token (PAT)

### Build with GitLab
```bash
# Set environment variables and build
GITLAB_USER_EMAIL=your@email.com CI_JOB_TOKEN=your_token ./build-docker.sh build gitlab

# Or export them first
export GITLAB_USER_EMAIL=your@email.com
export CI_JOB_TOKEN=your_token
./build-docker.sh build gitlab
```

### Manual Docker Build with GitLab
```bash
docker buildx build \
  --platform linux/arm64 \
  --tag unified-console-ai-admin:arm64 \
  --build-arg GITLAB_USER_EMAIL=your@email.com \
  --build-arg CI_JOB_TOKEN=your_token \
  --file Dockerfile \
  .
```

## 📊 Reports and Outputs

Test reports are automatically generated and saved to:
- **Host**: `./test-output/docker-reports/`
- **Container**: `/app/test-output/`

### Report Types
- **Extent Reports**: HTML reports with detailed test results
- **Cucumber Reports**: JSON and HTML Cucumber reports
- **Screenshots**: Failed test screenshots
- **Videos**: Test execution recordings (if enabled)

## 🐳 Manual Docker Commands

If you prefer manual Docker commands:

### Build Image (Without GitLab)
```bash
docker buildx build \
  --platform linux/arm64 \
  --tag unified-console-ai-admin:arm64 \
  --file Dockerfile \
  .
```

### Build Image (With GitLab)
```bash
docker buildx build \
  --platform linux/arm64 \
  --tag unified-console-ai-admin:arm64 \
  --build-arg GITLAB_USER_EMAIL=your@email.com \
  --build-arg CI_JOB_TOKEN=your_token \
  --file Dockerfile \
  .
```

### Run Container
```bash
docker run --rm \
  --platform linux/arm64 \
  --name automation-test \
  -v "$(pwd)/test-output:/app/test-output" \
  -e "CUCUMBER_FILTER_TAGS=@sanity" \
  -e "TESTMO_ENABLED=false" \
  unified-console-ai-admin:arm64
```

### Interactive Mode
```bash
docker run -it --rm \
  --platform linux/arm64 \
  --name automation-interactive \
  -v "$(pwd)/test-output:/app/test-output" \
  unified-console-ai-admin:arm64 \
  /bin/bash
```

## 🔍 Troubleshooting

### Common Issues

#### 1. Build Fails with Memory Error
```bash
# Increase Docker memory limit in Docker Desktop
# Settings > Resources > Memory: 4GB or more
```

#### 2. Playwright Browsers Not Found
```bash
# Rebuild with fresh browser installation
./build-docker.sh clean
./build-docker.sh build
```

#### 3. Permission Denied Errors
```bash
# Ensure script is executable
chmod +x build-docker.sh
```

#### 4. Docker Buildx Not Available
```bash
# Install Docker Buildx
docker buildx install
```

#### 5. GitLab Authentication Failed
```bash
# Verify your GitLab credentials
# Check if your PAT has the correct permissions
# Ensure your email matches your GitLab account
```

### Debug Commands

#### Check Image Details
```bash
docker inspect unified-console-ai-admin:arm64
```

#### View Container Logs
```bash
docker logs <container-name>
```

#### Execute Commands in Container
```bash
docker exec -it <container-name> /bin/bash
```

#### Interactive Debugging
```bash
# Start interactive container
./build-docker.sh interactive

# Inside container, you can run:
./mvnw test -Dtest=TestRunner -Dcucumber.filter.tags="@sanity"
```

## 📈 Performance Optimization

### Image Size Optimization
- Multi-stage build reduces final image size
- Only runtime dependencies in final stage
- Optimized layer caching

### Build Time Optimization
- `.dockerignore` excludes unnecessary files
- Maven dependency caching
- Parallel build stages

### Runtime Optimization
- JVM memory tuning with `JAVA_OPTS`
- Non-root user for security
- Health checks for monitoring

## 🔐 Security Considerations

- **Non-root user**: Container runs as `automation` user
- **Minimal base image**: Uses slim OpenJDK image
- **No sensitive data**: Environment variables for configuration
- **Regular updates**: Base images updated regularly
- **GitLab tokens**: Use environment variables, never hardcode

## 📝 Customization

### Adding Custom Dependencies
Edit the Dockerfile to add system packages:

```dockerfile
RUN apt-get update && apt-get install -y \
    your-package-name \
    && rm -rf /var/lib/apt/lists/*
```

### Custom Test Commands
Override the default command:

```bash
docker run --rm unified-console-ai-admin:arm64 \
  ./mvnw test -Dtest=TestRunner -Dcucumber.filter.tags="@custom"
```

### Environment-Specific Configurations
Create environment-specific Dockerfiles:

```dockerfile
# Dockerfile.dev
FROM unified-console-ai-admin:arm64
ENV ENVIRONMENT=development
```

## 🤝 Contributing

When modifying the Docker setup:

1. **Test locally** before committing
2. **Update documentation** for new features
3. **Follow security best practices**
4. **Optimize for ARM64 architecture**
5. **Test GitLab integration** with private repositories

## 📞 Support

For issues with the Docker setup:

1. Check the troubleshooting section
2. Review Docker logs: `docker logs <container-name>`
3. Verify ARM64 compatibility
4. Ensure sufficient system resources
5. Verify GitLab credentials for private repositories

---

**Happy Testing! 🚀** 