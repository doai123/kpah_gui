# 🎮 Cách chạy game "Khi Phách Anh Hùng"

Game này là Java ME MIDlet, không thể chạy trực tiếp như Java app thường. Có 4 cách chính:

## 🥇 CÁCH 1: Chạy JAR gốc (Dễ nhất)

```bash
# Sử dụng JAR file gốc đã decompile
cd /Users/tongvandoai/Downloads/abc/jar/
java -jar KPAH_225.jar
```

**⚠️ Lưu ý**: JAR gốc có thể không chạy được trên macOS hiện đại vì thiếu Java ME runtime.

## 🥈 CÁCH 2: Java ME Emulator (Khuyên dùng)

### Option A: Oracle Java ME SDK

1. **Tải Oracle Wireless Toolkit (WTK)**:
   ```bash
   # Tải từ Oracle website (archive)
   # Hoặc sử dụng phiên bản open source
   wget https://github.com/phoneme-foundation/phoneme/archive/refs/heads/master.zip
   ```

2. **Chạy trong emulator**:
   ```bash
   # Với Oracle WTK
   ktoolbar
   # Import KPAH_225.jar và run
   ```

### Option B: MicroEmulator (Open Source)

```bash
# Cài đặt MicroEmulator
brew install microemulator
# Hoặc tải từ: http://www.microemu.org/

# Chạy game
java -jar microemulator.jar KPAH_225.jar
```

### Option C: Online Java ME Emulator

- Truy cập: https://www.kpalax.com/javame-emulator/
- Upload file `KPAH_225.jar`
- Click Run

## 🥉 CÁCH 3: Converter sang Desktop App

### Option A: Sử dụng PhoneME

```bash
# Clone PhoneME project
git clone https://github.com/phoneme-foundation/phoneme.git
cd phoneme

# Build cho macOS
make CDC_DIST=linux-x86-generic

# Chạy MIDlet
bin/cvm -Djavame.platform=generic -jar KPAH_225.jar
```

### Option B: J2ME Runner

```bash
# Tải J2ME Runner
curl -O https://github.com/nikita36078/J2ME-Loader/releases/download/v1.7.8/j2me-loader.jar

# Chạy game
java -jar j2me-loader.jar -jar KPAH_225.jar
```

## 🏆 CÁCH 4: Chuyển sang Modern Java (Advanced)

Nếu bạn muốn chạy như desktop app thật:

### 1. Fix compilation errors trước
```bash
# Mở project trong IntelliJ IDEA
idea kpah-project/

# Hoặc VS Code
code kpah-project/
```

### 2. Tạo Desktop wrapper
```java
// Tạo file DesktopLauncher.java
public class DesktopLauncher {
    public static void main(String[] args) {
        // Khởi tạo fake Canvas environment
        GameMidlet midlet = new GameMidlet();
        midlet.startApp();
        
        // Tạo JFrame để hiển thị game
        JFrame frame = new JFrame("Khi Phách Anh Hùng");
        // ... setup graphics context
    }
}
```

### 3. Replace Java ME APIs với Java SE
```bash
# Thay thế:
# javax.microedition.lcdui.Graphics → java.awt.Graphics2D
# javax.microedition.lcdui.Image → java.awt.image.BufferedImage
# javax.microedition.lcdui.Canvas → javax.swing.JPanel
```

## 📱 CÁCH 5: Chạy trên điện thoại thật

### Android (với J2ME Loader)
1. Tải **J2ME Loader** từ Play Store
2. Copy `KPAH_225.jar` vào điện thoại
3. Mở J2ME Loader và import JAR file
4. Chạy game

### iOS (với iDOS hoặc UTM)
1. Tải iDOS hoặc UTM emulator
2. Setup Java ME environment
3. Load JAR file và chạy

## 🔧 Debug và Troubleshooting

### Nếu game không chạy:

1. **Check Java version**:
   ```bash
   java -version  # Nên là Java 8+
   ```

2. **Enable verbose logging**:
   ```bash
   java -verbose -jar KPAH_225.jar
   ```

3. **Check screen size**:
   - Game được thiết kế cho màn hình 240x320
   - Có thể cần adjust resolution

### Lỗi thường gặp:

- **"Class not found"**: Thiếu Java ME libraries
- **"Graphics error"**: Không có display context
- **"Resource not found"**: PNG files không load được

## 🎯 Khuyến nghị

**Để test nhanh**: Dùng CÁCH 2 - MicroEmulator
**Để phát triển**: Dùng CÁCH 4 - Convert to modern Java
**Để chơi**: Dùng CÁCH 5 - J2ME Loader trên Android

## 🆘 Cần trợ giúp?

Nếu gặp vấn đề:
1. Check README.md cho thông tin về project structure
2. Xem compilation errors trong IDE
3. Test với JAR gốc trước khi dùng decompiled version

---

💡 **Pro tip**: Game này là từ thời Java ME (2005-2010), nên best experience sẽ là trên emulator hoặc điện thoại với J2ME support!