# spring-study

Spring Boot 백엔드 공부 기록.

## demo

게시글 CRUD REST API (Spring Boot 4 · Spring Web · Spring Data JPA · H2 · Validation, Java 21)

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

에러 응답은 모두 같은 형식이다.

```json
{ "code": "POST_NOT_FOUND", "message": "게시글을 찾을 수 없습니다." }
```

## 학습 기록

### 2026-12-01 — 설치와 첫 CRUD

- JDK 21(Temurin), IntelliJ IDEA 설치, start.spring.io 로 프로젝트 생성
- Controller → Service → Repository 계층으로 게시글 CRUD 구현
- `JpaRepository` 상속만으로 `save`·`findAll`·`findById`·`delete` 사용
- `@Transactional` 과 변경 감지(Dirty Checking): 수정 시 `save()` 없이 UPDATE 반영
- 에러 로그는 맨 아래 `Caused by:` 부터 읽기
- 자주 한 실수 (JS 습관)
  - 람다 `=>` 가 아니라 `->`
  - 경로 변수 `"/${id}"` 가 아니라 `"/{id}"` (`${}` 는 설정값 참조)
  - 어노테이션 뒤에 `;` 붙이지 않기
  - 같은 URL·메서드 매핑이 두 개면 `Ambiguous mapping` 으로 서버가 안 뜸
  - `@SpringBootApplication` 패키지 하위에 있어야 컴포넌트 스캔됨

### 2026-12-02 — 응답 DTO, 예외 처리 통일

- **응답 DTO**: `PostResponse` record 로 응답, 엔티티는 Service 밖으로 내보내지 않음
  - 이유: 민감 필드 노출, DB 구조 변경이 API 를 깨뜨림, 연관관계 순환 참조
  - `list.stream().map(PostResponse::from).toList()` = JS `list.map(PostResponse.from)`
  - `::` 는 메서드 참조 (`post -> PostResponse.from(post)` 줄임)
- **예외 처리 통일**: `common/exception`
  - `ErrorCode` enum(상태 코드 + 메시지), `BusinessException`, `ApiError` record
  - `@RestControllerAdvice` = 전역 Error Boundary
  - `@Valid` 실패(`MethodArgumentNotValidException`)도 같은 형식으로 400 응답
  - `ResponseEntity` 는 JPA 엔티티가 아니라 HTTP 응답 객체 (≈ `NextResponse.json`)
- **IntelliJ**: 상위 폴더를 열면 Gradle 프로젝트로 인식 안 돼서 자동완성·빨간 줄이 없음 → `build.gradle` 이 있는 `demo` 폴더를 직접 열기
- `cannot find symbol` 은 대부분 오타, `symbol:` 줄의 철자 확인

### 다음

- [ ] 페이징 (`Pageable`, `PageResponse`)
- [ ] 생성·수정 시간 자동 기록 (JPA Auditing)
- [ ] PostgreSQL 연결, 댓글 연관관계
- [ ] Spring Security + JWT
