Phần 1 – Phân tích logic

Trong đoạn code hiện tại:
Bạn không hề mở transaction (session.beginTransaction()), cũng không có commit hoặc rollback.

Khi gọi session.update(order), Hibernate ngay lập tức gửi lệnh UPDATE xuống database (vì mặc định nó sẽ flush khi cần). Do đó trạng thái đơn hàng đã bị đổi thành "PAID" trước khi lỗi xảy ra.

Sau đó hệ thống ném RuntimeException, nhưng vì không có transaction bao bọc, không có rollback(), nên dữ liệu đã ghi xuống DB không được hoàn tác.

Kết quả: đơn hàng bị cập nhật sai trạng thái, còn ví thì không trừ tiền.

 Vòng đời transaction đang thiếu:

beginTransaction() để bắt đầu giao dịch.

commit() để xác nhận khi tất cả thao tác thành công.

rollback() để hoàn tác khi có lỗi.