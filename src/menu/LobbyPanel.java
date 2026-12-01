package menu;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;


public class LobbyPanel extends JPanel {
    public LobbyPanel(CasinoFrame frame) {
        setLayout(new BorderLayout());
        JPanel lobby = new JPanel(new GridLayout(2, 2, 0, 12));
        JButton slots = new JButton("slots");
        JButton BJ = new JButton("black jack");
        JButton plinko = new JButton("plinko");
        JButton roulette = new JButton("roulette");
        lobby.add(slots);
        lobby.add(BJ);
        lobby.add(plinko);
        lobby.add(roulette);
        add(lobby, BorderLayout.CENTER);
    }
}