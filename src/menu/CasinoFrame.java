package menu;

import games.roulette.RoulettePanel;
import games.slots.SlotsPanel;
import games.plinko.PlinkoPanel;
import games.blackjack.BJPanel;  
import java.awt.CardLayout;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JPanel;
import player.GameSession;


public class CasinoFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JPanel splashPanel;
    private JPanel playerSelectPanel;
    private JPanel lobbyPanel;
    private JPanel roulettePanel;
    private GameSession gameSession;
    private JPanel plinkoPanel;
    private GameWinPanel gameWinPanel;

    public CasinoFrame() {
        this.setTitle("Bit Casino");
        this.setSize(1000, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLocationRelativeTo(null);


        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setPreferredSize(new Dimension(1000, 700));

        splashPanel = new SplashPanel(this);

        this.add(mainPanel);
        playerSelectPanel = new PlayerSelectPanel(this);

        mainPanel.add(splashPanel, "SPLASH");
        mainPanel.add(playerSelectPanel, "PLAYER_SELECT");



        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    // Handles the mainPanel needing to switch between all other panels (cards)
    // Each panel needs to be refered to using screenName passed in during 
    // mainPanel.add(panelVar, screenName)
    public void showScreen(String screenName) {
        if (screenName.equals("LOBBY") && gameSession != null) {
            if (gameSession.isPlayerFinished()) {
                gameSession.switchCurrentPlayer();
            }

            if (gameSession.checkIfGameFinished()) {
                screenName = "GAME_WIN";
            }
        }

        if (screenName.equals("GAME_WIN")) {
            gameWinPanel.refreshLeaderboard();
        }

        cardLayout.show(mainPanel, screenName);
    }

    public void initializeGames(GameSession gameSession){
        this.gameSession = gameSession;
        mainPanel.add(new LobbyPanel(this, gameSession), "LOBBY");
        mainPanel.add(new RoulettePanel(this, gameSession), "ROULETTE");
        mainPanel.add(new SlotsPanel(this, gameSession), "SLOTS");
        mainPanel.add(new PlinkoPanel(this, gameSession), "PLINKO");
        mainPanel.add(new BJPanel(this, gameSession), "BLACKJACK"); 
        gameWinPanel = new GameWinPanel(this, gameSession);
        mainPanel.add(gameWinPanel, "GAME_WIN");
    }
    public static void main(String[] args) {
        CasinoFrame casino = new CasinoFrame();
    }
}
