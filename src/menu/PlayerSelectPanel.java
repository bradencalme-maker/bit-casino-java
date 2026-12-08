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
import java.util.ArrayList;
import player.GameSession;
import player.Player;
import java.awt.Font;

public class PlayerSelectPanel extends JPanel {
    private ArrayList<String> playersName = new ArrayList<>();

    public PlayerSelectPanel(CasinoFrame frame) {
        super(new GridLayout(6, 1, 0, 12));
        setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));
        setBackground(CasinoColors.DEEP_BURGUNDY);

        JLabel gameMessage = new JLabel("Enter Player Names!", JLabel.CENTER);
        JButton startGame = new JButton("Confirm Players");

        startGame.setBackground(CasinoColors.GOLDEN_YELLOW);
        startGame.setForeground(CasinoColors.DEEP_BURGUNDY);
        startGame.setFont(new Font("Arial", Font.BOLD, 18));
        startGame.setFocusPainted(false);
        startGame.setBorder(BorderFactory.createLineBorder(CasinoColors.HOT_MAGENTA, 2));
        startGame.setOpaque(true);
        startGame.setContentAreaFilled(true);

        gameMessage.setForeground(CasinoColors.GOLDEN_YELLOW);
        gameMessage.setFont(new Font("Arial", Font.BOLD, 24));
        startGame.setVisible(false);
        JTextField playerOne = new JTextField(){
            @Override
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                if (getText().isEmpty()){
                    g.setColor(Color.gray);
                    g.setFont(getFont());

                    FontMetrics font = g.getFontMetrics();
                    int x = getInsets().left;
                    int y = (getHeight() - font.getHeight()) / 2 + font.getAscent();

                    g.drawString("Enter Player One Name:", x, y);
                }
            }
        };
        JTextField playerTwo = new JTextField(){
            @Override
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                if (getText().isEmpty()){
                    g.setColor(Color.gray);
                    g.setFont(getFont());

                    FontMetrics font = g.getFontMetrics();
                    int x = getInsets().left;
                    int y = (getHeight() - font.getHeight()) / 2 + font.getAscent();

                    g.drawString("Enter Player Two Name:", x, y);
                }
            }
        };
        playerTwo.setVisible(false);
        JTextField playerThree = new JTextField(){
            @Override
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                if (getText().isEmpty()){
                    g.setColor(Color.gray);
                    g.setFont(getFont());

                    FontMetrics font = g.getFontMetrics();
                    int x = getInsets().left;
                    int y = (getHeight() - font.getHeight()) / 2 + font.getAscent();

                    g.drawString("Enter Player Three Name:", x, y);
                }
            }
        };
        playerThree.setVisible(false);
        JTextField playerFour = new JTextField(){
            @Override
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                if (getText().isEmpty()){
                    g.setColor(Color.gray);
                    g.setFont(getFont());

                    FontMetrics font = g.getFontMetrics();
                    int x = getInsets().left;
                    int y = (getHeight() - font.getHeight()) / 2 + font.getAscent();

                    g.drawString("Enter Player Four Name:", x, y);
                }
            }
        };
        playerFour.setVisible(false);


        playerOne.addActionListener(event -> {
            if (playerOne.getText().isEmpty()){
                playerTwo.setText("");
                playerTwo.setVisible(false);
                playerThree.setText("");
                playerThree.setVisible(false);
                playerFour.setText("");
                playerFour.setVisible(false);
                startGame.setVisible(false);
                playersName.clear();
            }else{
                String playerOneName = playerOne.getText().trim();
                playerTwo.setVisible(true);
                startGame.setVisible(true);
                playersName.add(playerOneName);
            }
        });

        playerTwo.addActionListener(event -> {
            if (playerTwo.getText().isEmpty()){
                playerThree.setText("");
                playerThree.setVisible(false);
                playerFour.setText("");
                playerFour.setVisible(false);
                playersName.clear();
                int size = playersName.size();
                while(playersName.size() > 1){
                    playersName.remove(size);
                    size--;
                }
            }else{
                playerThree.setVisible(true);
                String playerTwoName = playerTwo.getText().trim();
                playersName.add(playerTwoName);
            }
        });

        playerThree.addActionListener(event -> {
            if (playerThree.getText().isEmpty()){
                playerFour.setText("");
                playerFour.setVisible(false);
                int size = playersName.size();
                while(playersName.size() > 2){
                    playersName.remove(size);
                    size--;
                }
            }else{
                playerFour.setVisible(true);
                String playerThreeName = playerThree.getText().trim();
                playersName.add(playerThreeName);
            }
        });

        playerFour.addActionListener(event -> {
            if (playerFour.getText().isEmpty()){
                int size = playersName.size();
                while(playersName.size() > 3){
                    playersName.remove(size);
                    size--;
                }
            }else{
                String playerFourName = playerFour.getText().trim();
                playersName.add(playerFourName);
            }
        });

        JTextField[] playerFields = {
            playerOne, playerTwo, playerThree, playerFour
        };

        for (JTextField field : playerFields) {
            field.setBackground(CasinoColors.DARK_PLUM);
            field.setForeground(CasinoColors.PALE_CREAM);
            field.setCaretColor(CasinoColors.GOLDEN_YELLOW);
            field.setFont(new Font("Arial", Font.BOLD, 18));
            field.setBorder(BorderFactory.createLineBorder(
                CasinoColors.HOT_MAGENTA, 2
            ));
        }

        startGame.addActionListener(event -> {
            ArrayList<Player> players = new ArrayList<>();
            for (int i = 0; i < playersName.size();i++){
                players.add(new Player(playersName.get(i)));
            }
            GameSession gameSession = new GameSession(players);
            frame.initializeGames(gameSession);
            frame.showScreen("LOBBY");
        });

        add(gameMessage);
        add(playerOne);
        add(playerTwo); 
        add(playerThree);
        add(playerFour);
        add(startGame);
    }
}