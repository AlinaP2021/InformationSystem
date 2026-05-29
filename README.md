# InformationSystem

Пример информационной системы, построенной на микросервисах

## Auth

Микросервис аутентификации и авторизации, используется:

- spring-security-oauth2-authorization-server
- форма логина по умолчанию
- один клиент для примера, зарегистрированный в профиле приложения
- подключение к БД и создание необходимых таблиц с помощью liquibase
- хранение коротких сессий в БД
- хранение выданных токенов в БД
- удаление невалидных и истекших токенов по расписанию

### spring-security-oauth2-authorization-server генерирует конечные точки:

- /oauth2/authorize?response_type=code&client_id=&redirect_uri= - для получения кода авторизации (пользователь будет
  перенаправлен на страницу входа, если нет сессии)
- /oauth2/token?grant_type=authorization_code&code=&redirect_uri= - для получения токена по коду авторизации
- /oauth2/token?grant_type=refresh_token&refresh_token= - для получения токена по токену обновления
- /oauth2/introspect?token= - для проверка токена
- /oauth2/revoke?token= - для отзыва токена

## Core

Основной микросервис ресурсов, используется:

- spring-security-oauth2-resource-server
- подключение к БД и создание необходимых таблиц с помощью liquibase
- openapi, конечные точки доступны по адресу http://localhost:8080/swagger-ui/index.html
- rabbitmq для публикации данных уведомлений
- gRPC для взаимодействия с микросервисом НСИ

Для примера реализована работа (сохранение, чтение) с пользователями, ролями, организациями, отделами

## Notification

Микросервис уведомлений, используется:

- rabbitmq для чтения данных, необходимых для формирования уведомлений
- подключение к почтовому серверу для отправки уведомлений

## Nsi

Микросервис НСИ (нормативно-справочной информации), реализован как gRPC server

## KafkaProducer

Микросервис, отправляющий сообщения в Kafka

## KafkaConsumer

Микросервис, читающий сообщения из Kafka

## SoapWebService

SOAP веб-сервис, WSDL доступен по адресу http://localhost:8087/ws/organizations.wsdl

Имеет подключение к БД, сохраняет и читает данные организаций, конечные точки:
- http://localhost:8087/ws/GetOrganizationsRequest
- http://localhost:8087/ws/GetOrganizationRequest
- http://localhost:8087/ws/CreateOrganizationRequest
- http://localhost:8087/ws/UpdateOrganizationRequest

---

Микросервисы имеют частичное покрытие unit тестами, подключен checkstyle плагин

Информационную систему можно развернуть с помощью docker compose up

Первый пользователь для входа в систему: admin/password