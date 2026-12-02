package games.plinko;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;
import java.util.ArrayList;
import javax.swing.JPanel;
import javax.swing.Timer;
import menu.CasinoColors;
import java.awt.Font;
import java.awt.FontMetrics;

public class PlinkoPanel extends JPanel {
    
    Ball ball = new Ball(450, 75, 10);
    private final ArrayList<Peg> pegs = new ArrayList<>();
   
    private final String[] multipliers = {
        "5x", "2x", "1x", "0.5x", "1x", "2x", "5x"
    };

    private final Color[] slotColors = {
        CasinoColors.HOT_MAGENTA,
        CasinoColors.AMBER_ORANGE,
        CasinoColors.RASPBERRY,
        CasinoColors.TEAL,
        CasinoColors.RASPBERRY,
        CasinoColors.AMBER_ORANGE,
        CasinoColors.HOT_MAGENTA
    };

    private void checkCollisions() {

        for (Peg peg : pegs) {

            double dx = ball.getX() - peg.getX();
            double dy = ball.getY() - peg.getY();

            double distance = Math.sqrt(dx * dx + dy * dy);

            double minDistance = ball.getRadius() + peg.getRadius() + 2;

            if (distance < minDistance && distance > 0) {

                double nx = dx / distance;
                double ny = dy / distance;

                // Push ball outside peg
                double overlap = minDistance - distance;

                ball.setXY(
                    ball.getX() + nx * (overlap + 1),
                    ball.getY() + ny * (overlap + 1)
                );

                // Deflect horizontally based on which side was hit
                double sideways = (Math.random() - 0.5) * 3.5;

                ball.setVx(ball.getVx() * 0.15 + sideways);

                // Maintain controlled downward movement
                ball.setVy(Math.max(2.0, ball.getVy() * 0.5));

                // Limit horizontal speed
                if (ball.getVx() > 2.5) {
                    ball.setVx(2.5);
                }

                if (ball.getVx() < -2.5) {
                    ball.setVx(-2.5);
                }
            }
        }

        if (ball.getY() > getHeight() - ball.getRadius()) {
            ball.setVx(0);
            ball.setVy(0);
            ball.setXY(450, 75);
        }
    }


    public PlinkoPanel() {

        setPreferredSize(new Dimension(900, 600));
        setBackground(Color.WHITE);

        int rows = 10;
        int spacingX = 50;
        int spacingY = 40;

        for (int row = 0; row < rows; row++) {

            int pegsInRow = 9;

            for (int col = 0; col < pegsInRow; col++) {

                int x = 250 + col * spacingX;

                // Offset every other row
                if (row % 2 == 1) {
                    x += spacingX / 2;
                }

                int y = 100 + row * spacingY;   

                pegs.add(new Peg(x, y, 5));
            }
        }


        // 16 ms ≈ 60 FPS
        Timer timer = new Timer(16, e -> {
            for (int i = 0; i < 4; i++) {
                ball.update(0.25);
                checkCollisions();
            }

            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Background
        g.setColor(CasinoColors.DEEP_BURGUNDY);
        g.fillRect(0, 0, getWidth(), getHeight());

        for (Peg peg : pegs) {
            peg.draw(g);
        }

        ball.draw(g);
        drawSlots(g);
    }
    
    private void drawSlots(Graphics g) {

        int startX = 200;
        int slotY = getHeight() - 55;
        int totalWidth = 500;
        int slotHeight = 45;

        g.setFont(new Font("Arial", Font.BOLD, 14));

        for (int i = 0; i < multipliers.length; i++) {

            int x = startX + i * totalWidth / 7;
            int slotWidth = (i + 1) * totalWidth / 7
                    - i * totalWidth / 7;

            g.setColor(slotColors[i]);
            g.fillRect(x, slotY, slotWidth, slotHeight);

            g.setColor(CasinoColors.DARK_PLUM);
            g.drawRect(x, slotY, slotWidth, slotHeight);

            g.setColor(CasinoColors.PALE_CREAM);

            FontMetrics fm = g.getFontMetrics();

            int textX = x + (slotWidth - fm.stringWidth(multipliers[i])) / 2;
            int textY = slotY + (slotHeight + fm.getAscent()) / 2 - 2;

            g.drawString(multipliers[i], textX, textY);
        }
    }
}