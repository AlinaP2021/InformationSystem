FROM maven:3.9.6-amazoncorretto-17

WORKDIR /app/kafka-consumer
COPY . .

WORKDIR /app/kafka-consumer
RUN mvn clean install

CMD mvn spring-boot:run