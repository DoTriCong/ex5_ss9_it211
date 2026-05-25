# Phân tích JSON Log

## 1. JSON log dễ parse và phân tích tự động
- JSON log có cấu trúc key-value rõ ràng.
- Các hệ thống như ELK hoặc Datadog có thể tự động đọc các field như:
    - timestamp
    - level
    - requestId
    - errorMessage
- Điều này giúp tạo dashboard, biểu đồ và cảnh báo realtime dễ dàng.

## 2. JSON log hỗ trợ tìm kiếm và truy vết hiệu quả
- Có thể filter log theo requestId, level hoặc serviceName cực nhanh.
- Giúp truy vết toàn bộ luồng request trong hệ thống Microservices.
- Dễ thống kê số lượng lỗi theo thời gian hoặc theo từng service.