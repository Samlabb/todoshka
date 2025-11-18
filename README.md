# Smart To-Do 📝

Простое и красивое приложение для управления задачами (To-Do List) с бэкендом на **Spring Boot** и фронтендом на **HTML/CSS/JavaScript**.

## Описание проекта

**Smart To-Do** — это полнофункциональное веб-приложение, позволяющее:
- ✅ Создавать, редактировать и удалять задачи
- 🎯 Устанавливать приоритеты (LOW, MEDIUM, HIGH)
- 📅 Добавлять сроки выполнения (deadline)
- 📝 Добавлять описания к задачам
- 🔍 Фильтровать и искать задачи
- 💾 Автоматически сохранять все в базе данных

## Технологический стек

### Backend
- **Java 21**
- **Spring Boot 3.5.7**
- **Spring Data JPA** (работа с БД)
- **PostgreSQL** (база данных)
- **Maven** (управление зависимостями)

### Frontend
- **HTML5 + CSS3** (красивый интерфейс с градиентами)
- **Vanilla JavaScript** (без фреймворков)
- **Fetch API** (запросы к серверу)

## Структура проекта

```
todo/
├── src/
│   ├── main/
│   │   ├── java/org/example/todo/
│   │   │   ├── TodoApplication.java          # Главный класс приложения
│   │   │   ├── Controller/
│   │   │   │   ├── TaskController.java       # REST API контроллер
│   │   │   │   └── HelloController.java
│   │   │   ├── Service/
│   │   │   │   └── TaskService.java          # Бизнес-логика
│   │   │   ├── Repository/
│   │   │   │   └── TaskRepository.java       # Работа с БД
│   │   │   ├── Entity/
│   │   │   │   └── Task.java                 # Модель данных
│   │   │   └── DTO/
│   │   │       └── TaskDTO.java              # DTO для API
│   │   └── resources/
│   │       ├── application.properties.sample # Шаблон конфигурации
│   │       └── static/
│   │           └── index.html                # Главная страница (UI)
│   └── test/                                  # Тесты
├── pom.xml                                    # Зависимости Maven
├── .gitignore                                 # Git настройки
└── README.md                                  # Этот файл
```

## Установка и запуск

### Требования
- **JDK 21** (или выше)
- **PostgreSQL 12+**
- **Maven 3.6+** (идёт с проектом как `mvnw`/`mvnw.cmd`)
- **Git** (для клонирования)

### Шаг 1: Клонировать репозиторий
```bash
git clone https://github.com/<ваш-ник>/todoshka.git
cd todoshka
```

### Шаг 2: Создать копию файла конфигурации
**На Windows (PowerShell):**
```powershell
Copy-Item src\main\resources\application.properties.sample src\main\resources\application.properties
```

**На macOS/Linux (Bash):**
```bash
cp src/main/resources/application.properties.sample src/main/resources/application.properties
```

### Шаг 3: Настроить конфигурацию БД
Откройте файл `src/main/resources/application.properties` и отредактируйте:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/todo_db
spring.datasource.username=postgres
spring.datasource.password=ВАШ_ПАРОЛЬ_ЗДЕСЬ
```

Подставьте:
- `localhost:5433` — адрес и порт вашего PostgreSQL сервера
- `postgres` — имя пользователя в БД
- `ВАШ_ПАРОЛЬ_ЗДЕСЬ` — ваш пароль к БД

### Шаг 4: Убедиться, что PostgreSQL запущен
- **Windows**: откройте Services, найдите `PostgreSQL` и проверьте, что он запущен
- **macOS**: если установлен через Homebrew: `brew services list`
- **Linux**: `sudo systemctl status postgresql`

### Шаг 5: Запустить приложение
**На Windows (PowerShell):**
```powershell
.\mvnw.cmd spring-boot:run
```

**На macOS/Linux:**
```bash
./mvnw spring-boot:run
```

### Шаг 6: Открыть приложение
Откройте браузер и перейдите на:
```
http://localhost:8080/
```

Готово! 🎉

## API Endpoints

Приложение предоставляет следующие REST API endpoints:

### Получить все задачи
```
GET /api/tasks?priority=LOW&search=test
```
Параметры (опциональные):
- `priority` — фильтр по приоритету (LOW, MEDIUM, HIGH)
- `search` — поиск по названию задачи
- `sort` — сортировка (например, deadline)

**Ответ:** Массив задач

### Получить задачу по ID
```
GET /api/tasks/{id}
```

**Ответ:** Объект задачи

### Создать новую задачу
```
POST /api/tasks
Content-Type: application/json

{
  "title": "Купить молоко",
  "description": "Добавить в список покупок",
  "priority": "HIGH",
  "deadline": "2025-12-01"
}
```

**Ответ:** Созданная задача (с ID, сгенерированным сервером)

### Обновить задачу
```
PUT /api/tasks/{id}
Content-Type: application/json

{
  "title": "Купить хлеб",
  "description": "Булку",
  "completed": true,
  "priority": "MEDIUM",
  "deadline": "2025-12-02"
}
```

**Ответ:** Обновленная задача

### Удалить задачу
```
DELETE /api/tasks/{id}
```

**Ответ:** 204 No Content (если успешно)

## Примеры запросов (PowerShell)

### Получить все задачи
```powershell
Invoke-RestMethod -Uri http://localhost:8080/api/tasks -Method GET
```

### Создать задачу
```powershell
$body = @{
    title = "Подучить Java"
    description = "Прочитать про Spring Boot"
    priority = "HIGH"
    deadline = "2025-12-15"
} | ConvertTo-Json

Invoke-RestMethod -Uri http://localhost:8080/api/tasks `
    -Method Post `
    -Body $body `
    -ContentType 'application/json'
```

### Обновить задачу (отметить как выполненную)
```powershell
$body = @{
    title = "Подучить Java"
    completed = $true
    priority = "HIGH"
} | ConvertTo-Json

Invoke-RestMethod -Uri http://localhost:8080/api/tasks/1 `
    -Method Put `
    -Body $body `
    -ContentType 'application/json'
```

### Удалить задачу
```powershell
Invoke-RestMethod -Uri http://localhost:8080/api/tasks/1 -Method Delete
```

## Разработка

### Запустить тесты
```bash
./mvnw test
```

### Собрать проект в JAR
```bash
./mvnw clean package
```

JAR файл будет создан в `target/todo-0.0.1-SNAPSHOT.jar`

### Запустить из JAR
```bash
java -jar target/todo-0.0.1-SNAPSHOT.jar
```

## Возможные проблемы и решения

### Ошибка: "No compiler is provided in this environment"
- **Причина:** Установлена JRE вместо JDK
- **Решение:** Установите JDK 21 и убедитесь, что `JAVA_HOME` указывает на JDK, а не JRE

### Ошибка: "Connection refused" при подключении к БД
- **Причина:** PostgreSQL не запущен
- **Решение:** Запустите PostgreSQL; убедитесь в правильности host/port в `application.properties`

### Таблица `tasks` не создаётся
- **Причина:** `spring.jpa.hibernate.ddl-auto=create-drop` пересоздаёт таблицу при каждом запуске
- **Решение:** Текущая настройка `update` обновляет таблицу, если нужно удалить данные — используйте `create`

### UI не загружается на http://localhost:8080/
- **Причина:** Статические файлы не на месте или приложение не запущено
- **Решение:** Убедитесь, что `src/main/resources/static/index.html` существует; проверьте логи приложения

## Безопасность

⚠️ **Важно:** Файл `src/main/resources/application.properties` содержит пароль БД и добавлен в `.gitignore`, чтобы не загружаться на GitHub. Используйте файл `application.properties.sample` как шаблон.

## Лицензия

MIT License

## Автор

Разработано как учебный проект для изучения Spring Boot и полного цикла веб-разработки.

## Контакты

Для вопросов или предложений открывайте Issues в репозитории GitHub.

---

**Happy coding! 🚀**
