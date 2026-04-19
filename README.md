# MiniRegister (Вариант О - Обращения)

Мини-реестр обращений студентов с использованием Java 17+, Spring Boot, Spring Data JPA, H2, Thymeleaf и Swing.

## Запуск проекта

1. Убедитесь, что установлены **Java 17+** и **Maven**.
2. Перейдите в папку проекта `miniregister` в терминале.
3. Запустите проект:
   ```bash
   mvn spring-boot:run
   ```

4. Откройте в браузере:
   - Интерфейс: http://localhost:8080/records
   - Swagger UI: http://localhost:8080/swagger-ui.html
   - H2 Console: http://localhost:8080/h2-console

## CSV экспорт/импорт

Все файлы экспортируются в папку `./storage`. Для данного варианта файлы имеют префикс `O-records-`.

- **Экспорт:**
  `POST http://localhost:8080/api/jobs/export`
- **Проверка статуса задачи:**
  `GET http://localhost:8080/api/jobs/{jobId}`
- **Импорт:** (положите файл в `./storage`, например `import.csv`)
  `POST http://localhost:8080/api/jobs/import?fileName=import.csv`

## Тесты и сборка

```bash
mvn test
mvn package
mvn site # генерация Javadoc и отчетов
```

Для запуска десктопного Swing-клиента запустите класс `DesktopClientApp.java` из IDE.
