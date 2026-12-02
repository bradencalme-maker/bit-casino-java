package games.slots;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import menu.CasinoFrame;
import menu.GameHeaderPanel;
import menu.GameNavigationPanel;
import player.GameSession;

public class SlotsPanel extends JPanel {

    private GameSession gameSession;
    private GameHeaderPanel header;
    private GameNavigationPanel navigation;
    private JPanel gameContent;
    private SlotsWinPanel winPanel;

    private SlotsGame slotsGame;

    public SlotsPanel(CasinoFrame frame, GameSession gameSession) {
        this.gameSession = gameSession;

        setLayout(new BorderLayout());

        slotsGame = new SlotsGame(gameSession);

        header = new GameHeaderPanel("BIT-SLOTS", gameSession);
        navigation = new GameNavigationPanel(frame);
        gameContent = new JPanel();
        winPanel = new SlotsWinPanel();

        this.add(header, BorderLayout.NORTH);
        this.add(winPanel, BorderLayout.EAST)
        this.add(navigation, BorderLayout.WEST);
        this.add(gameContent, BorderLayout.CENTER);
    }
}
