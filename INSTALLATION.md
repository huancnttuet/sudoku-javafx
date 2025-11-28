# HƯỚNG DẪN CÀI ĐẶT VÀ CHẠY

## Cài đặt công cụ cần thiết

### 1. Cài đặt Java JDK 11+

- Download từ: https://www.oracle.com/java/technologies/downloads/
- Hoặc sử dụng OpenJDK: https://adoptium.net/
- Kiểm tra cài đặt: `java -version`

### 2. Cài đặt Maven

**Cách 1: Sử dụng Chocolatey (Windows)**

```powershell
choco install maven
```

**Cách 2: Download thủ công**

1. Download từ: https://maven.apache.org/download.cgi
2. Giải nén vào thư mục (ví dụ: `C:\Program Files\Maven`)
3. Thêm vào PATH:
   - System Properties → Environment Variables
   - Thêm `C:\Program Files\Maven\bin` vào PATH
4. Kiểm tra: `mvn -version`

**Cách 3: Sử dụng Maven Wrapper (đã có sẵn trong project)**

```powershell
# Không cần cài Maven, dùng wrapper
.\mvnw.cmd clean install
```

### 3. Cài đặt IDE (Tuỳ chọn)

- **VS Code** với extensions:
  - Extension Pack for Java
  - Maven for Java
- **IntelliJ IDEA** (recommended cho JavaFX)
- **Eclipse** với JavaFX plugin

## Các lệnh Maven quan trọng

### Build project

```bash
mvn clean install
```

### Chạy tests

```bash
mvn test
```

### Chạy ứng dụng JavaFX

```bash
mvn javafx:run
```

### Compile mà không chạy tests

```bash
mvn clean install -DskipTests
```

### Tạo JAR file

```bash
mvn clean package
```

## Chạy từ IDE

### VS Code

1. Mở thư mục project trong VS Code
2. Cài extension "Extension Pack for Java"
3. Click chuột phải vào `SudokuApplication.java` → Run

### IntelliJ IDEA

1. Import project as Maven project
2. Build project (Ctrl+F9)
3. Run `SudokuApplication.main()` (Shift+F10)

### Eclipse

1. File → Import → Maven → Existing Maven Projects
2. Select project folder
3. Right-click project → Run As → Java Application
4. Select `SudokuApplication`

## Troubleshooting

### Lỗi: Maven không được nhận diện

- Kiểm tra Maven đã được thêm vào PATH chưa
- Restart terminal/IDE sau khi cài Maven
- Sử dụng Maven Wrapper: `.\mvnw.cmd` thay vì `mvn`

### Lỗi: JavaFX runtime components are missing

- Đảm bảo JavaFX dependencies đã được download
- Chạy: `mvn clean install` để download dependencies
- Hoặc thêm VM options: `--module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml`

### Lỗi: Tests failed

- Kiểm tra Java version (cần >= 11)
- Chạy: `mvn clean test -X` để xem log chi tiết

## Chạy nhanh (Không cần Maven)

Nếu không muốn cài Maven, compile và chạy trực tiếp:

```powershell
# 1. Tạo thư mục output
New-Item -ItemType Directory -Force -Path "out\production"

# 2. Download JavaFX SDK từ: https://gluonhq.com/products/javafx/
# Giải nén vào C:\javafx-sdk-17

# 3. Compile
javac -d out\production `
  --module-path "C:\javafx-sdk-17\lib" `
  --add-modules javafx.controls,javafx.fxml `
  -sourcepath src\main\java `
  src\main\java\com\sudoku\*.java `
  src\main\java\com\sudoku\model\*.java `
  src\main\java\com\sudoku\controller\*.java

# 4. Copy resources
Copy-Item -Recurse src\main\resources\* out\production\

# 5. Run
java --module-path "C:\javafx-sdk-17\lib" `
  --add-modules javafx.controls,javafx.fxml `
  -cp out\production `
  com.sudoku.SudokuApplication
```

## Demo nhanh nhất - Sử dụng IntelliJ IDEA

1. Download IntelliJ IDEA Community (miễn phí): https://www.jetbrains.com/idea/download/
2. Open project folder
3. IntelliJ sẽ tự động download JavaFX và dependencies
4. Click vào nút ▶️ Run bên cạnh `public static void main()`

---

**Khuyến nghị**: Sử dụng IntelliJ IDEA để chạy JavaFX đơn giản nhất!
