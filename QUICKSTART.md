# 🚀 QUICK START GUIDE

## Cách nhanh nhất để chạy ứng dụng

### Option 1: IntelliJ IDEA (KHUYẾN NGHỊ - Dễ nhất)

1. **Download IntelliJ IDEA Community** (miễn phí)
   - Link: https://www.jetbrains.com/idea/download/
2. **Mở project**
   - File → Open → Chọn thư mục `sudoku-javafx`
   - IntelliJ sẽ tự động nhận diện Maven project
3. **Chạy**
   - Mở file `SudokuApplication.java`
   - Click vào nút ▶️ màu xanh bên cạnh dòng `public static void main(String[] args)`
   - IntelliJ sẽ tự động download JavaFX và dependencies
   - Ứng dụng sẽ mở trong vài giây!

**Thời gian**: 5-10 phút (bao gồm download IDE)

---

### Option 2: VS Code

1. **Cài Extensions**
   - Mở VS Code
   - Cài extension: "Extension Pack for Java"
2. **Mở project**
   - File → Open Folder → Chọn `sudoku-javafx`
3. **Cài Maven** (nếu chưa có)
   ```powershell
   # Sử dụng Chocolatey
   choco install maven
   ```
4. **Chạy**
   - Mở Terminal trong VS Code
   - Chạy lệnh:
   ```powershell
   mvn javafx:run
   ```

**Thời gian**: 15-20 phút (bao gồm cài Maven)

---

### Option 3: Command Line (Maven)

**Yêu cầu**: Java 11+ và Maven đã cài đặt

```powershell
# 1. Di chuyển vào thư mục project
cd "C:\Users\Mokie\Desktop\huancnttuet\sudoku-javafx"

# 2. Build project
mvn clean install

# 3. Chạy ứng dụng
mvn javafx:run

# 4. Chạy tests (optional)
mvn test
```

**Thời gian**: 5 phút (nếu đã có Maven)

---

## Kiểm tra nhanh

### Kiểm tra Java

```powershell
java -version
```

Cần: Java 11 trở lên

### Kiểm tra Maven

```powershell
mvn -version
```

### Nếu chưa có Maven

Download từ: https://maven.apache.org/download.cgi

---

## Sử dụng ứng dụng

1. **Puzzle mẫu đã được load sẵn** khi khởi động
2. Nhấn nút **"Giải"** → Xem kết quả
3. Hoặc **nhập puzzle mới**:
   - Xóa bảng (nút "Xóa")
   - Nhập số 1-9 vào các ô
   - Để trống ô chưa biết
   - Nhấn "Giải"

---

## Troubleshooting nhanh

### "mvn not recognized"

→ Sử dụng **Option 1 (IntelliJ IDEA)** - không cần Maven

### "JavaFX runtime components missing"

→ Sử dụng **Option 1 (IntelliJ IDEA)** - tự động xử lý

### Lỗi khác

→ Xem file `INSTALLATION.md` để biết thêm chi tiết

---

## Demo Video (Ảnh minh họa)

```
┌──────────────────────────────────────────┐
│   SUDOKU SOLVER - Backtracking          │
├──────────────────────────────────────────┤
│  ┌───────────────────────────────────┐  │
│  │ 5  3  . │ .  7  . │ .  .  .       │  │
│  │ 6  .  . │ 1  9  5 │ .  .  .       │  │
│  │ .  9  8 │ .  .  . │ .  6  .       │  │
│  ├─────────┼─────────┼─────────      │  │
│  │ 8  .  . │ .  6  . │ .  .  3       │  │
│  │ 4  .  . │ 8  .  3 │ .  .  1       │  │
│  │ 7  .  . │ .  2  . │ .  .  6       │  │
│  ├─────────┼─────────┼─────────      │  │
│  │ .  6  . │ .  .  . │ 2  8  .       │  │
│  │ .  .  . │ 4  1  9 │ .  .  5       │  │
│  │ .  .  . │ .  8  . │ .  7  9       │  │
│  └───────────────────────────────────┘  │
│                                          │
│  [  Giải  ] [ Reset ] [  Xóa  ]         │
│                                          │
│  ✓ Đã tìm thấy lời giải!                │
│  Thời gian: 2.456 ms | Đệ quy: 1,234    │
└──────────────────────────────────────────┘
```

---

## Tài liệu đầy đủ

- **README.md**: Tổng quan dự án
- **INSTALLATION.md**: Hướng dẫn chi tiết cài đặt
- **TECHNICAL_DOCS.md**: Tài liệu kỹ thuật đầy đủ

---

## Liên hệ & Hỗ trợ

Nếu gặp vấn đề, hãy:

1. Đọc `INSTALLATION.md`
2. Đọc `TECHNICAL_DOCS.md`
3. Check file log trong terminal
4. Thử lại với IntelliJ IDEA (Option 1)

---

**Happy Coding! 🎉**
