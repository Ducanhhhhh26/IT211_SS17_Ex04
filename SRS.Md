Tổng quan

Trong vai trò kiến trúc sư hệ thống tại một công ty công nghệ, bạn đang đứng trước một thách thức quan trọng: lựa chọn phương pháp xác thực tối ưu cho một Blockchain Explorer mới. Hệ thống này không chỉ phục vụ hàng triệu người dùng toàn cầu mà còn yêu cầu khả năng mở rộng vượt trội và hiệu suất cao trên nhiều nền tảng (web, mobile) và môi trường phân tán.

Bối cảnh & Nghiệp vụ

Hệ thống Blockchain Explorer cho phép người dùng theo dõi các giao dịch, địa chỉ ví công khai. Đối với người dùng đã đăng ký, các tính năng nâng cao như theo dõi ví cụ thể và tạo cảnh báo sẽ được cung cấp. Mục tiêu chính là đảm bảo trải nghiệm người dùng liền mạch, nhanh chóng và ổn định, bất kể quy mô tăng trưởng hay vị trí địa lý của người dùng.

Quy tắc nghiệp vụ

Để đạt được mục tiêu này, hệ thống xác thực phải tuân thủ nghiêm ngặt các quy tắc sau:

Khả năng mở rộng (Scalability) cao: Hệ thống cần xử lý hàng triệu người dùng truy cập đồng thời mà không ảnh hưởng đến hiệu suất.
Hoạt động hiệu quả qua API và dịch vụ phân tán: Xác thực phải hoạt động trơn tru trên các ứng dụng di động, giao diện web và giữa nhiều microservices khác nhau trong kiến trúc phân tán.
Vấn đề hiện tại

Đội ngũ kỹ thuật đang đối mặt với một cuộc tranh luận gay gắt: Nên sử dụng Session-based Authentication truyền thống hay chuyển đổi sang JSON Web Token (JWT)? Một phe tin rằng Session-based quen thuộc và dễ triển khai, nhưng lại lo ngại về hiệu suất và khả năng mở rộng khi đối mặt với lượng người dùng khổng lồ. Ngược lại, phe ủng hộ JWT nhận thấy tiềm năng về scalability và tích hợp microservices, nhưng lại băn khoăn về độ phức tạp khi triển khai.

Yêu cầu nộp bài

Phần 1 - Phân tích logic: Dựa trên bối cảnh của Blockchain Explorer và các tài liệu đã học, hãy phân tích ưu và nhược điểm của Session-based Authentication so với JWT trong việc giải quyết các quy tắc nghiệp vụ (scalability, cross-device, microservices) của hệ thống. Bạn sẽ đề xuất giải pháp nào và tại sao?
Phần 2 - Thực thi: Viết một báo cáo ngắn gọn (khoảng 300-500 từ) trình bày các điểm phân tích và đề xuất của bạn. Trong đó, cần chỉ ra ít nhất 2 ưu điểm và 2 nhược điểm của mỗi phương pháp trong ngữ cảnh cụ thể này.