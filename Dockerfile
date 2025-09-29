FROM openjdk:17-jdk-alpine

# This line tells Docker to use the official OpenJDK 17 image based on Alpine Linux as the base image for your container.
#   Why:
#   Alpine Linux is a lightweight image, making your container small. OpenJDK 17 is the Java runtime your Spring Boot app needs to run.
ARG JAR_FILE=target/*.jar

copy target/JAVA-0.0.1-SNAPSHOT.jar javadocker.jar

# What it does:
# Copies your built Spring Boot jar file from your local target directory into the Docker image filesystem with the name app.jar.
#
# Why:
# The jar file contains your backend application code and dependencies. Copying it into the image makes it available to run inside the container.

EXPOSE 8080

# What it does:
# Declares that the container listens on port 8080 at runtime.
#
# Why:
# This is the default port where Spring Boot listens, so this informs Docker and other tools about the network port used by the app.

ENTRYPOINT ["java", "-jar", "/javadocker.jar"]

# What it does:
# Sets the command that runs when the container starts: execute the jar file with Java.
#
# Why:
# This launches your Spring Boot application inside the container.
