# Use official Maven image with OpenJDK 17 for AMD64 architecture
FROM maven:3.8.8-eclipse-temurin-17

# Set environment variables for the automation framework
ENV TESTMO_COOKIES="" \
    MAVEN_HOME=/usr/share/maven \
    JAVA_HOME=/opt/java/openjdk \
    PATH="/opt/java/openjdk/bin:${PATH}"

# GitLab CI/CD arguments
ARG CI_JOB_TOKEN
ARG GITLAB_USER_EMAIL

# Install system dependencies for Playwright and Chrome
RUN apt-get update && apt-get install -y --no-install-recommends \
    wget \
    curl \
    gnupg \
    unzip \
    git \
    ca-certificates \
    fontconfig \
    fonts-liberation \
    libappindicator3-1 \
    libasound2 \
    libatk-bridge2.0-0 \
    libatk1.0-0 \
    libcups2 \
    libdbus-1-3 \
    libgdk-pixbuf2.0-0 \
    libnspr4 \
    libnss3 \
    libxcomposite1 \
    libxdamage1 \
    libxrandr2 \
    xdg-utils \
    xvfb \
    && rm -rf /var/lib/apt/lists/*

# Install Node.js for Playwright browser installation
RUN curl -fsSL https://deb.nodesource.com/setup_18.x | bash - && \
    apt-get install -y nodejs

# Install Playwright browsers (this includes all necessary dependencies)
RUN npx playwright install --with-deps chromium firefox webkit

# Set working directory
WORKDIR /app

# Copy Maven settings with GitLab credentials
COPY settings.xml /app/settings.xml

# Copy project files
COPY pom.xml /app/pom.xml
COPY src/ /app/src/
COPY testng.xml /app/testng.xml

# Set environment variables for automation framework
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
    privateKey=MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDHReXRxv20FUXUJr1n+Vjd8pwCqsZS+eE8htq2VtD74w1gdWxzxaQzJxyJi33uTG313hUBu/8ItQt/DnEaQLses1N5lq8VDm16HK82Js5YunIiIUhqcDGhj/I5qYcCGGZLsMCRn0tn7l7ICLlFgqKwCDaAv4kndx+CIftDJ5ykiedNvv+TN3lVX17+kc6qfpcBedQ7hossZ6+R8oCPDJl0QSKtGUpNfrIL1KJLTN6+AtxkCWQwnCjVdxedBo2kXFA+QF9vygL9h18NKXBAo270LtvKn8YyGeb84IRwJfPIFsi310nOpgnBTk5QZcZTEbOtAAGTCiWSzuAAfh8dy3zTAgMBAAECggEAQYNfXSpYul3MCUV7O7WkW8OpOs8+SIVSYX3MZeoA5u7stOul7iHqK88N+MJdcny6If0TVvChlhE/aFQtJv5lBmDabrz1bqzBnUXU7K6xZEZXw5TBpAyipIUYk5CCjFPNPdEsXjPKrK6XhpgnoQyjw8/Pa2CNDOaC+1uEqb1aKFWA+N2D7xnbZ6STjCplgRRSxqjyd7iEp7A6WT8EqHRVAdBwq/D3hjVLKYcwPaAdDQT8LrbutOs3KWVorM9J9ACdpIsrWuNaRYwpTFAlc0eFkZxkrBDCpqjfnUVnmUvBdWA58VM/Py9/xZTYHCHdWou2sA7RN08/BuIqXgspwFaBsQKBgQD48NhfF3LYqnLem1/M4V6jE0U5JDR1b7WpG6XonaEzP9DHUD+7hXOuG3fij6GLEHRKuoYG4cd5Qn75v+PZVY2sg7txrxUv9zg4+wKydDIo2OVS2Ixp9aJB3zfTKf+qWVoN9ySGTxGru4/PtdzDgM4jhww0jjdPPfDJe6AO69CRFQKBgQDM7H7eHh7BTOS3glNf0o+R5V5wc79X3gxfRWb4wp5COcrLI8yEpPV+VTuH52OgIlooNH2Gj/18c88ZxiIf/Ka+2i+SpPFPuQbBmEblTLpb7nJbSo1sQmnuL4pcQ9oqJZkd374XhQMv4qmWMFaRazz3Tn+DR8hUdu3+kDVAp3ZARwKBgAIBbrzVY4d7WBGTDuKHrkuCDDy5nfKUQ9Jo9p05J+NR0EzKyLiqCpSMhBq/LX4BU+6GMi48A29mqb85XIyTs+B/7zKrRnBsfXd4Dj2B0iWiGbbhJ8ByyivdsIVzASxOK/uQ0iqC2JGZoT77KBwrHX4LyH1j5+4rgZUd+dwk6jlBAoGAWrDfhNW3rrylDEH1PBcnyt3D6eiP6gcvWoqQg8890vlYsoZpYNrQetSlwAO7p4cMd3ajhwX6nTVzlmiFebqK4TQWkcPFuA6e2tbVqW1HnJ/upFBePmc2El+f0C2HQ9fX58y5iBcpzet2Oi2yYjEfjiODc0o1cowfz+Vqa+6w+skCgYEA3tiWOgdLoCqWpnBhUR40OXRkZwx4BXv9dzC+mH6qU3PO0t3bT61Pzo7kyF0cfRWr/PKfrBLD2BxYqlfqeOSv0MqXIMaTafM+EwIM4CgD8nqtLTN5B5vf8A2cF0V2Jqyqq9WJ/fem7cMyk4FOZIzhFS/Q/I3YwBrSOsojEA3WVAE= \
    REDIS_HOST=console-be-da-ec-dev-ec-cluster-ynthlm.serverless.aps1.cache.amazonaws.com \
    REDIS_PASSWORD=EawnUmOnd2024012 \
    RMQ_HOST=10.232.159.3 \
    RMQ_PASSWORD=EawnUmOnd \
    RMQ_QUEUE_NAME=k8s-ss-automation-q \
    RMQ_USERNAME=rmq_readwrite \
    RUN_PRECONDITIONS=true \
    SERVICE_HOST=console-be-da-ext.smsgupshup.dev

# Build the project with Maven (skip tests during build)
RUN mvn clean install -DskipTests -s settings.xml

# Create automation user for security
RUN useradd -m -s /bin/bash automation && \
    chown -R automation:automation /app

# Switch to automation user
USER automation

# Set working directory
WORKDIR /app

# Create directories for test outputs
RUN mkdir -p /app/test-output /app/screenshots /app/reports

# Health check to verify the container is running
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
    CMD ps aux | grep java || exit 1

# Default command to keep container running
CMD ["sh", "-c", "tail -f /dev/null"] 