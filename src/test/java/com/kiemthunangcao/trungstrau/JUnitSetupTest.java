package com.kiemthunangcao.trungstrau;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Test mẫu để kiểm tra môi trường JUnit, chưa kiểm thử nghiệp vụ ứng dụng.
 * Không cần @SpringBootTest vì các phép tính này không cần khởi động Spring.
 * Tên lớp kết thúc bằng Test để Maven Surefire tự nhận diện.
 */
class JUnitSetupTest {

    @Test // Đánh dấu một phương thức là bài kiểm thử.
    @DisplayName("Phép cộng trả về kết quả mong đợi")
    void additionReturnsExpectedResult() {
        // Arrange: chuẩn bị dữ liệu đầu vào.
        int first = 2;
        int second = 3;

        // Act: gọi chức năng cần kiểm thử.
        int actual = Math.addExact(first, second);

        // Assert: so sánh giá trị mong đợi (đứng trước) với kết quả thực tế.
        assertEquals(5, actual);
    }

    @ParameterizedTest // Chạy cùng một bài test với từng dòng dữ liệu bên dưới.
    @CsvSource({"0, 0, 0", "-2, 3, 1", "-2, -3, -5"})
    @DisplayName("Phép cộng xử lý số 0 và số âm")
    void additionHandlesDifferentInputs(int first, int second, int expected) {
        assertEquals(expected, Math.addExact(first, second));
    }

    @Test
    @DisplayName("Phát sinh ngoại lệ khi cộng vượt giới hạn int")
    void additionRejectsOverflow() {
        // Test thành công khi hàm ném đúng ngoại lệ ArithmeticException.
        assertThrows(ArithmeticException.class, () -> Math.addExact(Integer.MAX_VALUE, 1));
    }
}
