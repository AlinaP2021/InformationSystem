FROM maven:3.9.6-amazoncorretto-17

WORKDIR /app/auth
COPY . .

WORKDIR /app/auth
RUN mvn clean install

CMD mvn spring-boot:run