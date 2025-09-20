package javax.microedition.lcdui;

/**
 * Stub implementation of Graphics for compilation purposes
 */
public class Graphics {
    
    // Color constants
    public static final int COLOR_BACKGROUND = 0xFFFFFF;
    public static final int COLOR_FOREGROUND = 0x000000;
    public static final int COLOR_HIGHLIGHTED_BACKGROUND = 0x0000FF;
    public static final int COLOR_HIGHLIGHTED_FOREGROUND = 0xFFFFFF;
    public static final int COLOR_BORDER = 0x000000;
    public static final int COLOR_HIGHLIGHTED_BORDER = 0x000000;
    
    // Anchor constants
    public static final int HCENTER = 1;
    public static final int VCENTER = 2;
    public static final int LEFT = 4;
    public static final int RIGHT = 8;
    public static final int TOP = 16;
    public static final int BOTTOM = 32;
    public static final int BASELINE = 64;
    
    // Stroke constants
    public static final int SOLID = 0;
    public static final int DOTTED = 1;
    
    public Graphics() {
        // Stub constructor
    }
    
    public void setColor(int RGB) {
        // Stub implementation
    }
    
    public void setColor(int red, int green, int blue) {
        // Stub implementation
    }
    
    public int getColor() {
        return 0;
    }
    
    public void drawLine(int x1, int y1, int x2, int y2) {
        // Stub implementation
    }
    
    public void drawRect(int x, int y, int width, int height) {
        // Stub implementation
    }
    
    public void fillRect(int x, int y, int width, int height) {
        // Stub implementation
    }
    
    public void drawRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
        // Stub implementation
    }
    
    public void fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
        // Stub implementation
    }
    
    public void drawArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
        // Stub implementation
    }
    
    public void fillArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
        // Stub implementation
    }
    
    public void drawString(String str, int x, int y, int anchor) {
        // Stub implementation
    }
    
    public void drawSubstring(String str, int offset, int len, int x, int y, int anchor) {
        // Stub implementation
    }
    
    public void drawChar(char character, int x, int y, int anchor) {
        // Stub implementation
    }
    
    public void drawChars(char[] data, int offset, int length, int x, int y, int anchor) {
        // Stub implementation
    }
    
    public void drawImage(Image img, int x, int y, int anchor) {
        // Stub implementation
    }
    
    public void drawRegion(Image src, int x_src, int y_src, int width, int height, int transform, int x_dest, int y_dest, int anchor) {
        // Stub implementation
    }
    
    public void setClip(int x, int y, int width, int height) {
        // Stub implementation
    }
    
    public void clipRect(int x, int y, int width, int height) {
        // Stub implementation
    }
    
    public int getClipX() {
        return 0;
    }
    
    public int getClipY() {
        return 0;
    }
    
    public int getClipWidth() {
        return 0;
    }
    
    public int getClipHeight() {
        return 0;
    }
    
    public void translate(int x, int y) {
        // Stub implementation
    }
    
    public int getTranslateX() {
        return 0;
    }
    
    public int getTranslateY() {
        return 0;
    }
    
    public void setFont(Font font) {
        // Stub implementation
    }
    
    public Font getFont() {
        return new Font();
    }
    
    public void setStrokeStyle(int style) {
        // Stub implementation
    }
    
    public int getStrokeStyle() {
        return SOLID;
    }
}