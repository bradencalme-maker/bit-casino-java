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

public class SlotsPanel extends JPanel {

    private GameSession gameSession;
    private GameHeaderPanel header;
    private GameNavigationPanel navigation;
    private JPanel gameContent;
    private SlotsWinPanel winPanel;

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
    }
}
