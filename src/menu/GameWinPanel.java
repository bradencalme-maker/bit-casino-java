
package menu;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Comparator;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import player.GameSession;
import player.Player;

public class GameWinPanel extends JPanel {

    private CasinoFrame frame;
    private GameSession gameSession;
    private JPanel leaderboard;

    public GameWinPanel(CasinoFrame frame, GameSession gameSession) {
        this.frame = frame;
        this.gameSession = gameSession;

        setLayout(new BorderLayout(20, 20));
        setBackground(CasinoColors.DEEP_BURGUNDY);
        setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));

        JLabel title = new JLabel("THE GAME IS OVER!", JLabel.CENTER);
        title.setForeground(CasinoColors.GOLDEN_YELLOW);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        add(title, BorderLayout.NORTH);

        leaderboard = new JPanel(new GridLayout(0, 1, 0, 15));
        leaderboard.setOpaque(false);

        ArrayList<Player> players = new ArrayList<>(gameSession.getPlayers());
        players.sort(Comparator.comparingInt(Player::getCredits).reversed());

        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);

            String place = (i + 1) + getOrdinalSuffix(i + 1);
            JLabel score = new JLabel(place + "     " + player.getName() + "     " + player.getCredits() + " credits");

            score.setFont(new Font("Arial", Font.BOLD, 22));
            score.setForeground(i == 0
                ? CasinoColors.GOLDEN_YELLOW
                : CasinoColors.PALE_CREAM);

            score.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(CasinoColors.HOT_MAGENTA, 2),
                BorderFactory.createEmptyBorder(12, 20, 12, 20)
            ));

            leaderboard.add(score);
        }

        add(leaderboard, BorderLayout.CENTER);

        JButton lobbyButton = new JButton("NEW GAME");
        lobbyButton.setFont(new Font("Arial", Font.BOLD, 18));
        lobbyButton.setBackground(CasinoColors.GOLDEN_YELLOW);
        lobbyButton.setForeground(CasinoColors.DEEP_BURGUNDY);
        lobbyButton.setFocusPainted(false);

        lobbyButton.addActionListener(e -> frame.showScreen("PLAYER_SELECT"));

        add(lobbyButton, BorderLayout.SOUTH);
    }

    private String getOrdinalSuffix(int number) {
        if (number % 100 >= 11 && number % 100 <= 13) {
            return "th";
        }

        switch (number % 10) {
            case 1: return "st";
            case 2: return "nd";
            case 3: return "rd";
            default: return "th";
        }
    }

    public void refreshLeaderboard() {

            leaderboard.removeAll();

            ArrayList<Player> players =
                new ArrayList<>(gameSession.getPlayers());

            players.sort(
                Comparator.comparingInt(Player::getCredits).reversed()
            );

            for (int i = 0; i < players.size(); i++) {

                Player player = players.get(i);

                String place = (i + 1) + getOrdinalSuffix(i + 1);

                JLabel score = new JLabel(place + "     " + player.getName() + "     " + player.getCredits() + " credits");

                score.setFont(new Font("Arial", Font.BOLD, 22));

                score.setForeground(i == 0
                    ? CasinoColors.GOLDEN_YELLOW
                    : CasinoColors.PALE_CREAM);

                score.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(CasinoColors.HOT_MAGENTA, 2),
                    BorderFactory.createEmptyBorder(12, 20, 12, 20)
                ));

                leaderboard.add(score);
            }

            leaderboard.revalidate();
            leaderboard.repaint();
        }
}
