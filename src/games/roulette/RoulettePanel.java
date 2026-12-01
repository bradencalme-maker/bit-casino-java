package games.roulette;

import javax.swing.JPanel;

import menu.CasinoColors;
import menu.CasinoFrame;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.util.Arrays;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import java.awt.Dimension;
import javax.swing.JToggleButton;
import java.awt.Image;
import menu.GameHeaderPanel;
import menu.GameNavigationPanel;
import player.GameSession;
import java.awt.Font;
import javax.swing.Timer;
import javax.swing.JOptionPane;
import java.awt.Dialog;
import javax.swing.JDialog;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;


public class RoulettePanel extends JPanel{

    private GameHeaderPanel header;
    private GameNavigationPanel navigation;
    private RouletteGame rouletteGame = new RouletteGame();

    private final Image background = new ImageIcon(
        RoulettePanel.class.getResource("/games/roulette/images/rouletteback.png")
    ).getImage();

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }

    public RoulettePanel(CasinoFrame frame, GameSession gameSession){
        setLayout(new BorderLayout());

        header = new GameHeaderPanel("ROULETTE", gameSession);
        navigation = new GameNavigationPanel(frame);

        JPanel gamePanel = new JPanel(new GridLayout(1,2,10,0));
        JPanel spinnerPanel = new JPanel();
        ImageIcon spinnerOriginal = new ImageIcon(getClass().getResource("/games/roulette/images/spinner.png"));
        Image spinnerScaled = spinnerOriginal.getImage().getScaledInstance(400,400, Image.SCALE_REPLICATE);
        ImageIcon spinnerNew = new ImageIcon(spinnerScaled);
        JLabel spinner = new JLabel(spinnerNew);
        spinnerPanel.add(spinner);
        JPanel tablePanel = new JPanel(new GridBagLayout());

        tablePanel.setBorder(BorderFactory.createEmptyBorder(100, 0, 100, 50));
        gamePanel.add(spinnerPanel);
        gamePanel.add(tablePanel);

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.BOTH;
        constraints.weighty = 1.0;

        JPanel topOfTableLeft = new JPanel(new GridLayout(2,1,0,0));
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.weightx = 3;
        constraints.weighty = 1;
        tablePanel.add(topOfTableLeft, constraints);

        JPanel topOfTableRight = new JPanel(new GridLayout(3,13,0,0){
            @Override
            public void layoutContainer(java.awt.Container parent) {
                synchronized (parent.getTreeLock()) {
                    java.awt.Insets insets = parent.getInsets();

                    int width = parent.getWidth() - insets.left - insets.right;
                    int height = parent.getHeight() - insets.top - insets.bottom;

                    for (int i = 0; i < parent.getComponentCount(); i++) {
                        int column = i % 13;
                        int row = i / 13;

                        int left = column * width / 13;
                        int right = (column + 1) * width / 13;
                        int top = row * height / 3;
                        int bottom = (row + 1) * height / 3;

                        parent.getComponent(i).setBounds(
                            insets.left + left,
                            insets.top + top,
                            right - left,
                            bottom - top
                        );
                    }
                }
            }
        });

        constraints.gridx = 1;
        constraints.weightx = 7.5;
        tablePanel.add(topOfTableRight, constraints);



        JButton doubleZero = new JButton("00");
        doubleZero.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        doubleZero.setBorderPainted(false);
        doubleZero.setContentAreaFilled(false);
        doubleZero.setForeground(new Color(0,0,0,0));
        topOfTableLeft.add(doubleZero);

        JButton zero = new JButton("0");
        zero.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        zero.setBorderPainted(false);
        zero.setContentAreaFilled(false);
        zero.setForeground(new Color(0,0,0,0));
        topOfTableLeft.add(zero);


        constraints.weighty = 1;
        constraints.weightx = 1;
        constraints.gridy = 0;

        JButton[] squares = new JButton[39];
        int count = 0;
        String name = "";
        String ist[] = {"rd","nd","st"};
        for (int i = 0; i < 3; i++){
            for (int column =0; column <= 11; column++){
                name = String.valueOf((column+1)*3 - i);
                JButton label = new JButton(name);
                squares[count] = label;
                count++;
                label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                label.setBorderPainted(false);
                label.setContentAreaFilled(false);
                label.setForeground(new Color(0,0,0,0));
                topOfTableRight.add(label);
            }
            name = String.valueOf(3-i);
            JButton label = new JButton(name+ist[i]);
            label.setBorderPainted(false);
            label.setContentAreaFilled(false);
            label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            label.setForeground(new Color(0,0,0,0));
            topOfTableRight.add(label);
        }

        // int[] red = {1,3,5,7,9,12,14,16,18,19,21,23,25,27,30,32,34,36};
        // for(int i =0; i <39;i++){
        //     if(Arrays.asList(red).contains(i)){

        //     }
        // }
        
        JPanel bottomTopOfTable = new JPanel(new GridLayout(1,3,0,0));
        GridBagConstraints rangePosition = new GridBagConstraints();
        rangePosition.gridx = 1;
        rangePosition.gridy = 1;
        rangePosition.gridwidth = 1;
        rangePosition.weightx = 1;
        rangePosition.weighty = .15;
        rangePosition.fill = GridBagConstraints.BOTH;
        tablePanel.add(bottomTopOfTable, rangePosition);

        String[] bettingRanges = {"1-12","13-24","25-36"};
        for(int i = 0; i <3; i++){
            JButton label = new JButton(bettingRanges[i]);
            label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            label.setBorderPainted(false);
            label.setContentAreaFilled(false);
            label.setForeground(new Color(0,0,0,0));
            bottomTopOfTable.add(label);
        }
        

        JPanel bottomBottomOfTable = new JPanel(new GridLayout(1,6,0,0));
        GridBagConstraints outsidePosition = new GridBagConstraints();
        outsidePosition.gridx = 1;
        outsidePosition.gridy = 2;
        outsidePosition.gridwidth = 1;
        outsidePosition.weightx = 7.5;
        outsidePosition.weighty = .15;
        outsidePosition.fill = GridBagConstraints.BOTH;
        tablePanel.add(bottomBottomOfTable, outsidePosition);


        String[] outsideBets = {"1-18","EVEN","","","ODD","19-36"};

        for(int i=0; i <2;i++){
            JButton label = new JButton(outsideBets[i]);
            label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            label.setBorderPainted(false);
            label.setContentAreaFilled(false);
            label.setForeground(new Color(0,0,0,0));
            bottomBottomOfTable.add(label);
        }

        JButton red = new JButton("RED");
        red.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        red.setBorderPainted(false);
        red.setContentAreaFilled(false); 
        red.setForeground(new Color(0,0,0,0));
        bottomBottomOfTable.add(red);

        JButton black = new JButton("BLACK");
        black.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        black.setBorderPainted(false);
        black.setContentAreaFilled(false); 
        black.setForeground(new Color(0,0,0,0));
        bottomBottomOfTable.add(black);

        for(int i=4; i <6;i++){
            JButton label = new JButton(outsideBets[i]);
            label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            label.setBorderPainted(false);
            label.setContentAreaFilled(false); 
            label.setForeground(new Color(0,0,0,0));
            bottomBottomOfTable.add(label);
        }


        JPanel chipSelection = new JPanel(new GridLayout(1,7,0,0));
        chipSelection.setPreferredSize(new Dimension(100,150));
        JButton spin = new JButton("Spin");
        spin.setFont(new Font("Monospaced", Font.BOLD, 36));
        spin.setForeground(CasinoColors.GOLDEN_YELLOW);
        spin.setBackground(CasinoColors.RASPBERRY);
        spin.setBorder(BorderFactory.createLineBorder(CasinoColors.GOLDEN_YELLOW, 2));
        chipSelection.add(spin);
        JLabel betAmount = new JLabel("$____", JLabel.CENTER);
        betAmount.setFont(new Font("Monospaced", Font.BOLD, 18));
        betAmount.setForeground(CasinoColors.GOLDEN_YELLOW);
        chipSelection.add(betAmount);
        JToggleButton[] chips = new JToggleButton[5];
        String[] chipsValue = {"1","10","100","250","500"};
        String[] imageLocation = {"/games/roulette/images/chip1.png", "/games/roulette/images/chip10.png", "/games/roulette/images/chip100.png","/games/roulette/images/chip250.png","/games/roulette/images/chip500.png"};
        for(int i =0; i < chipsValue.length; i++){
            ImageIcon chipIconOriginal = new ImageIcon(getClass().getResource(imageLocation[i]));
            Image scaled = chipIconOriginal.getImage().getScaledInstance(150,150,Image.SCALE_REPLICATE);
            JToggleButton chip = new JToggleButton(new ImageIcon(scaled));
            chips[i] = chip;
            chip.setBackground(CasinoColors.DEEP_BURGUNDY);
            chip.setBorderPainted(false);
            chipSelection.add(chip);
        }


        add(gamePanel, BorderLayout.CENTER);
        add(chipSelection, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);
        add(navigation, BorderLayout.WEST);

        gamePanel.setOpaque(false);
        spinnerPanel.setOpaque(false);
        tablePanel.setOpaque(false);
        topOfTableLeft.setOpaque(false);
        topOfTableRight.setOpaque(false);
        bottomTopOfTable.setOpaque(false);
        bottomBottomOfTable.setOpaque(false);
        chipSelection.setOpaque(false);

        spin.addActionListener(e->{
            ImageIcon spinIconOriginal = new ImageIcon(getClass().getResource("/games/roulette/images/rouletteWheel.gif"));
            Image scaled = spinIconOriginal.getImage().getScaledInstance(400,400,Image.SCALE_REPLICATE);
            spinner.setIcon(new ImageIcon(scaled));
            spin.setEnabled(false);
            Timer timer = new Timer(4000, event ->{
                spinner.setIcon(spinnerNew);
                rouletteGame.spin();
                showSpinResult("The wheel landed on " + rouletteGame.getNumber() + "! You won $");
                spin.setEnabled(true);
            });
            timer.setRepeats(false);
            timer.start();
            
        });
    }

    private void showSpinResult(String resultText){
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Spin Result", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        
        JPanel content = new JPanel(new BorderLayout(0,16));
        content.setBackground(CasinoColors.DEEP_BURGUNDY);
        content.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(CasinoColors.GOLDEN_YELLOW, 3), BorderFactory.createEmptyBorder(20,24,20,24)));

        JLabel title = new JLabel("SPIN RESULT", SwingConstants.CENTER);
        title.setFont(new Font(Font.MONOSPACED, Font.BOLD, 28));
        title.setForeground(CasinoColors.GOLDEN_YELLOW);

        JLabel message = new JLabel(resultText, SwingConstants.CENTER);
        message.setFont(new Font(Font.MONOSPACED, Font.BOLD, 18));
        message.setForeground(CasinoColors.PALE_CREAM);

        JButton continueButton = new JButton("CONTINUE");
        continueButton.setBackground(CasinoColors.RASPBERRY);
        continueButton.setForeground(CasinoColors.PALE_CREAM);
        continueButton.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
        continueButton.addActionListener(e -> dialog.dispose());

        content.add(title, BorderLayout.NORTH);
        content.add(message, BorderLayout.CENTER);
        content.add(continueButton, BorderLayout.SOUTH);

        dialog.setContentPane(content);
        dialog.setSize(440,240);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);
        dialog.getRootPane().setDefaultButton(continueButton);
        dialog.setVisible(true);


    }
    
}
