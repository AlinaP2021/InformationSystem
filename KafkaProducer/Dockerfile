FROM maven:3.9.6-amazoncorretto-17

WORKDIR /app/kafka-producer
COPY . .

WORKDIR /app/kafka-producer
RUN mvn clean install

CMD mvn spring-boot:run