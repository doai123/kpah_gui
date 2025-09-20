package javax.wireless.messaging;

import javax.microedition.io.Connection;
import java.io.IOException;

/**
 * Stub implementation of MessageConnection for compilation purposes
 */
public interface MessageConnection extends Connection {
    
    public static final String TEXT_MESSAGE = "text";
    public static final String BINARY_MESSAGE = "binary";
    public static final String MULTIPART_MESSAGE = "multipart";
    
    Message newMessage(String type);
    Message newMessage(String type, String addr);
    void send(Message msg) throws IOException;
    Message receive() throws IOException;
    void setMessageListener(MessageListener l) throws IOException;
}