# Thiết kế RESTful API - Hệ thống Quản lý Công việc (Task) và Người dùng (User)

## 1. Tổng quan

Hệ thống quản lý **Task** (Công việc) và **User** (Người dùng).  
Mỗi **Task** thuộc về **một** User (quan hệ 1-n).

### Tài nguyên chính

- **Users**   → `/users`
- **Tasks**   → `/tasks`

### Quy ước đặt tên

- Sử dụng danh từ **số nhiều**
- Đường dẫn dùng **kebab-case** (chữ thường, phân cách bằng dấu gạch ngang)
- Không dùng động từ trong URI (getTasks → sai)
- Sử dụng HTTP method để biểu thị hành động
- Trả về mã trạng thái HTTP phù hợp

## 2. API Endpoints

### 2.1 Users

| Method   | Endpoint                        | Mô tả                                          | Request Body                          | Response (thành công)      | Ghi chú                              |
|----------|---------------------------------|------------------------------------------------|----------------------------------------|-----------------------------|--------------------------------------|
| GET      | `/users`                        | Lấy danh sách tất cả người dùng                | —                                      | 200 OK + List<User>         | Có thể thêm ?page= &size= sau này    |
| GET      | `/users/{id}`                   | Lấy thông tin chi tiết một người dùng          | —                                      | 200 OK + User               | 404 nếu không tìm thấy               |
| POST     | `/users`                        | Tạo mới một người dùng                         | UserCreateDTO                          | 201 Created + User          | Trả về Location header               |
| PATCH    | `/users/{id}/role`              | Cập nhật vai trò (role) của người dùng         | { "role": "ADMIN" \| "MEMBER" }        | 200 OK + User (sau update)  | Chỉ cập nhật trường role             |
| DELETE   | `/users/{id}`                   | Xóa một người dùng                             | —                                      | 204 No Content              | Có thể cần xử lý cascade hoặc kiểm tra task còn lại |

### 2.2 Tasks

| Method   | Endpoint                                      | Mô tả                                                         | Request Body                              | Response (thành công)          | Ghi chú                                      |
|----------|-----------------------------------------------|---------------------------------------------------------------|--------------------------------------------|---------------------------------|----------------------------------------------|
| GET      | `/tasks`                                      | Lấy tất cả công việc                                          | —                                          | 200 OK + List<Task>             | Có thể thêm query params lọc sau này         |
| GET      | `/tasks/{id}`                                 | Lấy chi tiết một công việc                                    | —                                          | 200 OK + Task                   | 404 nếu không tìm thấy                       |
| POST     | `/tasks`                                      | Tạo mới một công việc (chưa gắn user)                         | TaskCreateDTO                              | 201 Created + Task              | Trả về Location header                       |
| PATCH    | `/tasks/{id}/status`                          | Cập nhật trạng thái công việc                                 | { "status": "TODO" \| "IN_PROGRESS" \| "DONE" } | 200 OK + Task            | Chỉ cập nhật trường status                   |
| DELETE   | `/tasks/{id}`                                 | Xóa một công việc                                             | —                                          | 204 No Content                  |                                              |
| GET      | `/tasks?priority=high`                        | Lấy tất cả công việc có mức độ ưu tiên là "high"              | — (query param)                            | 200 OK + List<Task>             | Có thể mở rộng: ?priority=high,medium,low    |
| GET      | `/tasks?priority=high&userId=1`               | Lấy công việc ưu tiên "high" và thuộc về user có id = 1       | — (query params)                           | 200 OK + List<Task>             |                                              |
| GET      | `/users/{userId}/tasks`                       | Liệt kê **tất cả** công việc của một người dùng               | —                                          | 200 OK + List<Task>             | Rất phổ biến trong REST                      |
| POST     | `/tasks/{taskId}/assign`                      | Gắn (assign) công việc cho một người dùng                     | { "userId": 5 }                            | 200 OK + Task (đã cập nhật)     | Hoặc dùng PUT nếu muốn thay thế hoàn toàn    |
| PUT      | `/tasks/{taskId}/assignee`                    | Cập nhật / thay đổi người được giao công việc                 | { "userId": 7 }                            | 200 OK + Task                   | Alternative cách – semantic rõ ràng hơn       |

## 3. DTO gợi ý (dùng trong @RequestBody)

### UserCreateDTO

```json
{
  "username": "nguyenvanA",
  "email": "a@example.com",
  "fullName": "Nguyễn Văn A",
  "role": "MEMBER"          // optional, default "MEMBER"
}