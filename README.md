# Chuẩn bị môi trường Unit Test với JUnit

## 1. JDK và Maven

Máy đã có OpenJDK 26 tại thời điểm cấu hình. Project đặt `java.version=21`:
Maven dùng JDK 26 để biên dịch mã với mức Java đích 21, không cần cài thêm JDK.
JDK gồm công cụ biên dịch `javac` và môi trường chạy `java`.

Chạy các lệnh sau trong thư mục `trungstrau` để kiểm tra:

```sh
java -version
javac -version
./mvnw -version
```

Project có Maven Wrapper (`mvnw` trên macOS/Linux, `mvnw.cmd` trên Windows),
không cần cài Maven riêng. Wrapper có thể cần mạng ở lần chạy đầu để tải Maven
và các dependency. Khi chuyển máy, cần JDK từ 21 trở lên tương thích với project.

## 2. Thư viện JUnit

`pom.xml` khai báo `org.junit.jupiter:junit-jupiter` với `scope=test`.
Dependency này cung cấp annotation, assertions, test tham số và engine chạy test.
Spring Boot parent quản lý phiên bản; không cần tải và chép file JAR thủ công.
Maven Surefire chạy JUnit khi thực hiện bước `test`.

## 3. Cấu trúc và cách chạy

- `src/main/java`: mã ứng dụng.
- `src/test/java`: mã kiểm thử, nên đặt tên lớp kết thúc bằng `Test` hoặc `Tests`.
- `JUnitSetupTest`: ví dụ JUnit thuần, minh họa Arrange / Act / Assert và kiểm tra ngoại lệ.
- `TrungstrauApplicationTests`: kiểm tra Spring context khởi động; đây là kiểm thử tích hợp.

Chạy toàn bộ test:

```sh
./mvnw test
```

Chỉ chạy test mẫu JUnit, không khởi động Spring:

```sh
./mvnw -Dtest=JUnitSetupTest test
```

Kết quả thành công có `Failures: 0`, `Errors: 0` và `BUILD SUCCESS`.
Báo cáo chi tiết nằm trong `target/surefire-reports`.

## 4. Trong VS Code

Nếu chưa có hỗ trợ Java Testing, cài extension **Extension Pack for Java**
(bao gồm **Test Runner for Java**). Mở thư mục project và chờ Maven import xong.
Chọn **Run Test** phía trên phương thức/lớp test, hoặc chạy bằng terminal như trên.

JUnit tự phát hiện các phương thức có `@Test`; không cần viết `main()` để chạy test.

## 5. Sửa lỗi VS Code không nhận SpringApplication

Nếu terminal chạy với classpath chứa `jdt.ls-java-project/bin` và báo
`SpringApplication cannot be resolved`, VS Code có thể đang nhận file như Java rời,
chưa import dependency Maven. Không cần thêm lại thư viện Spring Boot vào pom.

Khi mở thư mục cha `SD21031-JAV203`:

1. Mở `trungstrau/pom.xml`, dùng Command Palette (`Cmd+Shift+P` trên macOS),
   chạy **Java: Update project configuration**.
2. Nếu vẫn lỗi, chạy **Java: Clean Java Language Server Workspace** và chọn
   khởi động lại khi VS Code yêu cầu. Chờ Java import Maven xong.
3. Trong **Run and Debug**, chọn **trungstrau - Spring Boot** rồi nhấn F5.
   `.vscode/launch.json` chỉ định rõ project Maven để debugger lấy đúng classpath.

Có thể dùng **Tasks: Run Task** → **trungstrau: Run Spring Boot (Maven)**
để chạy qua Maven Wrapper, không phụ thuộc classpath của Java Language Server.
Tác vụ **trungstrau: Run JUnit tests (Maven)** chạy các bài kiểm thử.

Nếu cổng 8080 đang có ứng dụng chạy, dừng ứng dụng cũ trước khi chạy thêm lần nữa.
# trungstrau
