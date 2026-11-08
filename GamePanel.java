import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel {
    

    public GamePanel(int screenWidth, int screenHeight) {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);

        Timer timer = new Timer(16, e -> {
            update();   
            repaint();  
        });
        timer.start();
    }

    public void update() {
        
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        
        g.setColor(Color.WHITE);
        g.drawString("Game is running at 60 FPS", 50, 50);
    }
}