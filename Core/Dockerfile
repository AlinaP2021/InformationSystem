FROM maven:3.9.6-amazoncorretto-17

WORKDIR /app/core
COPY . .

WORKDIR /app/core
RUN mvn clean install

CMD mvn spring-boot:run