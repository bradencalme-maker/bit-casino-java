package games.plinko;
import java.awt.Color;
import java.awt.Graphics;
import menu.CasinoColors;

public class Ball {
    private double x, y;
    private double vx = 0, vy = 0;
    private final int radius;
    private final double gravity = 0.4;
    private final int betAmount;

    public Ball(double x, double y, int radius, int betAmount) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.betAmount = betAmount;
    }
    
    public void update(double multiplier) {
        // Apply gravity
        vy += gravity * multiplier;

        // Limit falling speed
        if (vy > 7) {
            vy = 7;
        }

        if (vx > 3) {
            vx = 3;
        }

        if (vx < -3) {
            vx = -3;
        }

        // Apply slight air resistance
        vx *= Math.pow(0.995, multiplier);

        // Update position
        x += vx * multiplier;
        y += vy * multiplier;
    }


    public void draw(Graphics g) {
        g.setColor(CasinoColors.HOT_MAGENTA);
        g.fillOval((int)(x - radius), (int)(y - radius), radius * 2, radius * 2);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getVx() {
        return vx;
    }

    public double getVy() {
        return vy;
    }

    public void setVx(double vx) {
        this.vx = vx;
    }

    public void setVy(double vy) {
        this.vy = vy;
    }

    public int getRadius() {
        return radius;
    }

    public void setXY(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public int getBetAmount() {
        return betAmount;
    }
}