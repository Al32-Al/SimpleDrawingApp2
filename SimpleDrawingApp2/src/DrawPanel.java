import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DrawPanel extends JPanel implements ActionListener {
    private final int PANEL_WIDTH;
    private final int PANEL_HEIGHT;
    private final int TIMER_DELAY;
    private Timer timer;
    private int ticksFromStart = 0;

    private Spaceship ship;

    public DrawPanel(final int width, final int height, final int timerDelay) {
        this.PANEL_WIDTH = width;
        this.PANEL_HEIGHT = height;
        this.TIMER_DELAY = timerDelay;
        timer = new Timer(timerDelay, this);
        timer.start();

        ship = new Spaceship(100, 200, 150, 80, new Color(70, 130, 180));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        drawBackground(g2d);


        drawSun(g2d);

        drawClouds(g2d);

        ship.draw(g2d);

        drawSea(g2d);
    }

    private void drawBackground(Graphics2D g2d) {
        GradientPaint skyGradient = new GradientPaint(
                0, 0, new Color(135, 206, 235),
                0, PANEL_HEIGHT/2, new Color(240, 248, 255)
        );
        g2d.setPaint(skyGradient);
        g2d.fillRect(0, 0, PANEL_WIDTH, PANEL_HEIGHT/2);

        GradientPaint seaGradient = new GradientPaint(
                0, PANEL_HEIGHT/2, new Color(30, 144, 255),
                0, PANEL_HEIGHT, new Color(25, 25, 112)
        );
        g2d.setPaint(seaGradient);
        g2d.fillRect(0, PANEL_HEIGHT/2, PANEL_WIDTH, PANEL_HEIGHT/2);
    }

    private void drawSun(Graphics2D g2d) {
        g2d.setColor(new Color(255, 255, 150));
        g2d.fillOval(PANEL_WIDTH - 100, 50, 60, 60);

        g2d.setColor(new Color(255, 255, 150, 100));
        for (int i = 0; i < 12; i++) {
            double angle = i * Math.PI / 6;
            int x1 = PANEL_WIDTH - 70 + (int)(40 * Math.cos(angle));
            int y1 = 80 + (int)(40 * Math.sin(angle));
            int x2 = PANEL_WIDTH - 70 + (int)(70 * Math.cos(angle));
            int y2 = 80 + (int)(70 * Math.sin(angle));
            g2d.drawLine(x1, y1, x2, y2);
        }
    }

    private void drawClouds(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);

        g2d.fillOval(200, 80, 60, 40);
        g2d.fillOval(230, 70, 70, 50);
        g2d.fillOval(260, 80, 60, 40);

        g2d.fillOval(400, 120, 50, 35);
        g2d.fillOval(430, 110, 65, 45);
        g2d.fillOval(470, 120, 50, 35);

        g2d.fillOval(600, 90, 55, 40);
        g2d.fillOval(630, 80, 75, 50);
        g2d.fillOval(680, 90, 55, 40);
    }

    private void drawSea(Graphics2D g2d) {
        g2d.setColor(new Color(255, 255, 255, 100));
        for (int i = 0; i < 20; i++) {
            int waveX = i * 40 + (int)(Math.sin(ticksFromStart * 0.05 + i) * 10);
            int waveY = PANEL_HEIGHT/2 + 10 + (int)(Math.sin(ticksFromStart * 0.03 + i * 0.5) * 5);
            g2d.drawLine(waveX, waveY, waveX + 30, waveY);
        }
    }

    @Override
    public void actionPerformed(final ActionEvent e) {
        if (e.getSource() == timer) {
            ship.update();
            ship.setX((ship.getX() + 2) % (PANEL_WIDTH + 200));
            repaint();
            ticksFromStart++;
        }
    }
}