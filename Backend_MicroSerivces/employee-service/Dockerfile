#  Stage 1: Build the JAR
FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app

# Copy source code
COPY . .

# Build the JAR
RUN mvn clean package -DskipTests

#  Stage 2: Run the JAR
FROM eclipse-temurin:17-jdk
WORKDIR /app

# Copy the JAR from builder stage
COPY --from=builder /app/target/employee-service.jar app.jar

# Expose port
EXPOSE 8082

# Run the service
ENTRYPOINT ["java", "-jar", "app.jar"]
