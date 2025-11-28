# TÀI LIỆU KỸ THUẬT - SUDOKU SOLVER

## 1. TỔNG QUAN DỰ ÁN

### 1.1 Mục tiêu

Xây dựng ứng dụng giải Sudoku sử dụng thuật toán **Backtracking** với giao diện JavaFX, thống kê hiệu năng và testing tự động.

### 1.2 Công nghệ

- **Ngôn ngữ**: Java 11+
- **UI Framework**: JavaFX 17
- **Build Tool**: Maven
- **Testing**: JUnit 5
- **IDE**: VS Code

---

## 2. KIẾN TRÚC HỆ THỐNG

### 2.1 Mô hình MVC (Model-View-Controller)

```
┌─────────────────────────────────────────┐
│           SudokuApplication             │
│         (JavaFX Main Class)             │
└────────────┬────────────────────────────┘
             │
             ▼
┌─────────────────────────────────────────┐
│              VIEW                        │
│         sudoku.fxml                      │
│  (GridPane 9x9, Buttons, Labels)        │
└────────────┬────────────────────────────┘
             │
             ▼
┌─────────────────────────────────────────┐
│           CONTROLLER                     │
│       SudokuController.java              │
│  (UI Logic, Validation, Events)         │
└────────────┬────────────────────────────┘
             │
             ▼
┌─────────────────────────────────────────┐
│             MODEL                        │
│  ┌─────────────────────────────────┐    │
│  │   SudokuBoard.java              │    │
│  │   (Ma trận 2D, Validation)      │    │
│  └─────────────┬───────────────────┘    │
│                │                         │
│  ┌─────────────▼───────────────────┐    │
│  │   SudokuSolver.java             │    │
│  │   (Backtracking Algorithm)      │    │
│  └─────────────────────────────────┘    │
└─────────────────────────────────────────┘
```

---

## 3. CẤU TRÚC DỮ LIỆU

### 3.1 SudokuBoard - Ma trận 2 chiều

```java
private int[][] board;  // Ma trận 9x9
```

**Độ phức tạp:**

- Không gian: O(n²) = O(81) = O(1) (n=9 cố định)
- Truy cập: O(1)
- Validation: O(n) = O(9) = O(1)

**Các phương thức chính:**

| Method                     | Độ phức tạp | Mô tả             |
| -------------------------- | ----------- | ----------------- |
| `getCell(row, col)`        | O(1)        | Lấy giá trị tại ô |
| `setCell(row, col, value)` | O(1)        | Đặt giá trị vào ô |
| `isValid(row, col, value)` | O(n)        | Kiểm tra hợp lệ   |
| `clear()`                  | O(n²)       | Xóa toàn bộ bảng  |
| `clone()`                  | O(n²)       | Tạo bản sao       |

### 3.2 Validation Logic

Kiểm tra 3 điều kiện:

1. **Row validation**: Kiểm tra hàng ngang

   ```java
   for (int c = 0; c < 9; c++) {
       if (c != col && board[row][c] == value) return false;
   }
   ```

2. **Column validation**: Kiểm tra cột dọc

   ```java
   for (int r = 0; r < 9; r++) {
       if (r != row && board[r][col] == value) return false;
   }
   ```

3. **Block 3×3 validation**: Kiểm tra khối 3×3
   ```java
   int blockRow = (row / 3) * 3;
   int blockCol = (col / 3) * 3;
   for (int r = blockRow; r < blockRow + 3; r++) {
       for (int c = blockCol; c < blockCol + 3; c++) {
           if (r != row && c != col && board[r][c] == value)
               return false;
       }
   }
   ```

---

## 4. THUẬT TOÁN BACKTRACKING

### 4.1 Ý tưởng

Backtracking là kỹ thuật **brute-force có tối ưu**:

- Thử tất cả các khả năng
- Loại bỏ sớm các nhánh không hợp lệ (pruning)
- Quay lui khi gặp dead-end

### 4.2 Pseudo-code

```
function solveBacktracking(board, row, col):
    // Base case: đã đến cuối bảng
    if row == 9:
        return true  // Đã giải xong

    // Tính vị trí ô tiếp theo
    nextRow = (col == 8) ? row + 1 : row
    nextCol = (col == 8) ? 0 : col + 1

    // Nếu ô đã có số, skip
    if board[row][col] != 0:
        return solveBacktracking(board, nextRow, nextCol)

    // Thử các số từ 1-9
    for num from 1 to 9:
        if isValid(row, col, num):
            board[row][col] = num              // Đặt số

            if solveBacktracking(board, nextRow, nextCol):
                return true                     // Tìm được lời giải

            board[row][col] = 0                // Backtrack

    return false  // Không tìm được lời giải
```

### 4.3 Độ phức tạp

**Worst case:**

- Thời gian: O(9^m) với m = số ô trống
  - Mỗi ô có 9 lựa chọn
  - m ô trống → 9^m khả năng
  - Thực tế: pruning giảm đáng kể
- Không gian: O(m) cho call stack đệ quy

**Best case:**

- Thời gian: O(m) - mỗi ô chỉ thử 1 số
- Không gian: O(m)

**Average case:**

- Phụ thuộc vào độ khó puzzle
- Easy puzzle: vài milliseconds
- Hard puzzle: vài chục/trăm milliseconds

### 4.4 Tối ưu hóa

Các tối ưu đã áp dụng:

1. **Early termination**: Dừng ngay khi tìm được lời giải
2. **Pruning**: Chỉ thử số hợp lệ (kiểm tra trước)
3. **Left-to-right, top-to-bottom**: Duyệt theo thứ tự tự nhiên
4. **In-place modification**: Không tạo bản sao board

Các tối ưu có thể thêm (nâng cao):

1. **Most Constrained Variable (MCV)**: Chọn ô có ít lựa chọn nhất
2. **Forward Checking**: Cập nhật domain của các ô liên quan
3. **Arc Consistency**: Loại bỏ giá trị không thể sử dụng
4. **Heuristics**: Chọn giá trị theo thứ tự ưu tiên

---

## 5. GIAO DIỆN JAVAFX

### 5.1 Cấu trúc FXML

```xml
VBox
├── Label (Title)
├── GridPane (9x9 Sudoku Grid)
│   └── TextField × 81
├── HBox (Buttons)
│   ├── Button (Giải)
│   ├── Button (Reset)
│   └── Button (Xóa)
├── Label (Status)
└── Label (Performance)
```

### 5.2 Controller Events

| Event              | Handler                 | Chức năng                              |
| ------------------ | ----------------------- | -------------------------------------- |
| Solve Button Click | `solvePuzzle()`         | Đọc input → Validate → Solve → Display |
| Reset Button Click | `resetToInitial()`      | Reset về trạng thái ban đầu            |
| Clear Button Click | `clearBoard()`          | Xóa toàn bộ bảng                       |
| TextField Input    | `textProperty.listener` | Validate input 1-9                     |

### 5.3 Styling

**Cell styling:**

- Font: 24px, bold
- Border: 1px (cell) / 2px (block boundary)
- Background: Xen kẽ màu cho các khối 3×3
- Text color: Đen (input) / Xanh (solution)

**Button styling:**

- Giải: Màu xanh lá (#27AE60)
- Reset: Màu cam (#F39C12)
- Xóa: Màu đỏ (#E74C3C)

---

## 6. THỐNG KÊ HIỆU NĂNG

### 6.1 Metrics thu thập

```java
private long solvingTimeNanos;     // Thời gian giải (ns)
private int recursiveCalls;         // Số lần đệ quy
```

### 6.2 Cách đo

```java
long startTime = System.nanoTime();
boolean result = solveBacktracking(board, 0, 0);
long endTime = System.nanoTime();
solvingTimeNanos = endTime - startTime;
```

### 6.3 Output

**Console:**

```
========== SUDOKU SOLVER PERFORMANCE ==========
Thời gian giải: 2.456 ms
Thời gian giải: 2,456,000 nanoseconds
Số lần gọi đệ quy: 1,234
===============================================
```

**UI:**

```
Thời gian: 2.456 ms | Đệ quy: 1,234 lần
```

---

## 7. TESTING (JUnit 5)

### 7.1 Test Cases

| Test                         | Input            | Expected Output        |
| ---------------------------- | ---------------- | ---------------------- |
| `testSolveValidPuzzleEasy`   | Easy puzzle      | Solved = true          |
| `testSolveValidPuzzleMedium` | Medium puzzle    | Solved = true          |
| `testSolveValidPuzzleHard`   | Hard puzzle      | Solved = true          |
| `testUnsolvablePuzzle`       | Invalid puzzle   | Valid = false          |
| `testEmptyBoard`             | Empty board      | Solved = true          |
| `testAlreadySolvedBoard`     | Solved puzzle    | Solved = true          |
| `testPerformance`            | Hard puzzle      | Time < 5000ms          |
| `testBoardValidation`        | Various inputs   | Correct validation     |
| `testClone`                  | Original board   | Independent copy       |
| `testBenchmark`              | Multiple puzzles | Performance comparison |

### 7.2 Assertions

```java
assertTrue(solved, "Puzzle should be solvable");
assertTrue(board.isSolved(), "Board should be filled");
assertTrue(solver.isValidBoard(board), "Solution valid");
assertTrue(timeMs < 5000, "Solve within 5 seconds");
```

### 7.3 Chạy tests

```bash
mvn test
```

Output:

```
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
```

---

## 8. HƯỚNG DẪN SỬ DỤNG

### 8.1 Workflow

```
1. Khởi động app
   ↓
2. Load puzzle mẫu (hoặc nhập mới)
   ↓
3. Nhấn "Giải"
   ↓
4. Xem kết quả + thống kê
   ↓
5. Reset / Clear để thử puzzle khác
```

### 8.2 Input format

- Số 1-9: Giá trị đã biết
- Ô trống: Ô cần giải
- Validation: Tự động kiểm tra input

### 8.3 Output format

- Số đen: Input ban đầu
- Số xanh: Solver điền vào
- Status: Thành công / Thất bại
- Performance: Thời gian và số đệ quy

---

## 9. MỞ RỘNG TƯƠNG LAI

### 9.1 Tính năng

- ✅ Giải Sudoku với Backtracking
- ⏳ Generate random puzzles
- ⏳ Multiple difficulty levels
- ⏳ Step-by-step visualization
- ⏳ Hint system
- ⏳ Import/Export puzzles
- ⏳ Save/Load game state
- ⏳ Leaderboard (fastest solve)

### 9.2 Tối ưu hóa

- ⏳ Implement MCV heuristic
- ⏳ Parallel solving
- ⏳ Cache intermediate results
- ⏳ Constraint propagation

### 9.3 UI/UX

- ⏳ Animation khi giải
- ⏳ Dark mode
- ⏳ Custom themes
- ⏳ Mobile responsive
- ⏳ Sound effects

---

## 10. KẾT LUẬN

### 10.1 Thành tựu

✅ **Hoàn thành đầy đủ yêu cầu:**

- Cấu trúc dữ liệu: Ma trận 2 chiều ✓
- Thuật toán: Backtracking đệ quy ✓
- Giao diện: JavaFX với GridPane ✓
- Thống kê: Log thời gian và đệ quy ✓
- Testing: JUnit với 10 test cases ✓

### 10.2 Điểm mạnh

- Code sạch, có comments đầy đủ
- Architecture rõ ràng (MVC)
- Testing coverage tốt
- UI thân thiện, dễ sử dụng
- Performance logging chi tiết
- Documentation đầy đủ

### 10.3 Bài học

- **Backtracking**: Mạnh mẽ cho bài toán constraint satisfaction
- **JavaFX**: Framework UI hiện đại cho Java
- **Testing**: Quan trọng để đảm bảo chất lượng
- **Maven**: Quản lý dependencies hiệu quả

---

**Tác giả**: Sudoku Solver Project  
**Ngày**: November 2025  
**Version**: 1.0
