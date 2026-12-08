import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel {
    private boolean upPressed, downPressed, leftPressed, rightPressed;
    private int playerX = 100;
    private int playerY = 100;
    private final int playerSize = 40;
    private final int playerSpeed = 4;
    public GamePanel(int screenWidth, int screenHeight) {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);

        this.setFocusable(true);
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int code = e.getKeyCode();
                if (code == KeyEvent.VK_UP) upPressed = true;
                if (code == KeyEvent.VK_DOWN) downPressed = true;
                if (code == KeyEvent.VK_LEFT) leftPressed = true;
                if (code == KeyEvent.VK_RIGHT) rightPressed = true;
            }

            @Override
            public void keyReleased(KeyEvent e) {
                int code = e.getKeyCode();
                if (code == KeyEvent.VK_UP) upPressed = false;
                if (code == KeyEvent.VK_DOWN) downPressed = false;
                if (code == KeyEvent.VK_LEFT) leftPressed = false;
                if (code == KeyEvent.VK_RIGHT) rightPressed = false;
            }
        });
        
        Timer timer = new Timer(16, e -> {
            update();   
            repaint();  
        });
        timer.start();
    }

    public void update() {
        if (upPressed) playerY -= playerSpeed;
        if (downPressed) playerY += playerSpeed;
        if (leftPressed) playerX -= playerSpeed;
        if (rightPressed) playerX += playerSpeed;
    }

    
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        

        g.setColor(Color.WHITE);
        g.fillRect(playerX, playerY, playerSize, playerSize);
    }
}