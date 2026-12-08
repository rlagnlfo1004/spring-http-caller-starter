# spring-http-caller-starter

외부 API 호출 공통 스타터 (caller)

외부 HTTP 호출에 필요한 공통 규약만 가볍게 담습니다. 서비스 고유 기능은 넣지 않습니다.

## 제공할 기능

- 타임아웃과 커넥션 풀 기본값
- 재시도 정책과 Retry-After 헤더 존중
- 호출 대상별 동시 호출·초당 호출 제한
- correlation-id 헤더 전달
- 호출 로그(마스킹 포함)와 호출 대상별 지연·에러 지표

## 사용 방법

```groovy
dependencies {
    implementation 'io.github.rlagnlfo1004:spring-http-caller-starter:0.0.1-SNAPSHOT'
}
```

```yaml
platform:
  http-caller:
    enabled: true   # false 면 자동 설정을 끈다
```

## 요구 사항

- Java 21
- Spring Boot 4.1

## 상태

초기 구성 단계입니다. 자동 설정 뼈대와 켜기·끄기 프로퍼티만 있습니다.
