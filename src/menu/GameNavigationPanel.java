package menu;
import java.awt.Dimension;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.Box;
import javax.swing.JButton;
import java.awt.Component;
import java.awt.Font;
import player.GameSession;

/** Displays the shared quit and lobby navigation buttons. */
public class GameNavigationPanel extends JPanel {

    /** Creates and positions the navigation buttons. */
    public GameNavigationPanel(CasinoFrame frame, GameSession gameSession) {
        setPreferredSize(new Dimension(100, 600));
        setBackground(CasinoColors.DEEP_BURGUNDY);

        setBorder(BorderFactory.createMatteBorder(
                0, 0, 0, 3, CasinoColors.GOLDEN_YELLOW));

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JButton quitButton = new JButton("QUIT");
        JButton lobbyButton = new JButton("LOBBY");

        quitButton.addActionListener(e -> {
            frame.dispose();
        });

        lobbyButton.addActionListener(e -> {
            if (gameSession.checkIfGameFinished()) {
                frame.showScreen("GAME_WIN");
            } else {
                frame.showScreen("LOBBY");
            }
        });

        styleButton(quitButton);
        styleButton(lobbyButton);

        this.add(Box.createVerticalGlue());

        this.add(quitButton);

        this.add(Box.createVerticalGlue());
        this.add(Box.createVerticalGlue());

        this.add(lobbyButton);

        this.add(Box.createVerticalGlue());
    }

    /** Applies the shared colors, font, border, and size to a button. */
    private void styleButton(JButton button) {
        button.setBackground(CasinoColors.RASPBERRY);
        button.setForeground(CasinoColors.GOLDEN_YELLOW);
        button.setFont(new Font("Monospaced", Font.BOLD, 18));

        button.setBorder(BorderFactory.createLineBorder(
                CasinoColors.GOLDEN_YELLOW, 2));

        button.setMaximumSize(new Dimension(80, 60));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.setFocusPainted(false);

        button.setPreferredSize(new Dimension(80, 45));
        button.setMaximumSize(new Dimension(80, 45));

    }
}
