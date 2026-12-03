package games.slots;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import menu.CasinoFrame;
import menu.GameHeaderPanel;
import menu.GameNavigationPanel;
import player.GameSession;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;
import java.awt.Font;
import menu.CasinoColors;
import player.Player;
import player.CreditAndTokenManager;
import java.awt.event.HierarchyEvent;

public class SlotsPanel extends JPanel {

    private GameSession gameSession;
    private GameHeaderPanel header;
    private GameNavigationPanel navigation;
    private JPanel gameContent;
    private SlotsWinPanel winPanel;
    private JTextField betField;
    private JButton spinButton;

    private CreditAndTokenManager manager = new CreditAndTokenManager();

    private SlotsGame slotsGame;
    private Image backgroundImage = new ImageIcon(
    "src/games/slots/slots_assets/slot_machine.png"
    ).getImage();

    public SlotsPanel(CasinoFrame frame, GameSession gameSession) {
        this.gameSession = gameSession;

        setLayout(new BorderLayout());

        slotsGame = new SlotsGame(gameSession);

        header = new GameHeaderPanel("BIT-SLOTS", gameSession);
        navigation = new GameNavigationPanel(frame);
        gameContent = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.drawImage(backgroundImage, 0, 0,
                    getWidth(), getHeight(), this);
            }
        };
        gameContent.setLayout(null);
        winPanel = new SlotsWinPanel();

        this.add(header, BorderLayout.NORTH);
        this.add(winPanel, BorderLayout.EAST);
        this.add(navigation, BorderLayout.WEST);
        this.add(gameContent, BorderLayout.CENTER);

        setupBetControls();
    }

    /** Creates the betting controls and spin button. */
    private void setupBetControls() {
        JLabel betLabel = new JLabel("BET:");
        betLabel.setForeground(CasinoColors.GOLDEN_YELLOW);
        betLabel.setFont(new Font("Monospaced", Font.BOLD, 24));
        betLabel.setBounds(150, 460, 80, 50);

        betField = new JTextField("0");
        betField.setFont(new Font("Monospaced", Font.BOLD, 24));
        betField.setHorizontalAlignment(JTextField.CENTER);
        betField.setBackground(CasinoColors.DARK_PLUM);
        betField.setForeground(CasinoColors.GOLDEN_YELLOW);
        betField.setCaretColor(CasinoColors.GOLDEN_YELLOW);

        betField.setBorder(BorderFactory.createLineBorder(
            CasinoColors.GOLDEN_YELLOW, 2));

        betField.setBounds(230, 460, 180, 50);

        spinButton = new JButton("SPIN");
        spinButton.setBackground(CasinoColors.RASPBERRY);
        spinButton.setForeground(CasinoColors.GOLDEN_YELLOW);
        spinButton.setFont(new Font("Monospaced", Font.BOLD, 24));

        spinButton.setBorder(BorderFactory.createLineBorder(
            CasinoColors.GOLDEN_YELLOW, 2));

        spinButton.setFocusPainted(false);
        spinButton.setBounds(460, 460, 180, 50);
        spinButton.setEnabled(false);

        gameContent.add(betLabel);
        gameContent.add(betField);
        gameContent.add(spinButton);

        betField.getDocument().addDocumentListener(new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                updateSpinButton();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateSpinButton();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateSpinButton();
            }
        });
    }

    /** Checks whether the entered bet is valid. */
    private boolean isValidBet() {
        try {
            int betAmount = Integer.parseInt(betField.getText().trim());

            Player player = gameSession.getCurrentPlayer();

            return manager.validateBet(
                player.getCredits(),
                player.getPlayTokens(),
                betAmount
            );

        } catch (NumberFormatException e) {
            return false;
        }
    }

    /** Enables the spin button only when the bet is valid. */
    private void updateSpinButton() {
        spinButton.setEnabled(isValidBet());
    }
}
