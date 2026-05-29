FROM maven:3.9.6-amazoncorretto-17 AS build

ARG SERVICE_MODULE

WORKDIR /app
COPY pom.xml .
COPY ${SERVICE_MODULE} ${SERVICE_MODULE}

WORKDIR /app/${SERVICE_MODULE}
RUN mvn clean package

CMD mvn spring-boot:run
