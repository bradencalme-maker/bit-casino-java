package games.plinko;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.util.ArrayList;
import javax.swing.JPanel;
import javax.swing.Timer;
import menu.CasinoColors;
import menu.CasinoFrame;
import menu.GameHeaderPanel;
import menu.GameNavigationPanel;
import player.CreditAndTokenManager;
import player.GameSession;
import player.Player;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import java.util.Iterator;

public class PlinkoPanel extends JPanel {
    private GameHeaderPanel header;
    private GameNavigationPanel navigation;

    private JPanel boardPanel;
    private JPanel controlPanel;

    private JButton buyBallsButton;
    private JButton dropButton;
    private JTextField betField;
    private JLabel ballsLabel;

    private JLabel messageLabel;

    private final ArrayList<Ball> balls = new ArrayList<>();
    private final ArrayList<Peg> pegs = new ArrayList<>();

    private CasinoFrame frame;
    private GameSession gameSession;

    private int ballsRemaining = 0;
    private final int BALLS_PER_TOKEN = 5;
    private CreditAndTokenManager manager = new CreditAndTokenManager();

    private boolean ballInPlay = false;

    private final String[] multipliers = {
        "5x", "2x", "1x", "0.5x", "1x", "2x", "5x"
    };

    private final double[] slotMultipliers = {
        5.0, 2.0, 1.0, 0.5, 1.0, 2.0, 5.0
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

    private boolean checkCollisions(Ball ball) {
        for (Peg peg : pegs) {

            double dx = ball.getX() - peg.getX();
            double dy = ball.getY() - peg.getY();

            double distance = Math.sqrt(dx * dx + dy * dy);

            double minDistance = ball.getRadius() + peg.getRadius() + 2;

            if (distance < minDistance && distance > 0) {

                double nx = dx / distance;
                double ny = dy / distance;

                double overlap = minDistance - distance;

                ball.setXY(
                    ball.getX() + nx * (overlap + 1),
                    ball.getY() + ny * (overlap + 1)
                );

                double sideways = (Math.random() - 0.5) * 3.5;

                ball.setVx(ball.getVx() * 0.15 + sideways);
                ball.setVy(Math.max(2.0, ball.getVy() * 0.5));

                if (ball.getVx() > 2.5) {
                    ball.setVx(2.5);
                }

                if (ball.getVx() < -2.5) {
                    ball.setVx(-2.5);
                }
            }
        }

        // Return true when the ball reaches the bottom
        return ball.getY() > boardPanel.getHeight() - ball.getRadius();
    }

    private boolean buyBalls(Player player) {
        if (manager.purchasePlinkoBalls(player)) {
            ballsRemaining += BALLS_PER_TOKEN;
            return true;
        }

        return false;
    }

    private void awardWinnings(Ball ball) {
        int startX = 100;
        int totalWidth = 500;

        int slotIndex = (int) ((ball.getX() - startX) / (totalWidth / 7.0));

        // Keep the index within the seven available slots
        slotIndex = Math.max(0, Math.min(6, slotIndex));

        double multiplier = slotMultipliers[slotIndex];

        int winnings = (int) Math.round(ball.getBetAmount() * multiplier);

        Player player = gameSession.getCurrentPlayer();
        player.setCredits(player.getCredits() + winnings);

        header.refresh();

        // messageLabel.setText(
        //     "Ball landed in " + slotMultipliers[slotIndex]
        //     + "! Won " + winnings + " credits."
        // );

        ballsLabel.setText(
            "<html><div style='text-align: center; width: 145px;'>"
            + "Ball landed in " + multiplier
            + "<br>Won " + winnings + " credits!"
            + "</div></html>"
        );
    }

    public PlinkoPanel(CasinoFrame frame, GameSession gameSession) {
        this.frame = frame;
        this.gameSession = gameSession;

        setLayout(new BorderLayout());

        header = new GameHeaderPanel("PLINKO", gameSession);
        navigation = new GameNavigationPanel(frame, gameSession);

        add(header, BorderLayout.NORTH);
        add(navigation, BorderLayout.WEST);

        boardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.setColor(CasinoColors.DEEP_BURGUNDY);
                g.fillRect(0, 0, boardPanel.getWidth(), boardPanel.getHeight());

                for (Peg peg : pegs) {
                    peg.draw(g);
                }

                for (Ball ball : balls) {
                    ball.draw(g);
                }
                drawSlots(g);
            }
        };

        add(boardPanel, BorderLayout.CENTER);
        controlPanel = new JPanel();
        controlPanel.setPreferredSize(new Dimension(180, 600));
        controlPanel.setBackground(CasinoColors.DARK_PLUM);
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));

        controlPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 15, 20, 15)
        );

        // Buy balls button
        buyBallsButton = new JButton("Buy 5 Balls");
        buyBallsButton.setAlignmentX(CENTER_ALIGNMENT);
        buyBallsButton.setMaximumSize(new Dimension(150, 35));

        // Bet label
        JLabel betLabel = new JLabel("Bet per ball:");
        betLabel.setForeground(CasinoColors.PALE_CREAM);
        betLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Bet input
        betField = new JTextField("10");
        betField.setMaximumSize(new Dimension(150, 35));
        betField.setHorizontalAlignment(JTextField.CENTER);
        betField.setFont(new Font("Arial", Font.BOLD, 16));

        // Drop button
        dropButton = new JButton("DROP");
        dropButton.setAlignmentX(CENTER_ALIGNMENT);
        dropButton.setMaximumSize(new Dimension(150, 40));

        // Balls remaining label
        ballsLabel = new JLabel("Balls Remaining: 0");
        ballsLabel.setForeground(CasinoColors.PALE_CREAM);
        ballsLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Message label
        messageLabel = new JLabel("");
        messageLabel.setForeground(CasinoColors.PALE_CREAM);
        messageLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Add components
        controlPanel.add(buyBallsButton);
        controlPanel.add(Box.createVerticalStrut(35));

        controlPanel.add(betLabel);
        controlPanel.add(Box.createVerticalStrut(8));
        controlPanel.add(betField);

        controlPanel.add(Box.createVerticalStrut(35));
        controlPanel.add(dropButton);

        controlPanel.add(Box.createVerticalStrut(25));
        controlPanel.add(ballsLabel);

        controlPanel.add(Box.createVerticalStrut(15));
        controlPanel.add(messageLabel);

        add(controlPanel, BorderLayout.EAST);

        buyBallsButton.addActionListener(e -> {
            Player player = gameSession.getCurrentPlayer();

            if (buyBalls(player)) {
                ballsLabel.setText("Balls Remaining: " + ballsRemaining);
                header.refresh();
            } else {
                ballsLabel.setText("Not enough tokens!");
            }
        });

        dropButton.addActionListener(e -> {
            Player player = gameSession.getCurrentPlayer();

            if (ballsRemaining <= 0) {
                ballsLabel.setText("Buy balls first!");
                return;
            }

            int betAmount;

            try {
                betAmount = Integer.parseInt(betField.getText());
            } catch (NumberFormatException ex) {
                ballsLabel.setText("Invalid bet!");
                return;
            }

            if (betAmount <= 0 || betAmount > player.getCredits()) {
                ballsLabel.setText("Invalid bet amount!");
                return;
            }

            // Deduct credits and one purchased ball
            player.setCredits(player.getCredits() - betAmount);
            ballsRemaining--;

            // Create a new independent ball
            Ball newBall = new Ball(350, 75, 10, betAmount);

            newBall.setVx((Math.random() - 0.5) * 1.5);
            newBall.setVy(0);

            balls.add(newBall);

            ballsLabel.setText("Balls Remaining: " + ballsRemaining);
            header.refresh();
        });

        controlPanel = new JPanel();
        controlPanel.setPreferredSize(new Dimension(180, 600));

        int rows = 10;
        int spacingX = 50;
        int spacingY = 40;

        for (int row = 0; row < rows; row++) {

            int pegsInRow = 9;

            for (int col = 0; col < pegsInRow; col++) {

                int x = 150 + col * spacingX;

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

            Iterator<Ball> iterator = balls.iterator();

            while (iterator.hasNext()) {

                Ball ball = iterator.next();

                for (int i = 0; i < 4; i++) {
                    ball.update(0.25);

                    //
                    if (checkCollisions(ball)) {
                        awardWinnings(ball);
                        iterator.remove();

                        Player player = gameSession.getCurrentPlayer();

                        if (balls.isEmpty() && player.getPlayTokens() <= 0) {
                            ballsRemaining = 0;

                            gameSession.quitCurrentPlayer();
                            gameSession.switchCurrentPlayer();

                            frame.showScreen("LOBBY");
                        }

                        break;
                    }
                }
            }

            boardPanel.repaint();
        });

        timer.start();
    }
    
    private void drawSlots(Graphics g) {
        int startX = 100;
        int slotY = boardPanel.getHeight() - 55;
        int totalWidth = 500;
        int slotHeight = 45;

        g.setFont(new Font("Arial", Font.BOLD, 14));

        for (int i = 0; i < multipliers.length; i++) {

            int x = startX + i * totalWidth / 7;
            int slotWidth = (i + 1) * totalWidth / 7 - i * totalWidth / 7;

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