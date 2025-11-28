# Sudoku Solver - Backtracking Algorithm

Ứng dụng giải Sudoku sử dụng thuật toán **Backtracking** với giao diện JavaFX.

## 📋 Mô tả

Chương trình cho phép người dùng nhập lưới Sudoku 9×9 và tự động tìm lời giải hợp lệ sử dụng thuật toán Backtracking đệ quy. Ứng dụng cũng thống kê và hiển thị thời gian giải cùng số lần gọi đệ quy.

## 🎯 Tính năng

- ✅ **Nhập Puzzle**: Nhập số từ 1-9 hoặc để trống cho các ô chưa biết
- ✅ **Giải Sudoku**: Sử dụng thuật toán Backtracking đệ quy
- ✅ **Validation**: Kiểm tra tính hợp lệ của puzzle (row, column, block 3×3)
- ✅ **Giao diện JavaFX**: UI đẹp, dễ sử dụng với màu sắc phân biệt các khối
- ✅ **Thống kê hiệu năng**: Hiển thị thời gian giải và số lần đệ quy
- ✅ **Puzzle mẫu**: Tự động load puzzle mẫu để demo
- ✅ **Reset & Clear**: Xóa hoặc reset về trạng thái ban đầu
- ✅ **Highlight Solution**: Số được solver điền vào hiển thị màu xanh

## 🏗️ Cấu trúc dự án

```
sudoku-javafx/
├── src/
│   ├── main/
│   │   ├── java/com/sudoku/
│   │   │   ├── SudokuApplication.java          # Main JavaFX Application
│   │   │   ├── controller/
│   │   │   │   └── SudokuController.java       # UI Controller
│   │   │   └── model/
│   │   │       ├── SudokuBoard.java            # Ma trận 2D model
│   │   │       └── SudokuSolver.java           # Backtracking algorithm
│   │   └── resources/
│   │       └── fxml/
│   │           └── sudoku.fxml                 # UI Layout
│   └── test/
│       └── java/com/sudoku/
│           └── SudokuSolverTest.java           # JUnit tests
└── pom.xml                                     # Maven configuration
```

## 🔧 Công nghệ sử dụng

- **Java 11+**: Ngôn ngữ lập trình
- **JavaFX 17**: Framework giao diện người dùng
- **Maven**: Quản lý dependencies và build
- **JUnit 5**: Framework testing tự động

## 📊 Cấu trúc dữ liệu & Thuật toán

### SudokuBoard (Ma trận 2 chiều)

```java
private int[][] board;  // Ma trận 9×9 lưu trữ trạng thái
```

**Methods chính:**

- `getCell(row, col)`: Lấy giá trị tại ô
- `setCell(row, col, value)`: Đặt giá trị vào ô
- `isValid(row, col, value)`: Kiểm tra hợp lệ (row, column, block 3×3)
- `isEmpty(row, col)`: Kiểm tra ô trống
- `clear()`: Xóa toàn bộ bảng
- `clone()`: Tạo bản sao

### SudokuSolver (Backtracking Algorithm)

**Thuật toán đệ quy:**

```
1. Tìm ô trống đầu tiên (từ trái sang phải, trên xuống dưới)
2. Nếu không còn ô trống → Puzzle đã được giải ✓
3. Thử các số từ 1-9:
   a. Kiểm tra số đó có hợp lệ không (row, col, block 3×3)
   b. Nếu hợp lệ → Đặt số vào ô
   c. Đệ quy giải tiếp cho ô tiếp theo
   d. Nếu tìm được lời giải → Return true
   e. Nếu không → Backtrack (xóa số, thử số khác)
4. Nếu không có số nào phù hợp → Return false (backtrack)
```

**Methods chính:**

- `solve(SudokuBoard)`: Giải puzzle, trả về true/false
- `isValidBoard(SudokuBoard)`: Kiểm tra puzzle có hợp lệ
- `getSolvingTimeMillis()`: Thời gian giải (ms)
- `getRecursiveCalls()`: Số lần gọi đệ quy

## 🚀 Cách chạy

### 1. Yêu cầu hệ thống

- Java JDK 11 trở lên
- Maven 3.6+

### 2. Build project

```bash
mvn clean install
```

### 3. Chạy ứng dụng

```bash
mvn javafx:run
```

### 4. Chạy tests

```bash
mvn test
```

## 📖 Hướng dẫn sử dụng

1. **Nhập Puzzle**:

   - Nhập số từ 1-9 vào các ô
   - Để trống các ô chưa biết
   - Ứng dụng tự động load puzzle mẫu khi khởi động

2. **Giải Puzzle**:

   - Nhấn nút **"Giải"**
   - Chương trình sẽ tìm lời giải và hiển thị
   - Số màu xanh là các số được solver điền vào
   - Thời gian giải sẽ được hiển thị bên dưới

3. **Reset**:

   - Nhấn **"Reset"** để quay về trạng thái ban đầu (trước khi giải)

4. **Xóa**:
   - Nhấn **"Xóa"** để xóa toàn bộ bảng

## 🧪 Testing

Project có bộ test JUnit 5 với các test cases:

- ✅ Giải puzzle Easy, Medium, Hard
- ✅ Xử lý puzzle không có lời giải
- ✅ Xử lý bảng trống
- ✅ Xử lý bảng đã được giải
- ✅ Kiểm tra validation methods
- ✅ Test performance và benchmark
- ✅ Test clone functionality

Chạy tests:

```bash
mvn test
```

## 📈 Thống kê hiệu năng

Ứng dụng log thông tin hiệu năng:

- **Thời gian giải**: Tính bằng nanoseconds và milliseconds
- **Số lần đệ quy**: Đếm số lần gọi hàm backtracking

Ví dụ output console:

```
========== SUDOKU SOLVER PERFORMANCE ==========
Thời gian giải: 2.456 ms
Thời gian giải: 2,456,000 nanoseconds
Số lần gọi đệ quy: 1,234
===============================================
```

## 🎨 Giao diện

- **Grid 9×9**: Mỗi ô là TextField có border đậm phân biệt các khối 3×3
- **Màu nền**: Khối 3×3 có màu xen kẽ để dễ nhìn
- **Buttons**: 3 nút Giải, Reset, Xóa với màu sắc khác nhau
- **Status**: Hiển thị trạng thái và thông tin hiệu năng
- **Instructions**: Hướng dẫn sử dụng ngay trong UI

## 📝 Sample Puzzle

Puzzle mẫu được tự động load khi khởi động:

```
5 3 . | . 7 . | . . .
6 . . | 1 9 5 | . . .
. 9 8 | . . . | . 6 .
------+-------+------
8 . . | . 6 . | . . 3
4 . . | 8 . 3 | . . 1
7 . . | . 2 . | . . 6
------+-------+------
. 6 . | . . . | 2 8 .
. . . | 4 1 9 | . . 5
. . . | . 8 . | . 7 9
```

## 👨‍💻 Tác giả

Dự án Sudoku Solver với Backtracking Algorithm

## 📄 License

Free to use for educational purposes.
