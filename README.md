# spring-study

Spring Boot 백엔드 공부 기록.

## demo

게시글 CRUD REST API (Spring Web · Spring Data JPA · H2 · Validation, Java 21)

```bash
cd demo
./gradlew bootRun
```

| 메서드 | 경로 | 설명 |
|---|---|---|
| POST | /api/posts | 생성 |
| GET | /api/posts | 목록 |
| GET | /api/posts/{id} | 단건 |
| PUT | /api/posts/{id} | 수정 |
| DELETE | /api/posts/{id} | 삭제 |
