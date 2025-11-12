# Makefile

# Makefile for Spring Hash API

.PHONY: clean build run test

# Variables
APP_NAME=spring-hash-api
JAR_FILE=target/$(APP_NAME)-0.0.1-SNAPSHOT.jar

# Build the application
build:
	mvn clean package

# Run the application
run: build
	java -jar $(JAR_FILE)

# Run tests
test:
	mvn test

# Clean the project
clean:
	mvn clean