# Phân tích: Vì sao JSON Log vượt trội hơn Text Log khi đẩy lên ELK/Datadog

- JSON log có cấu trúc rõ ràng theo từng trường dữ liệu như timestamp, level, message, requestId, errorCode. Nhờ đó các hệ thống monitor như ELK hoặc Datadog có thể parse, filter, search và thống kê log dễ dàng hơn so với log text thông thường.

- JSON log hỗ trợ tốt việc truy vết và vẽ biểu đồ theo thời gian thực. Ví dụ có thể lọc toàn bộ log theo requestId, đếm số lượng ERROR theo thời gian, thống kê lỗi theo service hoặc theo errorCode. Với text log, việc trích xuất dữ liệu thường khó hơn và dễ sai hơn.