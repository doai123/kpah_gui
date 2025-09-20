package javax.microedition.midlet;

/**
 * Stub implementation of MIDlet for compilation purposes
 * This is not a functional implementation - just allows compilation
 */
public abstract class MIDlet {
    
    public MIDlet() {
        // Stub constructor
    }
    
    protected abstract void startApp();
    
    protected abstract void pauseApp();
    
    protected abstract void destroyApp(boolean unconditional);
    
    public final void notifyDestroyed() {
        // Stub implementation
    }
    
    public final boolean platformRequest(String URL) {
        // Stub implementation
        return false;
    }
    
    public final String getAppProperty(String key) {
        // Stub implementation
        return null;
    }
    
    public final void resumeRequest() {
        // Stub implementation
    }
    
    public final void notifyPaused() {
        // Stub implementation
    }
}