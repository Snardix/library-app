# 📚 Spring Library App

Простое веб-приложение библиотеки на Spring Boot.  
Позволяет управлять книгами и клиентами, а также отмечать взятие книги на прочтение.  

---

## 🚀 Возможности

- Просмотр, добавление, редактирование и удаление книг
- Просмотр, добавление, редактирование и удаление клиентов
- Интерфейс "взятия книги на прочтение"
- REST API `/api/readers` — JSON со всеми читающими клиентами и взятыми книгами
- Индекс по `ISBN`, кеширование ( можно добавить аннотации и @Cacheable @CacheEvict для кеширования книг, но я решил этого не делать) и пагинация для списка книг ( книги отображаются по 10 штук на странице)

---

## 🧱 Стек технологий

- **Spring Boot 3**
- **Spring Web + Thymeleaf**
- **Spring Data JPA**
- **PostgreSQL**
- **Maven**
- **HTML + CSS**

---

## ⚙️ Запуск

1. Склонировать репозиторий:
git clone https://github.com/Snardix/library-app

2. Настроить application.properties:
spring.datasource.url=jdbc:postgresql://localhost:5432/library
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update


3. Запустить:
mvn clean package
java -jar target/library-0.0.1-SNAPSHOT.jar

4. Перейти в браузере на:

http://localhost:8080/