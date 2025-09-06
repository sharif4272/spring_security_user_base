FROM openjdk:21-jdk-slim
LABEL authors="Mahmud"

# Set the working directory inside the container
WORKDIR /app

# Copy the JAR file from target/ directory to the container
COPY target/spring_user_authentication.jar spring_user_authentication.jar

EXPOSE 8085

ENV TZ=Asia/Dhaka

ENTRYPOINT ["java", "-jar", "spring_user_authentication.jar"]