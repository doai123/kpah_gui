package javax.microedition.lcdui;

import javax.microedition.midlet.MIDlet;

/**
 * Stub implementation of Display for compilation purposes
 */
public class Display {
    
    private static Display instance = new Display();
    
    private Display() {
        // Stub constructor
    }
    
    public static Display getDisplay(MIDlet m) {
        return instance;
    }
    
    public void setCurrent(Displayable nextDisplayable) {
        // Stub implementation
    }
    
    public void setCurrent(Alert alert, Displayable nextDisplayable) {
        // Stub implementation
    }
    
    public Displayable getCurrent() {
        return null;
    }
    
    public boolean isColor() {
        return true;
    }
    
    public int numColors() {
        return 65536;
    }
    
    public int numAlphaLevels() {
        return 256;
    }
    
    public int getBorderStyle(boolean highlighted) {
        return 0;
    }
    
    public int getColor(int colorSpecifier) {
        return 0;
    }
    
    public void callSerially(Runnable r) {
        // Stub implementation
    }
    
    public boolean flashBacklight(int duration) {
        return false;
    }
    
    public boolean vibrate(int duration) {
        return false;
    }
    
    public int getBestImageWidth(int imageType) {
        return 0;
    }
    
    public int getBestImageHeight(int imageType) {
        return 0;
    }
}