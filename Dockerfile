# Stage 1: Build with Gradle
FROM gradle:8.5-jdk17-alpine AS build
WORKDIR /home/gradle/src
COPY . .
RUN gradle build -x test --no-daemon

# Stage 2: Create final image
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY --from=build /home/gradle/src/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
