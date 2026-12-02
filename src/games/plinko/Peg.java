package games.plinko;
import java.awt.Color;
import java.awt.Graphics;
import menu.CasinoColors;

public class Peg {

    private int x;
    private int y;
    private int radius;

    public Peg(int x, int y, int radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    public void draw(Graphics g) {
        g.setColor(CasinoColors.GOLDEN_YELLOW);
        g.fillOval(x - radius, y - radius, radius * 2, radius * 2);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getRadius() {
        return radius;
    }
}