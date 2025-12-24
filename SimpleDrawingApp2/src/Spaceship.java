import java.awt.*;

public class Spaceship {
    private int x;
    private int y;
    private int width;
    private int height;
    private Color color;
    private int waveOffset;

    public Spaceship(final int x, final int y, final int width, final int height, final Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
        this.waveOffset = 0;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void update() {
        waveOffset = (waveOffset + 2) % 360;
    }

    public void draw(final Graphics gr) {
        Graphics2D g = (Graphics2D) gr;


        g.setColor(color);
        int[] hullX = {x, x + width/4, x + 3*width/4, x + width, x + 3*width/4, x + width/4};
        int[] hullY = {y + height/2, y, y, y + height/2, y + height, y + height};
        g.fillPolygon(hullX, hullY, 6);


        g.setColor(new Color(200, 230, 255));
        g.fillOval(x + width/3, y + height/4, width/3, height/3);

        g.setColor(Color.DARK_GRAY);
        g.fillRect(x + width/2 - 5, y - 10, 10, 15);

        g.setColor(new Color(100, 100, 100, 150));
        for (int i = 0; i < 3; i++) {
            int smokeSize = 10 + i * 5;
            int smokeY = y - 20 - i * 8 - (int)(Math.sin(waveOffset * 0.1 + i) * 3);
            g.fillOval(x + width/2 - smokeSize/2, smokeY, smokeSize, smokeSize);
        }


        g.setColor(new Color(30, 144, 255));
        for (int i = 0; i < 3; i++) {
            int waveHeight = 5;
            int waveX = x + i * 20;
            int waveY = y + height + (int)(Math.sin(waveOffset * 0.05 + i) * waveHeight);
            g.fillOval(waveX, waveY, 40, 10);
        }


        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(2));
        g.drawPolygon(hullX, hullY, 6);
        g.drawOval(x + width/3, y + height/4, width/3, height/3);
    }

    public int getX() { return x; }
    public int getY() { return y; }
}