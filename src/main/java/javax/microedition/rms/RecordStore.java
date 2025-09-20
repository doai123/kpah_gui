package javax.microedition.rms;

public class RecordStore {
    
    public static RecordStore openRecordStore(String recordStoreName, boolean createIfNecessary) {
        return new RecordStore();
    }
    
    public void closeRecordStore() {
        // Stub implementation
    }
    
    public static void deleteRecordStore(String recordStoreName) {
        // Stub implementation
    }
    
    public int addRecord(byte[] data, int offset, int numBytes) {
        return 1;
    }
    
    public void deleteRecord(int recordId) {
        // Stub implementation
    }
    
    public int getNumRecords() {
        return 0;
    }
    
    public int getSize() {
        return 0;
    }
    
    public int getSizeAvailable() {
        return 1000;
    }
    
    public byte[] getRecord(int recordId) {
        return new byte[0];
    }
    
    public int getRecord(int recordId, byte[] buffer, int offset) {
        return 0;
    }
    
    public void setRecord(int recordId, byte[] newData, int offset, int numBytes) {
        // Stub implementation
    }
    
    public String getName() {
        return "";
    }
    
    public int getVersion() {
        return 1;
    }
}