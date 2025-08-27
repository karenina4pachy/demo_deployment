FROM ubuntu:latest
LABEL authors="kasch"
COPY /target/demo-0.0.1-SNAPSHOT.jar demo-0.0.1-SNAPSHOT.jar
ENTRYPOINT  ["java", "-jar", "demo-1.0.0.jar"]