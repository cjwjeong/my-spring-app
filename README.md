# Spring Boot Boilerplate

Kotlin + Spring Boot 보일러플레이트입니다. 비즈니스 로직은 제거하고 공통 인프라 구성을 남겼습니다.

## 포함된 구성

### 애플리케이션 기본
- Spring Boot 3.5.x + Kotlin 1.9.x
- 패키지 기본 구조: `com.template.base`
- HealthCheckController (`/health`)

### 공통 인프라
- 글로벌 예외 처리 (`@ControllerAdvice`)
- Swagger(OpenAPI) 설정
- Jackson 설정
- WebClient 설정
- CORS 설정 (환경변수 기반)

### 데이터/캐시
- MySQL (Spring Data JDBC) + Flyway
- Redis 설정

### 외부 연동 기본
- JWT 의존성
- AWS S3 설정
- SMTP 메일 설정

### 운영/배포
- Dockerfile
- Docker Compose (로컬/프로덕션)
- GitHub Actions CI/CD 샘플
- Kubernetes 샘플 매니페스트 (`k8s/`)

### 설정/환경변수
- `.env.example` 제공
- `application.yaml`은 환경변수로 추상화

## 요구 사항

- Java 17
- Docker (MySQL, Redis)

## 로컬 실행

```bash
docker-compose up -d
./gradlew bootRun
```

## 테스트 실행

```bash
./gradlew test
```
