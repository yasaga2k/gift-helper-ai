# Gift Helper AI

Gift Helper AI — backend сервис для генерации идей подарков.

## Stack

* Java 21
* Spring Boot
* Maven (multi-module)
* PostgreSQL
* Docker
* REST API

## Architecture

Проект реализован как **модульный монолит**.

Modules:

```
core       – domain и бизнес логика  
database   – работа с БД (JPA)  
ai         – AI интеграция  
api        – REST контроллеры  
bootstrap  – запуск Spring Boot приложения
```

## Features

* генерация идей подарков через AI
* кэширование результатов
* хранение истории запросов
* REST API
* Docker deployment

## Status

🚧 In development
