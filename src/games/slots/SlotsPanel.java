package games.slots;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.HierarchyEvent;
import java.util.HashMap;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import menu.CasinoColors;
import menu.CasinoFrame;
import menu.GameHeaderPanel;
import menu.GameNavigationPanel;
import player.CreditAndTokenManager;
import player.GameSession;
import player.Player;

public class SlotsPanel extends JPanel {

    private GameSession gameSession;
    private GameHeaderPanel header;
    private GameNavigationPanel navigation;
    private JPanel gameContent;
    private SlotsWinPanel winPanel;
    private JTextField betField;
    private JButton spinButton;
    private CasinoFrame frame;
    private JLabel[] reelLabels = new JLabel[3];
    private HashMap<String, ImageIcon> reelImages = new HashMap<>();
    private Random random = new Random();
    private boolean spinning = false;
    private CreditAndTokenManager manager = new CreditAndTokenManager();
    private SlotsGame slotsGame;
    private Image backgroundImage = new ImageIcon(
    "src/games/slots/slots_assets/slot_machine.png"
    ).getImage();

    public SlotsPanel(CasinoFrame frame, GameSession gameSession) {
        this.frame = frame;
        this.gameSession = gameSession;

        setLayout(new BorderLayout());

        slotsGame = new SlotsGame(gameSession);

        header = new GameHeaderPanel("BIT-SLOTS", gameSession);
        navigation = new GameNavigationPanel(frame, gameSession);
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
        loadReelImages();
        setupReels();
        updateReels();

        this.addHierarchyListener(e -> {
            if ((e.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) != 0
                    && this.isShowing()) {
                updateSpinButton();
            }
        });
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

        spinButton.addActionListener(e -> handleSpin());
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
        spinButton.setEnabled(!spinning && isValidBet());
    }

    /** Places the bet and spins the slot machine. */
    private void handleSpin() {
        if (spinning || !isValidBet()) {
            return;
        }

        int betAmount = Integer.parseInt(betField.getText().trim());
        Player player = gameSession.getCurrentPlayer();

        if (manager.placeBet(player, betAmount)) {
            spinning = true;

            spinButton.setEnabled(false);
            betField.setEnabled(false);
            setNavigationEnabled(false);

            slotsGame.spin(betAmount);

            animateReels();
        }
    }

    /** Updates the interface after the spin animation finishes. */
    private void finishSpin() {
        updateReels();

        header.refresh();

        winPanel.updateWin(
            slotsGame.getLastWinType().replace("_", " ")
        );

        betField.setText("0");

        spinning = false;

        betField.setEnabled(true);
        setNavigationEnabled(true);
        updateSpinButton();

        System.out.println("Player: " + gameSession.getCurrentPlayer().getName());
        System.out.println("Credits: " + gameSession.getCurrentPlayer().getCredits());
        System.out.println("Tokens: " + gameSession.getCurrentPlayer().getPlayTokens());

        checkPlayerFinished();
    }

    /** Enables or disables the navigation buttons. */
    private void setNavigationEnabled(boolean enabled) {
        for (java.awt.Component component : navigation.getComponents()) {
            if (component instanceof JButton) {
                component.setEnabled(enabled);
            }
        }
    }

    /** Checks if the current player or game has finished. */
    private void checkPlayerFinished() {
        if (gameSession.isPlayerFinished()) {
            gameSession.switchCurrentPlayer();

            if (gameSession.checkIfGameFinished()) {
                frame.showScreen("RESULTS");
            } else {
                frame.showScreen("GAME_WIN");
            }
        }
    }

    /** Loads and scales an individual reel image. */
    private ImageIcon loadReelImage(String path) {
        Image image = new ImageIcon(path).getImage();

        Image scaledImage = image.getScaledInstance(
            110, 110, Image.SCALE_FAST);

        return new ImageIcon(scaledImage);
    }

    /** Loads the five slot machine symbol images. */
    private void loadReelImages() {
        String path = "src/games/slots/slots_assets/";

        reelImages.put("CHERRY",
            loadReelImage(path + "bit_style_cherry.png"));

        reelImages.put("BELL",
            loadReelImage(path + "bit_style_bell.png"));

        reelImages.put("LEMON",
            loadReelImage(path + "bit_style_lemon.png"));

        reelImages.put("SEVEN",
            loadReelImage(path + "bit_style_seven.png"));

        reelImages.put("SPIKE",
            loadReelImage(path + "bit_style_spike.png"));
    }

    /** Creates and positions the three slot machine reels. */
    private void setupReels() {
        for (int i = 0; i < reelLabels.length; i++) {
            reelLabels[i] = new JLabel();

            reelLabels[i].setBounds(
                188 + (i * 156), 180, 110, 110);

            reelLabels[i].setHorizontalAlignment(JLabel.CENTER);
            reelLabels[i].setVerticalAlignment(JLabel.CENTER);

            gameContent.add(reelLabels[i]);
        }
    }

    /** Updates the displayed reel images. */
    private void updateReels() {
        String[] results = slotsGame.getReels();

        for (int i = 0; i < reelLabels.length; i++) {
            reelLabels[i].setIcon(reelImages.get(results[i]));
        }
    }

    /** Animates the reels before displaying their final results. */
    private void animateReels() {
        String[] results = slotsGame.getReels();

        String[] symbols = {
            "CHERRY", "BELL", "LEMON", "SEVEN", "SPIKE"
        };

        int[] stopTimes = {1000, 1500, 2000};

        long startTime = System.currentTimeMillis();

        Timer timer = new Timer(80, e -> {
            long elapsed = System.currentTimeMillis() - startTime;

            for (int i = 0; i < reelLabels.length; i++) {
                if (elapsed < stopTimes[i]) {
                    String symbol = symbols[random.nextInt(symbols.length)];

                    reelLabels[i].setIcon(reelImages.get(symbol));
                } else {
                    reelLabels[i].setIcon(reelImages.get(results[i]));
                }
            }

            if (elapsed >= stopTimes[2]) {
                ((Timer) e.getSource()).stop();
                finishSpin();
            }
        });

        timer.start();
    }
}
