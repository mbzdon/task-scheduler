# task-scheduler

Biblioteka Java do rejestrowania i wykonywania zadań odroczonych (scheduled tasks)
z obsługą ponowień, konfigurowalnym backoffem i niezależnością od bazy danych.

## Moduły

| Moduł | Opis |
|---|---|
| `task-scheduler-core` | Publiczne API, model, retry/backoff, executor. Bez zależności. |
| `task-scheduler-store-memory` | `TaskStore` w pamięci (testy, prototyp). |
| `task-scheduler-store-jdbc` | `TaskStore` oparty o JDBC. |
| `task-scheduler-jackson` | `PayloadSerializer` oparty o Jacksona. |
| `task-scheduler-spring-boot-starter` | Autokonfiguracja i properties dla Spring Boot. |
| `example` | Przykładowa aplikacja. |

## Build

```bash
./gradlew build
```

Wymaga JDK 25.
