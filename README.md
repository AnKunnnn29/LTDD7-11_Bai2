# Ứng dụng Phân loại Số chẵn/lẻ

Đây là một ứng dụng Android đơn giản được tạo ra để minh họa các khái niệm cơ bản trong phát triển Android.

## Chức năng

Ứng dụng cho phép người dùng nhập một chuỗi các số được phân tách bằng dấu phẩy. Sau khi nhấn nút "Xử lý", ứng dụng sẽ phân tích chuỗi này, tách các số ra và hiển thị chúng thành hai danh sách riêng biệt:

1.  **Số chẵn**
2.  **Số lẻ**

Kết quả sẽ được hiển thị trực tiếp trên màn hình của ứng dụng.

## Công nghệ sử dụng

*   **Ngôn ngữ**: Java
*   **Giao diện người dùng (UI)**:
    *   `ConstraintLayout` để tạo giao diện linh hoạt, cho phép dễ dàng tùy chỉnh bằng cách kéo thả trong trình chỉnh sửa thiết kế (Design Editor).
    *   Các thành phần cơ bản như `EditText` để nhập liệu, `Button` để kích hoạt hành động và `TextView` để hiển thị kết quả.

## Cách hoạt động

1.  **`activity_main.xml`**: Tệp layout này sử dụng `ConstraintLayout` để định vị các thành phần giao diện người dùng. Các "neo" (constraints) được sử dụng để tạo mối quan hệ giữa các thành phần, đảm bảo chúng được sắp xếp một cách hợp lý trên các kích thước màn hình khác nhau. Các thành phần được nhóm lại và căn giữa màn hình.

2.  **`MainActivity.java`**: Tệp Java này chứa logic xử lý của ứng dụng.
    *   Trong phương thức `onCreate`, nó liên kết các biến trong mã với các thành phần trong tệp layout (ví dụ: `findViewById`).
    *   Nó thiết lập một `OnClickListener` cho nút "Xử lý".
    *   Khi người dùng nhấn nút, mã sẽ lấy văn bản từ `EditText`, tách chuỗi thành các số riêng lẻ, chuyển đổi chúng thành số nguyên và lưu vào một `ArrayList`.
    *   Sau đó, nó lặp qua danh sách, sử dụng `StringBuilder` để tạo chuỗi kết quả cho số chẵn và số lẻ.
    *   Cuối cùng, nó cập nhật nội dung của các `TextView` tương ứng để hiển thị kết quả trên màn hình.
