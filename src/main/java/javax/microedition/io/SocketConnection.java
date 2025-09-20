package javax.microedition.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public interface SocketConnection extends Connection {
    String getAddress() throws IOException;
    String getLocalAddress() throws IOException;
    int getLocalPort() throws IOException;
    int getPort() throws IOException;
    int getSocketOption(byte option) throws IOException;
    void setSocketOption(byte option, int value) throws IOException;
    InputStream openInputStream() throws IOException;
    OutputStream openOutputStream() throws IOException;
}