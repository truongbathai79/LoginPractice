# LoginPractice – Android Kotlin + XML + JUnit

Dự án thực hành đăng nhập mẫu dùng Kotlin, XML Views và JUnit 4.

## Tài khoản kiểm thử
- admin / 123456
- student / 123456

Đây chỉ là tài khoản giả lập trong bài học, KHÔNG dùng cho ứng dụng thật.

## Mở bằng Android Studio
1. Giải nén ZIP.
2. Android Studio → Open → chọn thư mục `LoginPractice`.
3. Chờ Gradle Sync; cài Android SDK mà IDE yêu cầu.
4. Chọn emulator hoặc điện thoại Android.
5. Nhấn Run.

Nếu Android Studio yêu cầu chọn JDK, dùng Embedded JDK 17 hoặc JDK 17.

## Chạy unit test
Mở `app/src/test/java/com/example/loginpractice/LoginValidatorTest.kt`,
nhấn chuột phải → Run.

## Git lần đầu
Mở Terminal ở thư mục gốc dự án:
```bash
git init
git add .
git commit -m "Initial commit: LoginPractice"
git branch -M main
git remote add origin https://github.com/USERNAME/LoginPractice.git
git push -u origin main
```
Thay `USERNAME` bằng username GitHub của bạn. Nếu repository đã có remote, kiểm tra bằng `git remote -v` trước khi thêm.

## GitHub Actions
Workflow nằm ở `.github/workflows/android.yml`. Khi push lên `main`, GitHub Actions chạy unit test và build APK.

## Cấu trúc
- `app/src/main/java/.../MainActivity.kt`: xử lý giao diện.
- `LoginValidator.kt`: logic đăng nhập có thể kiểm thử.
- `app/src/main/res/layout/activity_main.xml`: giao diện.
- `app/src/test/.../LoginValidatorTest.kt`: 5 unit tests.
- `.github/workflows/android.yml`: CI build/test.

## Ghi chú
- Dự án dùng Android Gradle Plugin 8.7.3, Kotlin 2.0.21, Gradle 8.9, JDK 17, compileSdk 35.
- Android Studio có thể đề nghị nâng cấp plugin/SDK tùy phiên bản đang cài. Chỉ nâng cấp sau khi đã tạo được bản chạy ổn định.
- Unit test hiện kiểm tra logic `LoginValidator`, chưa phải kiểm thử UI trên emulator.
