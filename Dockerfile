# ---- Build Stage ----
FROM jelastic/maven:3.9.5-openjdk-21 AS build

# Set the working directory
WORKDIR /app

# Copy settings.xml and pom.xml first (optimize layer caching)
COPY settings.xml .
COPY pom.xml .

# Download dependencies (offline mode), using the provided settings.xml
RUN mvn dependency:go-offline -s settings.xml

# Now copy the full source tree
COPY src ./src


# Package the application using the settings file, skipping tests for speed
RUN mvn clean package -DskipTests -s settings.xml

# ---- Runtime Stage ----
FROM openjdk:21-jdk-slim

# Set working directory
WORKDIR /app

# Copy the built JAR from the build stage
COPY --from=build /app/target/*.jar app.jar

# Define the default command
CMD ["java", "-jar", "app.jar"]