# LoginPractice - Android Kotlin + JUnit + GitHub Actions

## Môi trường
- Android Studio tương thích AGP 8.5.1
- JDK 17
- Android SDK Platform 35
- Android Gradle Plugin 8.5.1
- Kotlin Android Plugin 2.0.21
- Gradle 8.7
- JUnit 4.13.2

## Tài khoản thử nghiệm
- Username: `admin`
- Password: `123456`

## Mở dự án
Mở thư mục gốc chứa `settings.gradle.kts` bằng Android Studio.
Chọn JDK 17 trong Settings > Build, Execution, Deployment > Build Tools > Gradle.

Nếu Android Studio yêu cầu Gradle Wrapper:
1. Mở Terminal của Android Studio tại thư mục gốc.
2. Nếu máy có lệnh `gradle`, chạy: `gradle wrapper --gradle-version 8.7`.
3. Nếu không có lệnh `gradle`, tạo một dự án Android mẫu bằng Android Studio để IDE tạo Gradle Wrapper, sau đó sao chép `gradlew`, `gradlew.bat`, `gradle/wrapper/gradle-wrapper.jar` và `gradle-wrapper.properties` sang dự án này.
4. Sync lại dự án.

## Chạy test trong Android Studio
Mở `LoginValidatorTest.kt`, nhấn chuột phải > Run.

Hoặc từ terminal (sau khi đã có wrapper):
`./gradlew :app:testDebugUnitTest`

## Build APK
`./gradlew :app:assembleDebug`

APK:
`app/build/outputs/apk/debug/app-debug.apk`

## GitHub Actions
Workflow tại `.github/workflows/android.yml`.
Workflow dùng Gradle 8.7 được cài trong runner, không phụ thuộc Gradle Wrapper để chạy CI.
Mỗi lần push lên `main` hoặc tạo pull request vào `main`, workflow sẽ:
1. Cài JDK 17.
2. Chuẩn bị Android SDK Platform 35 và Build Tools 35.
3. Chạy JUnit unit tests.
4. Build APK Debug.
5. Upload APK và báo cáo test vào Artifacts.

## Ghi chú nghiên cứu
Kết quả workflow cần được gắn với commit SHA được nộp. Không dùng trạng thái của HEAD mới nhất để thay thế kết quả của commit cũ.
