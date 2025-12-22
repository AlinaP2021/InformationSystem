FROM maven:3.9.6-amazoncorretto-17

WORKDIR /app/notification
COPY . .

WORKDIR /app/notification
RUN mvn clean install

CMD mvn spring-boot:run