package games.plinko;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class PlinkoPreview {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Plinko");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1000, 700);
            frame.setLayout(new BorderLayout());

            // Navigation panel
            JPanel navigationPanel = new JPanel(new GridLayout(2, 1, 0, 0));
            navigationPanel.setPreferredSize(new Dimension(100, 600));

            JButton lobby = new JButton("LOBBY");
            lobby.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            navigationPanel.add(lobby);

            JButton quit = new JButton("QUIT");
            quit.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            navigationPanel.add(quit);

            // Player statistics header
            JPanel playerStat = new JPanel(new GridLayout(1, 4, 0, 0));

            JLabel gameName = new JLabel("Plinko", SwingConstants.CENTER);
            JLabel names = new JLabel("Name", SwingConstants.CENTER);
            JLabel credits = new JLabel("Credits", SwingConstants.CENTER);
            JLabel tokens = new JLabel("Tokens", SwingConstants.CENTER);

            gameName.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            names.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            credits.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            tokens.setBorder(BorderFactory.createLineBorder(Color.BLACK));

            playerStat.add(gameName);
            playerStat.add(names);
            playerStat.add(credits);
            playerStat.add(tokens);

            playerStat.setPreferredSize(new Dimension(1000, 100));

            // Add everything to the window
            frame.add(playerStat, BorderLayout.NORTH);
            frame.add(navigationPanel, BorderLayout.WEST);
            frame.add(new PlinkoPanel(), BorderLayout.CENTER);

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
