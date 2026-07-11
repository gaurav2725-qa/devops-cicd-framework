# Use official Maven image with JDK 17
FROM maven:3.9.4-eclipse-temurin-17-alpine

# Set working directory
WORKDIR /app

# Copy pom.xml first for dependency caching
COPY pom.xml .

# Download dependencies
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src
COPY testng.xml .

# Run tests
CMD ["mvn", "clean", "test", "-B"]