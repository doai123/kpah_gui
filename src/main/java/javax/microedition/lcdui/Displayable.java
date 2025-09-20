package javax.microedition.lcdui;

/**
 * Stub implementation of Displayable for compilation purposes
 */
public abstract class Displayable {
    
    public Displayable() {
        // Stub constructor
    }
    
    public void addCommand(Command cmd) {
        // Stub implementation
    }
    
    public void removeCommand(Command cmd) {
        // Stub implementation
    }
    
    public void setCommandListener(CommandListener l) {
        // Stub implementation
    }
    
    public boolean isShown() {
        return false;
    }
    
    public String getTitle() {
        return "";
    }
    
    public void setTitle(String s) {
        // Stub implementation
    }
    
    public Ticker getTicker() {
        return null;
    }
    
    public void setTicker(Ticker ticker) {
        // Stub implementation
    }
    
    protected void sizeChanged(int w, int h) {
        // Stub implementation
    }
}