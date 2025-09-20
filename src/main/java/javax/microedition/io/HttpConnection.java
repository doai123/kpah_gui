package javax.microedition.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class HttpConnection implements Connection {
    
    public void setRequestMethod(String method) throws IOException {
        // Stub implementation
    }
    
    public String getRequestMethod() {
        return "GET";
    }
    
    public void setRequestProperty(String key, String value) throws IOException {
        // Stub implementation
    }
    
    public String getRequestProperty(String key) {
        return null;
    }
    
    public int getResponseCode() throws IOException {
        return 200;
    }
    
    public String getResponseMessage() throws IOException {
        return "OK";
    }
    
    public long getLength() {
        return -1;
    }
    
    public String getType() {
        return "text/plain";
    }
    
    public InputStream openInputStream() throws IOException {
        return null;
    }
    
    public OutputStream openOutputStream() throws IOException {
        return null;
    }
    
    public void close() throws IOException {
        // Stub implementation
    }
}