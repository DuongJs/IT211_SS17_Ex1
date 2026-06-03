# Phân tích Logic JWT

## Phần 1 - Phân tích logic
JWT (JSON Web Token) hoạt động dựa trên cơ chế ký số (Digital Signature). Khi máy chủ tạo ra một token, nó sử dụng một `Secret Key` (khóa bí mật) kết hợp với thuật toán ký (như HS256) để tạo ra phần chữ ký (Signature). Chữ ký này được đính kèm vào phần cuối của token.

Khi máy chủ nhận lại token để xác thực, nó cần sử dụng **đúng cái Secret Key đã dùng để ký lúc đầu** để tạo lại chữ ký từ dữ liệu của token và so sánh với chữ ký được nhận.

**Tại sao lỗi 'Invalid JWT' xảy ra?**
Trong đoạn mã trên, dòng `Key differentKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);` đã tạo ra một Secret Key hoàn toàn mới. Khi cố gắng giải mã:
1. `Jwts.parserBuilder().setSigningKey(differentKey)...` sử dụng key khác này.
2. Quá trình kiểm tra chữ ký thất bại vì `differentKey` không tạo ra cùng một chữ ký như `key` gốc đã dùng lúc tạo token.
3. Thư viện JJWT ném ra ngoại lệ `SignatureException` (hoặc các lỗi tương tự), dẫn đến thông báo "Invalid JWT".

Tóm lại, quy trình xác minh bị hỏng vì "chìa khóa" dùng để mở không khớp với "chìa khóa" dùng để khóa.
