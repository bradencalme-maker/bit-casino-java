package menu;
import games.roulette.RoulettePanel;
import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import player.GameSession;



public class LobbyPanel extends JPanel {
    private GameHeaderPanel header;

    private final Image background = new ImageIcon(
        RoulettePanel.class.getResource("/menu/assets/lobby.png")
    ).getImage();

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }

    public LobbyPanel(CasinoFrame frame, GameSession gameSession) {
        setLayout(new BorderLayout());
        JPanel lobby = new JPanel(new GridLayout(2, 2, 0, 12));
        JButton slots = new JButton();
        slots.setBorderPainted(false);
        slots.setContentAreaFilled(false);   
        JButton BJ = new JButton();
        BJ.setBorderPainted(false);
        BJ.setContentAreaFilled(false);  
        JButton plinko = new JButton();
        plinko.setBorderPainted(false);
        plinko.setContentAreaFilled(false);  
        JButton roulette = new JButton();
        roulette.setBorderPainted(false);
        roulette.setContentAreaFilled(false);  
        lobby.add(slots);
        lobby.add(BJ);
        lobby.add(plinko);
        lobby.add(roulette);
        
        roulette.addActionListener(e -> {
            frame.showScreen("ROULETTE");
        });

        slots.addActionListener(e -> {
            frame.showScreen("SLOTS");
        });

        plinko.addActionListener(e -> {
            frame.showScreen("PLINKO");
        });
        BJ.addActionListener(e -> {              
            frame.showScreen("BLACKJACK");       
        });       

        header = new GameHeaderPanel("LOBBY", gameSession);

        lobby.setOpaque(false);
        slots.setOpaque(false);
        BJ.setOpaque(false);
        plinko.setOpaque(false);
        roulette.setOpaque(false);
        add(header, BorderLayout.NORTH);
        add(lobby, BorderLayout.CENTER);
    }
}