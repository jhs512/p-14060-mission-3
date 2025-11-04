# 과제 제출방법
- 리포지터리 FORK 후 PR 보내주세요.
- PR명 : `[BE10]홍길동`

## 테스트 실행 방법

JUnit 5 테스트를 실행하려면 다음 라이브러리가 필요합니다:

1. JUnit Jupiter API 5.9.2 이상
2. JUnit Jupiter Engine 5.9.2 이상  
3. AssertJ Core 3.24.2 이상

IntelliJ IDEA를 사용하는 경우, 프로젝트를 열면 자동으로 라이브러리를 다운로드하게 설정할 수 있습니다.

### 테스트 파일 구조

- `src/test/java/com/back/standard/util/TestUtil.java` - 표준 입출력 리다이렉션 유틸리티
- `src/test/java/com/back/standard/util/TestUtilTest.java` - TestUtil 단위 테스트
- `src/test/java/com/back/AppTestRunner.java` - 앱 테스트 실행 헬퍼
- `src/test/java/com/back/domain/wiseSaying/controller/WiseSayingControllerTest.java` - 통합 테스트

### 실행 방법

IntelliJ IDEA에서 테스트 파일을 우클릭하고 "Run '테스트명'"을 선택하거나, 전체 테스트를 실행하려면 "Run All Tests"를 선택합니다.