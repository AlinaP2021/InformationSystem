FROM maven:3.9.6-amazoncorretto-17

WORKDIR /app/nsi
COPY . .

WORKDIR /app/nsi
RUN mvn clean install

CMD mvn spring-boot:run