# Phân tích `@PathVariable` vs `@RequestParam`

## 1. Lý thuyết: So sánh

| Tiêu chí | `@PathVariable` | `@RequestParam` |
| --- | --- | --- |
| **Vị trí trên URL** | Nằm trong đường dẫn (path) như một phần của URI: `/api/v1/movies/M001` | Nằm ở chuỗi truy vấn (query string) sau dấu `?`: `/api/v1/movies?genre=Sci-Fi` |
| **Mục đích** | Dùng để định danh một tài nguyên (resource) cụ thể, bắt buộc phải có để trỏ đúng tài nguyên. | Dùng để lọc, sắp xếp, tìm kiếm hoặc truyền thêm tham số cho một tập hợp tài nguyên (thường không bắt buộc). |
| **Ví dụ** | Lấy thông tin chi tiết phim: `/movies/{id}` | Lấy danh sách phim thuộc thể loại cụ thể: `/movies?genre=Sci-Fi` |

**Tại sao dùng `@PathVariable` cho định danh và `@RequestParam` cho lọc/tìm kiếm?**
- Theo chuẩn RESTful, URI (Uniform Resource Identifier) được dùng để xác định tài nguyên. Do đó, id cụ thể của phim phải nằm trong URI (`/movies/M001`). 
- Việc lọc không thay đổi cấu trúc tài nguyên mà chỉ thay đổi cách truy vấn dữ liệu từ bộ sưu tập (collection). Vì vậy, các tham số tùy chọn như `genre` nên để ở query string (`/movies?genre=Sci-Fi`), tránh làm phình to cấp bậc đường dẫn URI không cần thiết.

## 2. Thực thi
Cả hai endpoint đã được triển khai trong file `MovieController.java`.
Dependency `spring-boot-starter-web` đã được thêm vào `build.gradle` để ứng dụng có thể hoạt động như một RESTful Web Service.
