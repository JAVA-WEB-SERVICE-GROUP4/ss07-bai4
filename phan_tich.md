# Phân tích

## So sánh @RestControllerAdvice vs @AfterThrowing

| Tiêu chí | @RestControllerAdvice | @AfterThrowing |
|----------|----------------------|----------------|
| Phạm vi hoạt động | Tầng Web/Controller | Tầng Service/Business |
| JSON trả về |  Có thể tùy biến JSON |  Không can thiệp HTTP Response |
| Ghi log ngầm |  Không phù hợp |  Phù hợp để ghi log chi tiết |
| Tách biệt logic | Tách biệt xử lý lỗi ở Web | Tách biệt xử lý lỗi ở Service |

## Lựa chọn
- **HTTP Response cho Client** → @RestControllerAdvice
- **Audit log nội bộ** → @AfterThrowing

## Kết hợp
- Client nhận JSON gọn gàng.
- Nội bộ có log chi tiết để debug.
- Không cần try-catch lồng nhau trong Service.
