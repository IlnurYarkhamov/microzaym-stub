# Microzaym Service

Заглушка для системы выдачи займов. Эмулирует работу.

## Технологии

- Java 21+
- Spring Boot 4.0.2
- Maven
- H2 Database
- Micrometer

# Сборка проекта

```bash
mvn clean package
```

После сборки JAR-фаил будет находиться в папке `target/microzaym-0.0.1-SNAPSHOT.jar`


# Запуск приложения

### 1. Запуск без указания профиля

```bash
java -Xms2G -Xmx4G -jar target/microzaym-0.0.1-SNAPSHOT.jar
```
- Порт: **8080**
- Задержка на DELETE: **1 сек**

### 2. Запуск с профилем test1

```bash
java -Xms2G -Xmx4G -jar target/microzaym-0.0.1-SNAPSHOT.jar --spring.profiles.active=test1
```
- Порт: **7770**
- Задерка на DELETE: **2 сек**


### 2. Запуск с профилем test1

```bash
java -Xms2G -Xmx4G -jar target/microzaym-0.0.1-SNAPSHOT.jar --spring.profiles.active=test2
```
- Порт: **7775**
- Задерка на DELETE: **4 сек**

## API endpoints

### 1. GET /v2/checkAccount

Проверяет информацию о задолжностях по карте клиента

**Параметры запроса:**
- `acc` - номер аккаунта
- `days` - кол-во записей

**Пример ответа (HTTP 202)**
```json
{
  "account": "12345",
  "vip-client": true,
  "blocked": false,
  "inn": "12345111",
  "debt": [
    {
      "sum": 1000,
      "description": "описание 1"
    },
    {
      "sum": 2000,
      "description": "описание 2"
    }
  ]
}
```

### 2. POST /v2/payment

Подтвердить платеж

**Параметры запроса:**
- `BankCode` - код банка
- `Content-Type: application/json`

**Тело запроса**
```json
{
    "sum": 12,
    "transaction_id": "Е-123",
    "need_processing": true
}
```

**Пример запроса**
```bash
curl -X 'POST' \
  'http://localhost:8080/v2/payment/' \
  -H 'accept: */*' \
  -H 'BankCode: 22' \
  -H 'Content-Type: application/json' \
  -d '{
  "sum": 12,
  "transaction_id": "Е-123",
  "need_processing": true
}'
```


**Пример ответа (HTTP 200)**
```json
{
  "transaction_id": "Е-123",
  "bank_bik": "6578102668",
  "status": "accepted",
  "contact": [
    {
      "name": "Name",
      "telecom": [
        "gmvtg8s4",
        "tivvv",
        "z7hkvdc",
        "unaq5jg"
      ]
    }
  ]
}
```

### 3. DELETE /v1/transactions/cleare/{id}

Удалить транзакцию



**Пример запроса**
```bash
curl -X DELETE "http://localhost:8080/v1/transactions/cleare/1"
```

**Пример ответа (HTTP 100)**
```
delete success
```


## Дополнительные URL

- **H2 console:** http://localhost:PORT/h2-console
- **Actuator:** http://localhost:PORT/actuator


## Логирование

Логи сохраняются в папку `logs/`:
- `stub.log` - основной лог