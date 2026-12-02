package menu;

import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import games.roulette.RoulettePanel;
import games.slots.SlotsPanel;


import player.GameSession;

import java.awt.Dimension;


public class CasinoFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JPanel splashPanel;
    private JPanel playerSelectPanel;
    private JPanel lobbyPanel;
    private JPanel roulettePanel;
    private GameSession gameSession;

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
        cardLayout.show(mainPanel, screenName);
    }

    public void intilaizeGames(GameSession gameSession){
        this.gameSession = gameSession;
        mainPanel.add(new LobbyPanel(this, gameSession), "LOBBY");
        mainPanel.add(new RoulettePanel(this, gameSession), "ROULETTE");
        mainPanel.add(new SlotsPanel(this, gameSession), "SLOTS");

    }
    public static void main(String[] args) {
        CasinoFrame casino = new CasinoFrame();

    }
}
