# Use OpenJDK 17 base image for ARM64 (Apple Silicon)
FROM openjdk:17-slim

# Set environment variables
ENV MAVEN_VERSION=3.9.10 \
    MAVEN_HOME=/usr/share/maven \
    TESTMO_COOKIES=""

# Arguments from CI/CD (optional)
ARG CI_JOB_TOKEN
ARG GITLAB_USER_EMAIL
ARG TESTMO_COOKIES

# Install system dependencies
RUN apt-get update && apt-get install -y \
    maven \
    wget \
    unzip \
    gnupg2 \
    curl \
    ca-certificates \
    xdg-utils \
    fonts-liberation \
    libnss3 \
    libatk-bridge2.0-0 \
    libgtk-3-0 \
    libasound2 \
    libx11-xcb1 \
    libxcomposite1 \
    libxdamage1 \
    libxrandr2 \
    libxss1 \
    libxext6 \
    libxfixes3 \
    libxrender1 \
    libxtst6 \
    libglib2.0-0 \
    libcups2 \
    libdbus-1-3 \
    libatspi2.0-0 \
    libdrm2 \
    libxkbcommon0 \
    libxshmfence1 \
    --no-install-recommends && \
    apt-get clean && \
    rm -rf /var/lib/apt/lists/*

# Install Node.js (v18)
RUN curl -fsSL https://deb.nodesource.com/setup_18.x | bash - && \
    apt-get install -y nodejs && \
    npm cache clean --force

# Set working directory
WORKDIR /app

# Copy project files
COPY pom.xml .
COPY settings.xml .
COPY src ./src

# Pre-install Maven dependencies and Playwright browsers
RUN mvn clean install -DskipTests -s settings.xml && \
    npx playwright install --with-deps chromium firefox webkit

# Application/automation environment variables
ENV audience=oauth-automation \
    console_auth_url_ext=https://console-be-da-ext.smsgupshup.dev \
    console_auth_url_int=https://console-be-da-int.smsgupshup.dev \
    console_password=Gupshup@123 \
    console_url=https://console-be-da.smsgupshup.dev \
    console_user=eks@gupshup.io \
    cucumber.filter.tags="@Api and @Console" \
    DB_HOST=wass1-mysql.cluster-cxkqykw4of35.ap-south-1.rds.amazonaws.com \
    DB_NAME=wass_console-be-da \
    DB_PASSWORD=TheR0ck.2024 \
    DB_USERNAME=devops \
    environment=console \
    HOST=https://console-be-da-ext.smsgupshup.dev \
    PHONE_NUMBER=919355044894 \
    privateKey=MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQ...REDACTED \
    REDIS_HOST=console-be-da-ec-dev-ec-cluster-ynthlm.serverless.aps1.cache.amazonaws.com \
    REDIS_PASSWORD=EawnUmOnd2024012 \
    RMQ_HOST=10.232.159.3 \
    RMQ_PASSWORD=EawnUmOnd \
    RMQ_QUEUE_NAME=k8s-ss-automation-q \
    RMQ_USERNAME=rmq_readwrite \
    RUN_PRECONDITIONS=true \
    SERVICE_HOST=console-be-da-ext.smsgupshup.dev \
    PLAYWRIGHT_BROWSERS_PATH=/ms-playwright \
    PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD=0 \
    TESTMO_COOKIES=${TESTMO_COOKIES}

# Create necessary directories
RUN mkdir -p /app/test-output/videos /app/test-output/screenshots /app/logs && \
    chmod -R 755 /app

# Expose port if needed for your test framework/report
EXPOSE 8080

# Keep the container running
CMD ["sh", "-c", "tail -f /dev/null"]