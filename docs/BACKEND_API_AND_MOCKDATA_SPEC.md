# Walking Assistance Backend, API, Mock Data Specification

## 1. 문서 목적
- Android 앱 개발에서 필요한 백엔드 구현 영역을 정의한다.
- 현재 코드에 작성된 API 인터페이스/DTO를 기준으로 상세 API 명세를 제공한다.
- 현재 앱이 사용하는 목업 데이터의 출처와 구조를 정리한다.

## 2. 기준 코드
- API 인터페이스: `WalkingAssistanceAndroid/core/network/src/main/java/com/walkingassistance/core/network/api/WalkingAssistanceApi.kt`
- DTO 모델: `WalkingAssistanceAndroid/core/network/src/main/java/com/walkingassistance/core/network/model/NetworkModels.kt`
- Retrofit 클라이언트: `WalkingAssistanceAndroid/core/network/src/main/java/com/walkingassistance/core/network/ApiClient.kt`
- UI 목업 데이터:
  - `WalkingAssistanceAndroid/feature/guardian/src/main/java/com/walkingassistance/feature/guardian/presentation/GuardianHomeScreen.kt`
  - `WalkingAssistanceAndroid/feature/guardian/src/main/java/com/walkingassistance/feature/guardian/presentation/GuardianSettingsScreen.kt`
  - `WalkingAssistanceAndroid/feature/walker/src/main/java/com/walkingassistance/feature/walker/presentation/WalkerSettingsScreen.kt`

## 3. 공통 통신 규칙

### 3.1 Base URL
- `ApiClient.create(baseUrl = "...")`로 런타임 주입
- 현재 웹 Edge Function 기준 예시:
  - `https://catpchqztrlvykxhdnee.supabase.co/functions/v1/`

### 3.2 공통 헤더
- `Content-Type: application/json` (항상 추가)
- `Authorization: Bearer <token>` (토큰 공급자가 null/blank가 아닐 때만 추가)

### 3.3 타임아웃
- Connect timeout: 15초
- Read timeout: 20초
- Write timeout: 20초

### 3.4 로깅
- `enableLogging = true`일 때 HTTP Body 로깅
- 릴리스 빌드에서는 로깅 비활성 권장

## 4. 백엔드 구현 필요 영역

### 4.1 인증/계정
- 회원가입, 로그인, 세션 갱신, 로그아웃
- 프로필 조회/수정
- 사용자 역할(`walker`, `guardian`) 변경
- 회원탈퇴 시 연결/알림 정리

### 4.2 보행자-보호자 연결
- 초대 생성/취소/조회/만료
- 초대 수락, 연결 해제
- 연결 상태 이력 관리

### 4.3 안전 이벤트
- 이벤트 타입: 낙상, 경로이탈, SOS, 배터리 부족, 오프라인
- 상태: `open`, `acknowledged`, `resolved`
- SOS 중복 방지(멱등키, 상태머신)

### 4.4 위치/상태/기록
- 위치 업로드
- 배터리, 온라인 상태 업로드
- 보행 세션 시작/종료
- 일일 요약 조회

### 4.5 알림/푸시
- 보호자 알림 설정 CRUD
- 디바이스 토큰 등록
- 푸시 발송 파이프라인

### 4.6 화상통화 시그널링
- 통화 세션 생성
- SDP offer/answer 교환
- ICE candidate 교환
- 통화 종료 처리

## 5. API 상세 명세

## 5.1 Existing Edge Function API (현재 서버에 존재)

### 5.1.1 회원가입
- Method: `POST`
- Path: `/make-server-3bb61fd1/signup`
- Auth: 익명 키 또는 서버 허용 정책
- Request DTO: `SignUpRequestDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `email` | String | Y | 가입 이메일 |
| `password` | String | Y | 비밀번호 |
| `name` | String | Y | 사용자명 |
| `phone` | String | N | 전화번호 |

- Response DTO: `SignUpResponseDto`

| Field | Type | Description |
|---|---|---|
| `success` | Boolean | 성공 여부 |
| `user` | `AuthUserDto` | 생성된 유저 |
| `user.id` | String | 유저 ID |

### 5.1.2 프로필 조회
- Method: `GET`
- Path: `/make-server-3bb61fd1/profile`
- Auth: Bearer 토큰 필요
- Request Body: 없음
- Response DTO: `UserProfileDto`

| Field | Type | Nullable | Description |
|---|---|---:|---|
| `id` | String | N | 사용자 ID |
| `email` | String | N | 이메일 |
| `name` | String | N | 이름 |
| `phone` | String | Y | 전화번호 |
| `user_type` | String | Y | `walker` 또는 `guardian` |
| `created_at` | String | Y | 생성 시각 (ISO-8601) |
| `updated_at` | String | Y | 수정 시각 (ISO-8601) |

### 5.1.3 사용자 타입 변경
- Method: `POST`
- Path: `/make-server-3bb61fd1/update-user-type`
- Auth: Bearer 토큰 필요
- Request DTO: `UpdateUserTypeRequestDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `user_type` | String | Y | `walker` 또는 `guardian` |

- Response DTO: `UpdateUserTypeResponseDto`

| Field | Type | Description |
|---|---|---|
| `success` | Boolean | 성공 여부 |
| `profile` | `UserProfileDto` | 갱신된 프로필 |

### 5.1.4 보호자 연결
- Method: `POST`
- Path: `/make-server-3bb61fd1/connect-guardian`
- Auth: Bearer 토큰 필요
- Request DTO: `ConnectGuardianRequestDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `guardian_email` | String | Y | 연결할 보호자 이메일 |

- Response DTO: `ConnectGuardianResponseDto`

| Field | Type | Description |
|---|---|---|
| `success` | Boolean | 성공 여부 |
| `connection_id` | String | 생성된 연결 ID |

### 5.1.5 알림 생성
- Method: `POST`
- Path: `/make-server-3bb61fd1/create-alert`
- Auth: Bearer 토큰 필요
- Request DTO: `CreateAlertRequestDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `alert_type` | String | Y | 예: `emergency`, `obstacle`, `video_request` |
| `message` | String | Y | 알림 메시지 |
| `location` | `GeoPointDto` | N | 위치 |
| `location.latitude` | Double | N | 위도 |
| `location.longitude` | Double | N | 경도 |
| `distance` | Double | N | 거리값 |

- Response DTO: `CreateAlertResponseDto`

| Field | Type | Description |
|---|---|---|
| `success` | Boolean | 성공 여부 |
| `alerts` | `List<AlertDto>` | 보호자별 생성 알림 |

### 5.1.6 알림 조회
- Method: `GET`
- Path: `/make-server-3bb61fd1/alerts`
- Auth: Bearer 토큰 필요
- Query: 없음
- Response DTO: `AlertsResponseDto`

| Field | Type | Description |
|---|---|---|
| `alerts` | `List<AlertDto>` | 알림 목록 |

### 5.1.7 헬스체크
- Method: `GET`
- Path: `/make-server-3bb61fd1/health`
- Auth: 선택
- Response DTO: `HealthResponseDto`

| Field | Type | Description |
|---|---|---|
| `status` | String | 상태 문자열 |
| `timestamp` | String | 서버 시각 (ISO-8601) |

## 5.2 Recommended Production API (코드 스캐폴딩 기준)

### 5.2.1 초대 생성
- Method: `POST`
- Path: `/invites`
- Request DTO: `CreateInviteRequestDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `expires_in_minutes` | Int | N | 만료 분, 기본값 1440 |

- Response DTO: `CreateInviteResponseDto`

| Field | Type | Description |
|---|---|---|
| `invite` | `InviteDto` | 생성 초대 |

### 5.2.2 초대 목록 조회
- Method: `GET`
- Path: `/invites`
- Query:

| Name | Type | Required | Default | Description |
|---|---|---:|---|---|
| `status` | String | N | `pending` | 상태 필터 |

- Response DTO: `InviteListResponseDto`

| Field | Type | Description |
|---|---|---|
| `invites` | `List<InviteDto>` | 초대 목록 |

### 5.2.3 초대 취소
- Method: `DELETE`
- Path: `/invites/{inviteId}`
- Path Params:

| Name | Type | Description |
|---|---|---|
| `inviteId` | String | 초대 ID |

- Response Body: 없음

### 5.2.4 초대 수락
- Method: `POST`
- Path: `/invites/{token}/accept`
- Path Params:

| Name | Type | Description |
|---|---|---|
| `token` | String | 초대 토큰 |

- Request DTO: `AcceptInviteRequestDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `device_name` | String | N | 수락 디바이스명 |

- Response DTO: `InviteDto`

### 5.2.5 연결 해제
- Method: `DELETE`
- Path: `/connections/{connectionId}`
- Path Params:

| Name | Type | Description |
|---|---|---|
| `connectionId` | String | 연결 ID |

- Response Body: 없음

### 5.2.6 이벤트 목록 조회
- Method: `GET`
- Path: `/events`
- Query:

| Name | Type | Required | Default | Description |
|---|---|---:|---|---|
| `status` | String | N | `open` | 상태 필터 |

- Response DTO: `EventListResponseDto`

| Field | Type | Description |
|---|---|---|
| `events` | `List<EventDto>` | 이벤트 목록 |

### 5.2.7 이벤트 확인(ack)
- Method: `PATCH`
- Path: `/events/{eventId}/ack`
- Path Params:

| Name | Type | Description |
|---|---|---|
| `eventId` | String | 이벤트 ID |

- Response DTO: `EventDto`

### 5.2.8 이벤트 해결(resolve)
- Method: `PATCH`
- Path: `/events/{eventId}/resolve`
- Path Params:

| Name | Type | Description |
|---|---|---|
| `eventId` | String | 이벤트 ID |

- Response DTO: `EventDto`

### 5.2.9 SOS 이벤트 생성
- Method: `POST`
- Path: `/events/sos`
- Request DTO: `CreateSosEventRequestDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `message` | String | Y | SOS 설명 |
| `location` | `GeoPointDto` | N | SOS 시 위치 |

- Response DTO: `AlertDto`

### 5.2.10 보행자 위치 업로드
- Method: `POST`
- Path: `/walkers/{walkerId}/location`
- Path Params:

| Name | Type | Description |
|---|---|---|
| `walkerId` | String | 보행자 ID |

- Request DTO: `WalkerLocationUpdateRequestDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `latitude` | Double | Y | 위도 |
| `longitude` | Double | Y | 경도 |
| `captured_at` | String | Y | 측정 시각 (ISO-8601) |

- Response Body: 없음

### 5.2.11 보행자 상태 업로드
- Method: `POST`
- Path: `/walkers/{walkerId}/status`
- Path Params:

| Name | Type | Description |
|---|---|---|
| `walkerId` | String | 보행자 ID |

- Request DTO: `WalkerStatusUpdateRequestDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `battery_percent` | Int | Y | 배터리 퍼센트 |
| `is_online` | Boolean | Y | 온라인 여부 |
| `last_active_at` | String | Y | 최근 활동 시각 |

- Response Body: 없음

### 5.2.12 보호자 관점 보행자 상태 조회
- Method: `GET`
- Path: `/guardians/me/walkers/status`
- Response DTO: `WalkerStatusListResponseDto`

| Field | Type | Description |
|---|---|---|
| `walkers` | `List<WalkerStatusDto>` | 보행자 상태 목록 |

### 5.2.13 보호자 관점 보행자 위치 조회
- Method: `GET`
- Path: `/guardians/me/walkers/locations`
- Response DTO: `WalkerStatusListResponseDto`

| Field | Type | Description |
|---|---|---|
| `walkers` | `List<WalkerStatusDto>` | 보행자 위치/상태 목록 |

### 5.2.14 단일 보행자 상태 조회
- Method: `GET`
- Path: `/walkers/{walkerId}/status`
- Path Params:

| Name | Type | Description |
|---|---|---|
| `walkerId` | String | 보행자 ID |

- Response DTO: `WalkerStatusDto`

### 5.2.15 보행 세션 시작
- Method: `POST`
- Path: `/walk-sessions/start`
- Request DTO: `WalkSessionStartRequestDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `started_at` | String | Y | 시작 시각 |

- Response DTO: `WalkSessionStartResponseDto`

| Field | Type | Description |
|---|---|---|
| `session_id` | String | 세션 ID |

### 5.2.16 보행 세션 종료
- Method: `POST`
- Path: `/walk-sessions/{sessionId}/end`
- Path Params:

| Name | Type | Description |
|---|---|---|
| `sessionId` | String | 세션 ID |

- Request DTO: `WalkSessionEndRequestDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `ended_at` | String | Y | 종료 시각 |
| `total_distance_km` | Double | Y | 이동 거리(km) |
| `total_duration_minutes` | Int | Y | 소요 시간(분) |
| `anomaly_count` | Int | Y | 이상감지 건수 |

- Response Body: 없음

### 5.2.17 일일 보행 요약 조회
- Method: `GET`
- Path: `/walk-sessions/daily-summary`
- Query:

| Name | Type | Required | Description |
|---|---|---:|---|
| `walkerId` | String | Y | 보행자 ID |
| `date` | String | Y | 날짜(예: `2026-02-19`) |

- Response DTO: `WalkDailySummaryDto`

### 5.2.18 알림 설정 조회
- Method: `GET`
- Path: `/notification-settings`
- Response DTO: `NotificationSettingsDto`

### 5.2.19 알림 설정 저장
- Method: `PUT`
- Path: `/notification-settings`
- Request DTO: `NotificationSettingsDto`
- Response DTO: `NotificationSettingsDto`

### 5.2.20 디바이스 토큰 등록
- Method: `POST`
- Path: `/devices/fcm-token`
- Request DTO: `RegisterDeviceTokenRequestDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `fcm_token` | String | Y | FCM 토큰 |
| `device_id` | String | Y | 기기 식별자 |
| `device_name` | String | N | 기기 이름 |

- Response Body: 없음

### 5.2.21 통화 세션 생성
- Method: `POST`
- Path: `/calls`
- Request DTO: `CreateCallRequestDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `walker_id` | String | Y | 보행자 ID |
| `guardian_id` | String | Y | 보호자 ID |

- Response DTO: `CallSessionDto`

### 5.2.22 Offer 전송
- Method: `POST`
- Path: `/calls/{callId}/offer`
- Path Params:

| Name | Type | Description |
|---|---|---|
| `callId` | String | 통화 ID |

- Request DTO: `SessionDescriptionDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `sdp` | String | Y | SDP 문자열 |
| `type` | String | Y | `offer` 또는 `answer` |

- Response Body: 없음

### 5.2.23 Answer 전송
- Method: `POST`
- Path: `/calls/{callId}/answer`
- Request DTO: `SessionDescriptionDto`
- Response Body: 없음

### 5.2.24 ICE Candidate 전송
- Method: `POST`
- Path: `/calls/{callId}/ice-candidate`
- Request DTO: `IceCandidateDto`

| Field | Type | Required | Description |
|---|---|---:|---|
| `sdp_mid` | String | N | SDP mid |
| `sdp_mline_index` | Int | N | m-line index |
| `candidate` | String | Y | candidate 문자열 |

- Response Body: 없음

### 5.2.25 통화 종료
- Method: `POST`
- Path: `/calls/{callId}/end`
- Path Params:

| Name | Type | Description |
|---|---|---|
| `callId` | String | 통화 ID |

- Response Body: 없음

## 5.3 공통 응답 모델 상세

### 5.3.1 AlertDto
| Field | Type | Nullable | Description |
|---|---|---:|---|
| `id` | String | N | 알림 ID |
| `walker_id` | String | N | 보행자 ID |
| `guardian_id` | String | N | 보호자 ID |
| `alert_type` | String | N | 알림 타입 |
| `message` | String | N | 메시지 |
| `location` | `GeoPointDto` | Y | 위치 |
| `distance` | Double | Y | 거리 |
| `resolved` | Boolean | N | 해결 여부 |
| `created_at` | String | N | 생성 시각 |

### 5.3.2 InviteDto
| Field | Type | Nullable | Description |
|---|---|---:|---|
| `id` | String | N | 초대 ID |
| `token` | String | N | 초대 토큰 |
| `walker_id` | String | N | 보행자 ID |
| `status` | String | N | 초대 상태 |
| `expires_at` | String | N | 만료 시각 |
| `created_at` | String | N | 생성 시각 |

### 5.3.3 EventDto
| Field | Type | Nullable | Description |
|---|---|---:|---|
| `id` | String | N | 이벤트 ID |
| `walker_id` | String | N | 보행자 ID |
| `guardian_id` | String | Y | 보호자 ID |
| `type` | String | N | 이벤트 타입 |
| `priority` | String | N | 우선순위 |
| `status` | String | N | 상태 |
| `message` | String | N | 메시지 |
| `location` | `GeoPointDto` | Y | 위치 |
| `distance_meters` | Double | Y | 거리(미터) |
| `created_at` | String | N | 생성 시각 |
| `acknowledged_at` | String | Y | 확인 시각 |
| `resolved_at` | String | Y | 해결 시각 |

### 5.3.4 WalkerStatusDto
| Field | Type | Nullable | Description |
|---|---|---:|---|
| `walker_id` | String | N | 보행자 ID |
| `battery_percent` | Int | N | 배터리 |
| `is_online` | Boolean | N | 온라인 여부 |
| `last_active_at` | String | N | 최근 활동 시각 |
| `location` | `GeoPointDto` | Y | 위치 |

### 5.3.5 WalkDailySummaryDto
| Field | Type | Nullable | Description |
|---|---|---:|---|
| `walker_id` | String | N | 보행자 ID |
| `date` | String | N | 요약 날짜 |
| `total_distance_km` | Double | N | 총 거리 |
| `total_duration_minutes` | Int | N | 총 시간 |
| `anomaly_count` | Int | N | 이상감지 건수 |

### 5.3.6 NotificationSettingsDto
| Field | Type | Nullable | Description |
|---|---|---:|---|
| `notify_fall` | Boolean | N | 낙상 알림 |
| `notify_route_deviation` | Boolean | N | 경로이탈 알림 |
| `notify_sos` | Boolean | N | SOS 알림 |
| `notify_battery_low` | Boolean | N | 배터리 알림 |
| `notify_sound` | Boolean | N | 소리 알림 |
| `notify_vibration` | Boolean | N | 진동 알림 |

### 5.3.7 CallSessionDto
| Field | Type | Nullable | Description |
|---|---|---:|---|
| `id` | String | N | 통화 ID |
| `walker_id` | String | N | 보행자 ID |
| `guardian_id` | String | N | 보호자 ID |
| `status` | String | N | 통화 상태 |
| `created_at` | String | N | 생성 시각 |
| `ended_at` | String | Y | 종료 시각 |

## 5.4 에러 처리 정책(권장)
- HTTP 상태 코드 사용:
  - `400` 잘못된 요청
  - `401` 인증 실패
  - `403` 권한 없음
  - `404` 대상 없음
  - `409` 충돌(중복 SOS/중복 연결)
  - `429` 과호출
  - `500` 서버 오류
- 응답 포맷 권장: `ApiEnvelope<T>`

| Field | Type | Description |
|---|---|---|
| `success` | Boolean? | 성공 여부 |
| `code` | Int? | 앱 내부 에러 코드 |
| `message` | String? | 사용자/로그 메시지 |
| `data` | T? | 실제 데이터 |

## 6. 현재 목업 데이터 상세

## 6.1 Android Guardian Home
- 하드코딩 알림 3건:
  - 낙상(1분 전, 미확인)
  - 경로이탈(5분 전, 미확인)
  - 낙상(25분 전, 확인완료)
- 보행자 2명:
  - 보행자 1(김영수): 강남구 테헤란로 152, 배터리 72%
  - 보행자 2(이수진): 송파구 올림픽로 300, 배터리 35%
- 지도 마커 좌표 비율 고정:
  - `(0.33, 0.42)`, `(0.68, 0.58)`

## 6.2 Android Guardian Settings
- 연결된 보행자 2명 하드코딩:
  - 연결일 `2026-01-10`, `2026-02-01`
- 알림 토글은 로컬 상태만 변경

## 6.3 Android Walker Settings
- 연결된 보호자 1명 하드코딩:
  - 보호자(김영희), 연결일 `2026-01-15`
- 대기 초대는 클라이언트 생성:
  - 토큰 suffix 6자리 랜덤
  - 생성시각 `"방금 전"`
  - 24시간 만료 문구만 있고 서버 만료 로직 없음

## 6.4 SOS/안전 이벤트 목업
- 화면 상태 플래그(`sosSent`) 중심 동작
- 실제 API 전송, 재시도, 멱등키 사용 미구현

## 7. 서버 연동 전환 체크리스트
1. `WalkingAssistanceApi` 엔드포인트와 실제 서버 라우트 일치 확인
2. DTO 필드명 snake_case/camelCase 일치 확인
3. 시간 필드 ISO-8601 형식 통일
4. SOS 멱등키/중복 방지 정책 확정
5. 알림 상태 전이(`open -> acknowledged -> resolved`) 서버 규칙 확정
6. 통화 시그널링 세션 TTL/정리 정책 확정
7. FCM 토큰 회전/무효화 처리 확정

## 8. 문서 통합 이력
- 기존 `API_CODE_SPEC.md` 내용을 본 문서로 통합 완료
- API 상세 명세는 본 문서를 단일 소스로 사용
