# LMS Spring Boot Project (Course Enrollment & Progress)

## How to run
- Java 17 and Maven required.
- From project root:
  mvn spring-boot:run

H2 console: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:lmsdb

## Sample data
- A sample course is seeded (id=10, totalLessons=20).

## Endpoints & Postman payloads

1) Enroll user
POST http://localhost:8080/courses/10/enroll
Body (JSON):
{
  "userId": 5
}

2) Complete lesson (idempotent)
POST http://localhost:8080/courses/10/lessons/3/complete
Body (JSON):
{
  "userId": 5
}

3) Get progress
GET http://localhost:8080/users/5/courses/10/progress

## Notes
- Enrollment prevents duplicates via a unique constraint.
- LessonCompletion prevents duplicates via a unique constraint, making completion idempotent.
