package javax.microedition.lcdui;

/**
 * Stub implementation of Canvas for compilation purposes
 */
public abstract class Canvas extends Displayable {
    
    // Key constants
    public static final int UP = -1;
    public static final int DOWN = -2;
    public static final int LEFT = -3;
    public static final int RIGHT = -4;
    public static final int FIRE = -5;
    public static final int GAME_A = -6;
    public static final int GAME_B = -7;
    public static final int GAME_C = -8;
    public static final int GAME_D = -9;
    
    // Key constant ranges
    public static final int KEY_NUM0 = 48;
    public static final int KEY_NUM1 = 49;
    public static final int KEY_NUM2 = 50;
    public static final int KEY_NUM3 = 51;
    public static final int KEY_NUM4 = 52;
    public static final int KEY_NUM5 = 53;
    public static final int KEY_NUM6 = 54;
    public static final int KEY_NUM7 = 55;
    public static final int KEY_NUM8 = 56;
    public static final int KEY_NUM9 = 57;
    public static final int KEY_STAR = 42;
    public static final int KEY_POUND = 35;
    
    public Canvas() {
        // Stub constructor
    }
    
    protected abstract void paint(Graphics g);
    
    protected void keyPressed(int keyCode) {
        // Stub implementation
    }
    
    protected void keyReleased(int keyCode) {
        // Stub implementation
    }
    
    protected void keyRepeated(int keyCode) {
        // Stub implementation
    }
    
    protected void pointerPressed(int x, int y) {
        // Stub implementation
    }
    
    protected void pointerReleased(int x, int y) {
        // Stub implementation
    }
    
    protected void pointerDragged(int x, int y) {
        // Stub implementation
    }
    
    protected void showNotify() {
        // Stub implementation
    }
    
    protected void hideNotify() {
        // Stub implementation
    }
    
    protected void sizeChanged(int w, int h) {
        // Stub implementation
    }
    
    public final void repaint() {
        // Stub implementation
    }
    
    public final void repaint(int x, int y, int width, int height) {
        // Stub implementation
    }
    
    public final void serviceRepaints() {
        // Stub implementation
    }
    
    public int getWidth() {
        return 240;
    }
    
    public int getHeight() {
        return 320;
    }
    
    public boolean hasPointerEvents() {
        return false;
    }
    
    public boolean hasPointerMotionEvents() {
        return false;
    }
    
    public boolean hasRepeatEvents() {
        return true;
    }
    
    public int getKeyCode(int gameAction) {
        return 0;
    }
    
    public String getKeyName(int keyCode) {
        return "";
    }
    
    public int getGameAction(int keyCode) {
        return 0;
    }
    
    public void setFullScreenMode(boolean mode) {
        // Stub implementation
    }
}