package re.edu.inventoryservice.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) // Tự động giấu các field null (code gọn, tối ưu băng thông)
public class ApiResponse<T> {

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();

    private int status;          // HTTP Status code hoặc Business Error Code của dự án
    private String error;        // Tên lỗi ngắn gọn (vd: "Bad Request", "Internal Server Error")
    private String message;      // Thông báo chi tiết cho user đọc
    private T data;              // Payload trả về (chỉ dùng khi thành công)
    private Object errors;       // Chi tiết lỗi (Nhận mọi thể loại: Map, List, String...)


    // ==========================================
    // CÁC HÀM TIỆN ÍCH CHO RESPONSE THÀNH CÔNG
    // ==========================================

    // 1. Thành công nhưng không cần data (VD: Xóa user thành công)
    public static <T> ApiResponse<T> success(String message) {
        return ApiResponse.<T>builder()
                .status(200)
                .message(message)
                .build();
    }

    // 2. Thành công và có kèm data (VD: Lấy danh sách, Tạo mới)
    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
                .status(200)
                .message(message)
                .data(data)
                .build();
    }


    // ==========================================
    // CÁC HÀM TIỆN ÍCH CHO RESPONSE THẤT BẠI
    // ==========================================

    // 3. Lỗi chung chung không có chi tiết (VD: Không tìm thấy ID, Lỗi sập server)
    public static <T> ApiResponse<T> error(int status, String error, String message) {
        return ApiResponse.<T>builder()
                .status(status)
                .error(error)
                .message(message)
                .build();
    }

    // 4. Lỗi có kèm danh sách chi tiết (VD: Lỗi Validation nhiều field cùng lúc)
    public static <T> ApiResponse<T> error(int status, String error, String message, Object errors) {
        return ApiResponse.<T>builder()
                .status(status)
                .error(error)
                .message(message)
                .errors(errors)
                .build();
    }
}
