package menu;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.JPanel;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.BorderFactory;

public class GameHeaderPanel extends JPanel {

    public GameHeaderPanel() {
        setPreferredSize(new Dimension(1000, 100));
        setLayout(new GridLayout(1, 4));
        setBackground(CasinoColors.DEEP_BURGUNDY);

        JLabel gameName = new JLabel("BIT-SLOTS", JLabel.CENTER);
        JLabel playerName = new JLabel("Player: 1", JLabel.CENTER);
        JLabel credits = new JLabel("Credits: 1000", JLabel.CENTER);
        JLabel tokens = new JLabel("Tokens: 10", JLabel.CENTER);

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
    }

    private void styleLabel(JLabel label) {
        label.setForeground(CasinoColors.GOLDEN_YELLOW);
        label.setFont(new Font("Monospaced", Font.BOLD, 24));
    }
}
