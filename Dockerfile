# Multi-stage Dockerfile for Java application using Maven

FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY target/agile-maven-1.0.jar app.jar
CMD ["java", "-jar", "app.jar"]
