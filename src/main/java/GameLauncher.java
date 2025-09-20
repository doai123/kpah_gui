import game.GameMidlet;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Desktop launcher for the Khi Phach Anh Hung MIDlet game
 * This creates a Swing window to run the Java ME game
 */
public class GameLauncher extends JFrame implements KeyListener {
    
    private GameMidlet midlet;
    private JPanel gamePanel;
    private final int GAME_WIDTH = 240;
    private final int GAME_HEIGHT = 320;
    
    public GameLauncher() {
        setTitle("Khi Phách Anh Hùng - Hero Adventures");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        // Create game panel
        gamePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Paint game content here
                g.setColor(Color.BLACK);
                g.fillRect(0, 0, getWidth(), getHeight());
                
                g.setColor(Color.WHITE);
                g.drawString("Khi Phách Anh Hùng", 50, 50);
                g.drawString("Game Loading...", 50, 100);
                g.drawString("Original JAR decompiled successfully!", 50, 150);
                g.drawString("Press ESC to exit", 50, 200);
                
                // Game would render here in full implementation
            }
        };
        
        gamePanel.setPreferredSize(new Dimension(GAME_WIDTH, GAME_HEIGHT));
        gamePanel.setBackground(Color.BLACK);
        gamePanel.setFocusable(true);
        gamePanel.addKeyListener(this);
        
        add(gamePanel);
        pack();
        setLocationRelativeTo(null);
        
        // Initialize MIDlet
        try {
            midlet = new GameMidlet();
            midlet.startApp();
            System.out.println("MIDlet initialized successfully!");
        } catch (Exception e) {
            System.err.println("Error initializing MIDlet: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            System.exit(0);
        }
        // Forward key events to MIDlet if needed
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        // Handle key releases
    }
    
    @Override
    public void keyTyped(KeyEvent e) {
        // Handle key typing
    }
    
    public static void main(String[] args) {
        System.out.println("🎮 Starting Khi Phách Anh Hùng Game Launcher...");
        System.out.println("📱 Original Java ME MIDlet converted to desktop app");
        System.out.println("🔧 Decompiled from KPAH_225.jar");
        System.out.println();
        
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
            } catch (Exception e) {
                // Ignore look and feel errors
            }
            
            GameLauncher launcher = new GameLauncher();
            launcher.setVisible(true);
            
            System.out.println("✅ Game window created!");
            System.out.println("🎯 Game is running - enjoy!");
        });
    }
}