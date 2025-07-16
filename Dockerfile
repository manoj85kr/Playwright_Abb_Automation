# ARM64 Docker Image for Unified Console AI Admin Automation Framework
# Multi-stage build for optimized image size and security

# Stage 1: Build stage with Maven
FROM openjdk:17-jdk-slim AS builder

# Set working directory
WORKDIR /app

# Install system dependencies for Maven and Playwright
RUN apt-get update && apt-get install -y \
    curl \
    wget \
    unzip \
    git \
    maven \
    && rm -rf /var/lib/apt/lists/*

# Copy project files
COPY pom.xml ./
COPY settings.xml ./
COPY src ./src
COPY testng.xml ./

# Build arguments for GitLab integration
ARG CI_JOB_TOKEN
ARG GITLAB_USER_EMAIL

# Environment variables
ENV TESTMO_COOKIES=""

# Download Maven dependencies and build the project
RUN mvn clean install -DskipTests -s settings.xml

# Copy dependencies to a separate directory for runtime
RUN mvn dependency:copy-dependencies -DoutputDirectory=target/dependency -s settings.xml

# Stage 2: Runtime stage with Playwright browsers
FROM openjdk:17-slim

# Set working directory
WORKDIR /app

# Install system dependencies for Playwright browsers
RUN apt-get update && apt-get install -y \
    # Required for Chromium
    libnss3 \
    libatk-bridge2.0-0 \
    libdrm2 \
    libxkbcommon0 \
    libxcomposite1 \
    libxdamage1 \
    libxrandr2 \
    libgbm1 \
    libxss1 \
    libasound2 \
    # Required for Firefox
    libdbus-1-3 \
    libgtk-3-0 \
    libgdk-pixbuf2.0-0 \
    # Required for WebKit
    libwoff1 \
    libharfbuzz-icu0 \
    libgstreamer-gl1.0-0 \
    libgstreamer-plugins-bad1.0-0 \
    # Additional dependencies
    ca-certificates \
    fonts-liberation \
    libappindicator3-1 \
    libasound2 \
    libatk1.0-0 \
    libc6 \
    libcairo2 \
    libcups2 \
    libdbus-1-3 \
    libexpat1 \
    libfontconfig1 \
    libgcc1 \
    libgconf-2-4 \
    libgdk-pixbuf2.0-0 \
    libglib2.0-0 \
    libgtk-3-0 \
    libnspr4 \
    libnss3 \
    libpango-1.0-0 \
    libpangocairo-1.0-0 \
    libstdc++6 \
    libx11-6 \
    libx11-xcb1 \
    libxcb1 \
    libxcomposite1 \
    libxcursor1 \
    libxdamage1 \
    libxext6 \
    libxfixes3 \
    libxi6 \
    libxrandr2 \
    libxrender1 \
    libxss1 \
    libxtst6 \
    xdg-utils \
    maven \
    && rm -rf /var/lib/apt/lists/*

# Create non-root user for security
RUN groupadd -r automation && useradd -r -g automation automation

# Copy built artifacts from builder stage
COPY --from=builder /app/target/classes ./target/classes
COPY --from=builder /app/target/test-classes ./target/test-classes
COPY --from=builder /app/target/dependency ./target/dependency

# Copy configuration files
COPY --from=builder /app/pom.xml ./
COPY --from=builder /app/settings.xml ./
COPY --from=builder /app/testng.xml ./

# Copy test resources
COPY src/test/resources ./src/test/resources

# Install Playwright browsers for ARM64
RUN mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install" --batch-mode

# Set ownership to automation user
RUN chown -R automation:automation /app

# Switch to non-root user
USER automation

# Set environment variables
ENV JAVA_OPTS="-Xmx2g -Xms1g"
ENV PLAYWRIGHT_BROWSERS_PATH="/app/.cache/ms-playwright"
ENV DISPLAY=":99"
ENV TESTMO_COOKIES=""

# Health check to verify Java and Playwright are working
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
    CMD java -version && mvn --version || exit 1

# Expose port for reports (if needed)
EXPOSE 8080

# Keep the container running
CMD ["sh", "-c", "tail -f /dev/null"]

# Alternative commands (can be overridden):
# Run all tests: mvn test -Dtest=TestRunner
# Run specific tag: mvn test -Dtest=TestRunner -Dcucumber.filter.tags="@regression"
# Run with TestMo: mvn test -Dtest=TestRunner -Dtestmo.enabled=true
# Generate reports only: mvn test -Dtest=TestRunner -Dcucumber.filter.tags="@sanity" -Dextent.reports.enabled=true