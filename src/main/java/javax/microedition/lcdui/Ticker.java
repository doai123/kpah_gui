package javax.microedition.lcdui;

public class Ticker {
    
    private String text;
    
    public Ticker(String str) {
        this.text = str;
    }
    
    public void setString(String str) {
        this.text = str;
    }
    
    public String getString() {
        return this.text;
    }
}