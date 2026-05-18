Phần 1 - phân tích lỗi :
Junior dev trong team viết:

@PostMapping("/products/{productId}")

public Product updateProduct(@PathVariable String productId, @RequestBody Product p) { ... }

-> có 2 lỗi :

- @PostMapping dùng để thêm mới dữ liệu mà bài yêu cầu PUT /api/v1/products/{productId}: Cập nhật toàn bộ thông tin một
  sản phẩm theo ID - sai
- @PathVariable String productId, @RequestBody Product p: dev muốn lấy id của 2 nguồn khác nhau: lấy từ url và lấy từ
  json-> sai -> gây ra lỗi đè dữ liệu