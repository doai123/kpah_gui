package javax.microedition.io;

import java.io.IOException;

public class Connector {
    
    public static Connection open(String name) throws IOException {
        return new HttpConnection();
    }
    
    public static Connection open(String name, int mode) throws IOException {
        return new HttpConnection();
    }
    
    public static Connection open(String name, int mode, boolean timeouts) throws IOException {
        return new HttpConnection();
    }
}