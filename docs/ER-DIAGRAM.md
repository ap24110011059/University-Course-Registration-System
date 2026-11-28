# Entity relationship overview

```mermaid
erDiagram
 USERS ||--o{ REGISTRATIONS : makes
 COURSES ||--o{ REGISTRATIONS : receives
 USERS { bigint id PK string email UK string student_id UK string role }
 COURSES { bigint id PK string code UK string name int credits int capacity int available_seats }
 REGISTRATIONS { bigint id PK bigint student_id FK bigint course_id FK datetime registered_at string status }
```
