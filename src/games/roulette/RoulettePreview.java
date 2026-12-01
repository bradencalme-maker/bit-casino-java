package games.roulette;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import player.GameSession;

public class RoulettePreview {
    private GameSession gameSession;
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Roulette Preview");

            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setContentPane(new RoulettePanel(null, gameSession));
            window.setSize(1000, 700);
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}