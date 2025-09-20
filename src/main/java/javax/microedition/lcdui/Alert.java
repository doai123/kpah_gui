package javax.microedition.lcdui;

/**
 * Stub implementation of Alert for compilation purposes
 */
public class Alert extends Displayable {
    
    public static final int FOREVER = -2;
    
    public static final Command DISMISS_COMMAND = new Command("Dismiss", Command.OK, 0);
    
    public Alert(String title) {
        // Stub constructor
    }
    
    public Alert(String title, String alertText, Image alertImage, AlertType alertType) {
        // Stub constructor
    }
    
    public void setString(String str) {
        // Stub implementation
    }
    
    public String getString() {
        return "";
    }
    
    public void setImage(Image img) {
        // Stub implementation
    }
    
    public Image getImage() {
        return null;
    }
    
    public void setType(AlertType type) {
        // Stub implementation
    }
    
    public AlertType getType() {
        return AlertType.INFO;
    }
    
    public void setTimeout(int time) {
        // Stub implementation
    }
    
    public int getTimeout() {
        return FOREVER;
    }
    
    public void setIndicator(Gauge indicator) {
        // Stub implementation
    }
    
    public Gauge getIndicator() {
        return null;
    }
}

class AlertType {
    public static final AlertType INFO = new AlertType();
    public static final AlertType WARNING = new AlertType();
    public static final AlertType ERROR = new AlertType();
    public static final AlertType ALARM = new AlertType();
    public static final AlertType CONFIRMATION = new AlertType();
    
    private AlertType() {}
    
    public boolean playSound(Display display) {
        return false;
    }
}

class Gauge {
    public static final int INDEFINITE = -1;
    public static final int CONTINUOUS_IDLE = 0;
    public static final int INCREMENTAL_IDLE = 1;
    public static final int CONTINUOUS_RUNNING = 2;
    public static final int INCREMENTAL_UPDATING = 3;
    
    public Gauge(String label, boolean interactive, int maxValue, int initialValue) {
        // Stub constructor
    }
    
    public void setValue(int value) {
        // Stub implementation
    }
    
    public int getValue() {
        return 0;
    }
}