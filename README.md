# Khi Phách Anh Hùng (KPAH) - Java ME Game

Đây là project được tạo từ việc decompile file JAR `KPAH_225.jar` - một game Java ME MIDlet.

## Thông tin Project

- **Tên game**: Khi Phách Anh Hùng
- **Phiên bản**: 1.5.9
- **Nhà phát triển**: TeaM
- **Loại**: Java ME MIDlet (MIDP-2.0, CLDC-1.0)
- **Main Class**: `game.GameMidlet`

## Cấu trúc Project

```
kpah-project/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── game/           # Main game package
│   │   │   └── defpackage/     # Obfuscated packages
│   │   └── resources/
│   │       ├── *.png           # Game images/sprites
│   │       └── META-INF/
│   │           └── MANIFEST.MF # MIDlet manifest
│   └── test/
│       └── java/
├── pom.xml
├── README.md
└── .gitignore
```

## Yêu cầu hệ thống

- Java 8 hoặc cao hơn
- Maven 3.6+
- Java ME SDK (để test MIDlet)

## Cách build project

```bash
# Build project
mvn clean compile

# Tạo JAR file
mvn clean package

# Chạy tests (nếu có)
mvn test
```

## Lưu ý quan trọng

1. **Code đã bị obfuscated**: Nhiều class và method có tên không có nghĩa (a.class, aa.class, etc.)
2. **Java ME dependencies**: ✅ **ĐÃ FIXED** - Tôi đã tạo stub classes trong javax.microedition.*
3. **Decompiled code**: Code có thể không hoàn hảo 100% do quá trình decompile
4. **Compilation errors**: Có ~100 syntax errors do decompiler tạo ra invalid Java syntax (dấu ?? thay vì kiểu dữ liệu)

## Cách chạy game

Để chạy game này, bạn cần:
1. Java ME emulator (như WTK - Wireless Toolkit)
2. Hoặc thiết bị hỗ trợ Java ME

## File gốc

- **File JAR gốc**: `KPAH_225.jar` (1.1MB)
- **Số class files**: 808 files
- **Decompiled bằng**: jadx v1.5.3

## Cấu trúc Game

- **Main MIDlet**: `game.GameMidlet`
- **Game assets**: Các file PNG trong resources
- **Game logic**: Được phân tán trong các package đã bị obfuscated

## Compilation Status

✅ **Java ME Dependencies**: FIXED - Tạo được stub classes
❌ **Syntax Errors**: 100 lỗi do decompiler tạo invalid syntax

### Cách fix lỗi compile:

1. **Tự động fix bằng IDE**:
   ```bash
   # Mở project trong IntelliJ IDEA hoặc VS Code
   # Sử dụng Auto-fix cho các lỗi syntax
   ```

2. **Hoặc fix thủ công**:
   - Tìm tất cả dòng chứa `??` và thay bằng kiểu dữ liệu phù hợp
   - Các lỗi thường là: `?? variable = ...` → `Object variable = ...`

3. **Script tự động**:
   ```bash
   # Tìm và thay thế các pattern lỗi
   find src/main/java -name "*.java" -exec sed -i 's/?? /Object /g' {} \;
   ```

## Development

Nếu muốn phát triển tiếp:
1. **Fix syntax errors trước** - sử dụng cách ở trên
2. Đọc hiểu code từ `game.GameMidlet` 
3. Reverse engineer các class đã bị obfuscated
4. Refactor và đổi tên các class/method cho có nghĩa
5. Thêm documentation và tests

## License

Code này được decompile từ file JAR gốc. Vui lòng tôn trọng bản quyền của tác giả gốc.