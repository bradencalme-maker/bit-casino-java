package menu;
import player.GameSession;
import player.Player;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.JPanel;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import java.awt.event.HierarchyEvent;

/** Displays the game name and current player information. */
public class GameHeaderPanel extends JPanel {

    private GameSession gameSession;
    private JLabel gameName;
    private JLabel playerName;
    private JLabel credits;
    private JLabel tokens;

    /** Creates the header panel for the specified game and game session. */
    public GameHeaderPanel(String title, GameSession gameSession) {
        this.gameSession = gameSession;

        setPreferredSize(new Dimension(1000, 100));
        setLayout(new GridLayout(1, 4));
        setBackground(CasinoColors.DEEP_BURGUNDY);

        gameName = new JLabel(title, JLabel.CENTER);
        playerName = new JLabel("", JLabel.CENTER);
        credits = new JLabel("", JLabel.CENTER);
        tokens = new JLabel("", JLabel.CENTER);

        styleLabel(gameName);
        styleLabel(playerName);
        styleLabel(credits);
        styleLabel(tokens);

        gameName.setBorder(BorderFactory.createMatteBorder(
            0, 0, 0, 2, CasinoColors.GOLDEN_YELLOW));

        playerName.setBorder(BorderFactory.createMatteBorder(
            0, 0, 0, 2, CasinoColors.GOLDEN_YELLOW));

        credits.setBorder(BorderFactory.createMatteBorder(
            0, 0, 0, 2, CasinoColors.GOLDEN_YELLOW));

        this.setBorder(BorderFactory.createMatteBorder(
            0, 0, 3, 0, CasinoColors.GOLDEN_YELLOW));

        this.add(gameName);
        this.add(playerName);
        this.add(credits);
        this.add(tokens);

        refresh();

        // Refresh player information when the panel becomes visible
        // Triggered by switching panels
        // Still need to manually refresh for singular panel changes
        this.addHierarchyListener(e -> {
            if ((e.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) != 0
                    && this.isShowing()) {
                refresh();
            }
        });
    }

    /** Applies the shared font and color to a label. */
    private void styleLabel(JLabel label) {
        label.setForeground(CasinoColors.GOLDEN_YELLOW);
        label.setFont(new Font("Monospaced", Font.BOLD, 24));
    }

    /** Updates the current player's name, credits, and tokens. */
    public void refresh() {
        Player player = gameSession.getCurrentPlayer();

        playerName.setText("Player: " + player.getName());
        credits.setText("Credits: " + player.getCredits());
        tokens.setText("Tokens: " + player.getPlayTokens());
    }
}
