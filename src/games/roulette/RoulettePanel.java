package games.roulette;

import javax.swing.JPanel;
import menu.CasinoColors;
import menu.CasinoFrame;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import javax.swing.JLabel;
import java.awt.Color;
import java.util.ArrayList;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import java.awt.Dimension;
import javax.swing.JToggleButton;
import menu.GameHeaderPanel;
import menu.GameNavigationPanel;
import player.GameSession;
import java.awt.Font;
import javax.swing.Timer;
import java.awt.Dialog;
import javax.swing.JDialog;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.event.ActionListener;

public class RoulettePanel extends JPanel{

    //creates the header for the panel
    private GameHeaderPanel header;

    //creates the navigation panel on the left side of the screen
    private GameNavigationPanel navigation;
    
    //creates the basic roulette game functions
    private RouletteGame rouletteGame = new RouletteGame();

    // current bet value
    private int selectedChip = 1;

    // holds the totall amount of all chips bet
    private RouletteBet totalRouletteBet = new RouletteBet();

    //holds all bets as seprate objects
    private ArrayList<RouletteBet> bets = new ArrayList<>();

    //set background image
    private final Image background = new ImageIcon(
        RoulettePanel.class.getResource("/games/roulette/images/rouletteback.png")
    ).getImage();

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }

    //creates panel that contains the roulette game and passes in player details
    public RoulettePanel(CasinoFrame frame, GameSession gameSession){
        setLayout(new BorderLayout());

        //assigns values to objects
        header = new GameHeaderPanel("ROULETTE", gameSession);
        navigation = new GameNavigationPanel(frame, gameSession);

        // divides up roulette screen into 2 sections
        JPanel gamePanel = new JPanel(new GridLayout(1,2,10,0));

        //creates the spiner icon for the left side of the panel
        JPanel spinnerPanel = new JPanel();
        ImageIcon spinnerOriginal = new ImageIcon(getClass().getResource("/games/roulette/images/spinner.png"));
        Image spinnerScaled = spinnerOriginal.getImage().getScaledInstance(400,400, Image.SCALE_REPLICATE);
        ImageIcon spinnerNew = new ImageIcon(spinnerScaled);
        JLabel spinner = new JLabel(spinnerNew);
        spinnerPanel.add(spinner);

        //creates the panel for the betting table
        JPanel tablePanel = new JPanel(new GridBagLayout());

        //creates padding for the table to be centered in the right side panel
        tablePanel.setBorder(BorderFactory.createEmptyBorder(100, 0, 100, 50));

        //addes both of those panels to the center screen
        gamePanel.add(spinnerPanel);
        gamePanel.add(tablePanel);

        //creates the table squares sizing guide
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.BOTH;
        constraints.weighty = 1.0;

        //creates the table size for the two green boxes 
        JPanel topOfTableLeft = new JPanel(new GridLayout(2,1,0,0));
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.weightx = 3;
        constraints.weighty = 1;
        tablePanel.add(topOfTableLeft, constraints);

        //creates the table size for the number boxes
        JPanel topOfTableRight = new JPanel(new GridLayout(3,13,0,0){
            @Override
            //removes the little gap between the green boxes and the number squares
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

        
        //creates a button for the green double zero box and assigns the button the value of 0 and makes the borders and button invisible
        JButton doubleZero = new JButton("00");
        doubleZero.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        doubleZero.setBorderPainted(false);
        doubleZero.setContentAreaFilled(false);
        doubleZero.setForeground(new Color(0,0,0,0));
        doubleZero.putClientProperty("squareValue","00");
        doubleZero.setFocusPainted(false);
        topOfTableLeft.add(doubleZero);
        
        //creates a button for the green  zero box and assigns the button the value of 0 and makes the borders and button invisible
        JButton zero = new JButton("0");
        zero.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        zero.setBorderPainted(false);
        zero.setContentAreaFilled(false);
        zero.setForeground(new Color(0,0,0,0));
        zero.putClientProperty("squareValue","0");
        zero.setFocusPainted(false);
        topOfTableLeft.add(zero);


        constraints.weighty = 1;
        constraints.weightx = 1;
        constraints.gridy = 0;

        //stores the number squares in an array
        JButton[] squares = new JButton[36];
        //stores the 1st 2nd 3rd buttons in this area
        JButton[] endOfTable = new JButton[3];

        //creates the buttons that are stored in the above two array and makes them invisible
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
                label.putClientProperty("squareValue",name);
                label.setFocusPainted(false);
                topOfTableRight.add(label);
            }
            name = String.valueOf(3-i);
            JButton label = new JButton(name+ist[i]);
            label.setBorderPainted(false);
            label.setContentAreaFilled(false);
            label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            label.setForeground(new Color(0,0,0,0));
            endOfTable[i] = label;
            label.putClientProperty("squareValue",name+ist[i]);
            label.setFocusPainted(false);
            topOfTableRight.add(label);
        }
        
        //creates the panel for the rest of the squares and resets the sizing
        JPanel bottomTopOfTable = new JPanel(new GridLayout(1,3,0,0));
        GridBagConstraints rangePosition = new GridBagConstraints();
        rangePosition.gridx = 1;
        rangePosition.gridy = 1;
        rangePosition.gridwidth = 1;
        rangePosition.weightx = 1;
        rangePosition.weighty = .15;
        rangePosition.fill = GridBagConstraints.BOTH;
        tablePanel.add(bottomTopOfTable, rangePosition);

        //creates the array to hold the range buttons
        JButton[] ranges = new JButton[9];
        String[] bettingRanges = {"1-12","13-24","25-36"};
        //assigns the range buttons into approptiate squares
        for(int i = 0; i <3; i++){
            JButton label = new JButton(bettingRanges[i]);
            label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            label.setBorderPainted(false);
            label.setContentAreaFilled(false);
            label.setForeground(new Color(0,0,0,0));
            ranges[i] = label;
            label.putClientProperty("squareValue",bettingRanges[i]);
            label.setFocusPainted(false);
            bottomTopOfTable.add(label);
        }
        
        //creates the final part of the betting tabel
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
        //creates final buttons and still sets it to invisible 
        for(int i=0; i <2;i++){
            JButton label = new JButton(outsideBets[i]);
            label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            label.setBorderPainted(false);
            label.setContentAreaFilled(false);
            label.setForeground(new Color(0,0,0,0));
            ranges[i+3] = label;
            label.putClientProperty("squareValue", outsideBets[i]);
            label.setFocusPainted(false);
            bottomBottomOfTable.add(label);
        }

        //creates red button makes it invisible still assigns value
        JButton red = new JButton("RED");
        red.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        red.setBorderPainted(false);
        red.setContentAreaFilled(false); 
        red.setForeground(new Color(0,0,0,0));
        ranges[5] = red;
        red.putClientProperty("squareValue","RED");
        red.setFocusPainted(false);
        bottomBottomOfTable.add(red);

        //creates the black button makes it invisible and assigns value
        JButton black = new JButton("BLACK");
        black.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        black.setBorderPainted(false);
        black.setContentAreaFilled(false); 
        black.setForeground(new Color(0,0,0,0));
        ranges[6] = black;
        black.putClientProperty("squareValue","BLACK");
        black.setFocusPainted(false);
        bottomBottomOfTable.add(black);

        //finishes the final buttons and assigning their values
        for(int i=4; i <6;i++){
            JButton label = new JButton(outsideBets[i]);
            label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            label.setBorderPainted(false);
            label.setContentAreaFilled(false); 
            label.setForeground(new Color(0,0,0,0));
            ranges[(i%3)+6] = label;
            label.setFocusPainted(false);
            label.putClientProperty("squareValue",outsideBets[i]);
            bottomBottomOfTable.add(label);
        }

        //creates the south side part of the screen controls chip selection
        JPanel chipSelection = new JPanel(new GridLayout(1,7,0,0));
        chipSelection.setPreferredSize(new Dimension(100,150));

        //creates the spin button and adds teh appropriate colors
        JButton spin = new JButton("Spin");
        spin.setFont(new Font("Monospaced", Font.BOLD, 36));
        spin.setForeground(CasinoColors.GOLDEN_YELLOW);
        spin.setBackground(CasinoColors.RASPBERRY);
        spin.setBorder(BorderFactory.createLineBorder(CasinoColors.GOLDEN_YELLOW, 2));
        spin.setFocusPainted(false);
        chipSelection.add(spin);

        //splits the second column of the chip selection panel
        JPanel resetAndBet = new JPanel(new BorderLayout());
        resetAndBet.setOpaque(false);

        //creates the label that displays total value of bets
        JLabel betAmount = new JLabel("$____", JLabel.CENTER);
        betAmount.setFont(new Font("Monospaced", Font.BOLD, 18));
        betAmount.setForeground(CasinoColors.GOLDEN_YELLOW);
        resetAndBet.add(betAmount, BorderLayout.CENTER);

        //creates a button that says reset and colors it
        JButton reset = new JButton("RESET");
        reset.setFont(new Font("Monospaced", Font.BOLD, 36));
        reset.setFocusPainted(false);
        reset.setForeground(CasinoColors.GOLDEN_YELLOW);
        reset.setBackground(CasinoColors.RASPBERRY);
        reset.setBorder(BorderFactory.createLineBorder(CasinoColors.GOLDEN_YELLOW, 2));
        resetAndBet.add(reset, BorderLayout.SOUTH);

        chipSelection.add(resetAndBet);
        
        //aads chip buttons and images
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

        //assigns panels to the appropriate positions
        add(gamePanel, BorderLayout.CENTER);
        add(chipSelection, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);
        add(navigation, BorderLayout.WEST);

        //sets background of all panels to invisible 
        gamePanel.setOpaque(false);
        spinnerPanel.setOpaque(false);
        tablePanel.setOpaque(false);
        topOfTableLeft.setOpaque(false);
        topOfTableRight.setOpaque(false);
        bottomTopOfTable.setOpaque(false);
        bottomBottomOfTable.setOpaque(false);
        chipSelection.setOpaque(false);

        //creates a list of "JButtons" that have a value bet on
        ArrayList<JButton> usedSquares = new ArrayList<>();
        spin.addActionListener(e->{
            //creates new icon for the gif of the spinning wheel
            ImageIcon spinIconOriginal = new ImageIcon(getClass().getResource("/games/roulette/images/rouletteWheel.gif"));
            Image scaled = spinIconOriginal.getImage().getScaledInstance(400,400,Image.SCALE_REPLICATE);
            spinner.setIcon(new ImageIcon(scaled));
            spin.setEnabled(false);
            //creates a timer that basically delays the code from switching the image back to the stagnent wheel
            Timer timer = new Timer(3000, event ->{
                spinner.setIcon(spinnerNew);
                //generates a new random number
                rouletteGame.spin();
                calculateWin();
                //creates pop up box
                showSpinResult("The wheel landed on " + rouletteGame.getNumber() + "! You won $" + totalRouletteBet.getWinAmount());
                spin.setEnabled(true);
                gameSession.getCurrentPlayer().setCredits(gameSession.getCurrentPlayer().getCredits() + totalRouletteBet.getWinAmount());
                gameSession.getCurrentPlayer().setPlayTokens((gameSession.getCurrentPlayer().getPlayTokens() - 1));
                bets.clear();
                betAmount.setText("$0");
                totalRouletteBet.setWinAmount(0);
                for(int i = 0; i < usedSquares.size();i++){
                    usedSquares.get(i).setIcon(null);
                }
                totalRouletteBet.setBet(0);
                usedSquares.clear();
                //checks to see if player needs to switch
                if (gameSession.isPlayerFinished() || gameSession.getCurrentPlayer().getCredits() == 0){
                    gameSession.switchCurrentPlayer();
                    if(gameSession.checkIfGameFinished()){

                    }else{
                        frame.showScreen("LOBBY");
                        nextPlayer();
                    }
                }
                header.refresh();
            });
            timer.setRepeats(false);
            timer.start();
            
        });

        //clears the bet table of all icons and resets bets to zero
        reset.addActionListener(e -> {
            gameSession.getCurrentPlayer().setCredits(gameSession.getCurrentPlayer().getCredits() + totalRouletteBet.getBet());
            totalRouletteBet.setBet(0);
            betAmount.setText("$0");
            for(int i = 0; i < usedSquares.size();i++){
                usedSquares.get(i).setIcon(null);
            }
            usedSquares.clear();
            bets.clear();
            header.refresh();
        });

        //creates a button group so that only button can be selected at a time
        ButtonGroup chipGroup = new ButtonGroup();
        ActionListener selectChip = event -> {
            JToggleButton clicked = (JToggleButton) event.getSource();
            selectedChip = Integer.parseInt(clicked.getActionCommand());
        };
        
        //assigns each button its bet value
        for (int i = 0; i < chips.length; i++){
            chips[i].setActionCommand(chipsValue[i]);
            chips[i].addActionListener(selectChip);
            chipGroup.add(chips[i]);
        }
        chips[0].setSelected(true);
        
        ActionListener selectSquare = event -> {
            //finds the button that was clicked
            JButton clicked = (JButton) event.getSource();
            usedSquares.add(clicked);
            //if player has enough money it places bet
            if(gameSession.getCurrentPlayer().getCredits() >= selectedChip){
                ImageIcon placedChip = new ImageIcon(getClass().getResource(imageLocation[0]));
                Image placedChipScaled;
                //locks in the size
                clicked.setPreferredSize(clicked.getPreferredSize());
                clicked.setText("");
                //creates bet with correct value
                RouletteBet bet = new RouletteBet();
                //sets icon and updates player credits
                switch(selectedChip){
                    case 1:
                        placedChip = new ImageIcon(getClass().getResource(imageLocation[0]));
                        gameSession.getCurrentPlayer().setCredits(gameSession.getCurrentPlayer().getCredits() - 1);
                        totalRouletteBet.setBet(totalRouletteBet.getBet()+1);
                        bet.setBet(1);
                        break;
                    case 10:
                        placedChip = new ImageIcon(getClass().getResource(imageLocation[1]));
                        gameSession.getCurrentPlayer().setCredits(gameSession.getCurrentPlayer().getCredits() - 10);
                        totalRouletteBet.setBet(totalRouletteBet.getBet()+10);
                        bet.setBet(10);
                        break;
                    case 100:
                        placedChip = new ImageIcon(getClass().getResource(imageLocation[2]));
                        gameSession.getCurrentPlayer().setCredits(gameSession.getCurrentPlayer().getCredits() - 100);
                        totalRouletteBet.setBet(totalRouletteBet.getBet()+100);
                        bet.setBet(100);
                        break;
                    case 250:
                        placedChip = new ImageIcon(getClass().getResource(imageLocation[3]));
                        gameSession.getCurrentPlayer().setCredits(gameSession.getCurrentPlayer().getCredits() - 250);
                        totalRouletteBet.setBet(totalRouletteBet.getBet()+250);
                        bet.setBet(250);
                        break;
                    case 500:
                        placedChip = new ImageIcon(getClass().getResource(imageLocation[4]));
                        gameSession.getCurrentPlayer().setCredits(gameSession.getCurrentPlayer().getCredits() - 500);
                        totalRouletteBet.setBet(totalRouletteBet.getBet()+500);
                        bet.setBet(500);
                        break;
                }
                        //sets the bet type
                        if(clicked.getClientProperty("squareValue").equals("RED")){
                            bet.setRed(true);
                        }else if(clicked.getClientProperty("squareValue").equals("BLACK")){
                            bet.setBlack(true);
                        }else if (clicked.getClientProperty("squareValue").equals("0")){
                            bet.setNumberPresent(0);
                        }else if (clicked.getClientProperty("squareValue").equals("00")){
                            bet.setNumberPresent(37);
                        }else if(clicked.getClientProperty("squareValue").equals("1-12")){
                            bet.setOneToTwelve(true);
                        }else if(clicked.getClientProperty("squareValue").equals("13-24")){
                            bet.setThirteenToTwentyfour(true);
                        }else if(clicked.getClientProperty("squareValue").equals("25-36")){
                            bet.setTwentyfiveToThirtysix(true);
                        }else if(clicked.getClientProperty("squareValue").equals("1-18")){
                            bet.setOneToEighteen(true);
                        }else if(clicked.getClientProperty("squareValue").equals("EVEN")){
                            bet.setEven(true);
                        }else if(clicked.getClientProperty("squareValue").equals("ODD")){
                            bet.setOdd(true);
                        }else if(clicked.getClientProperty("squareValue").equals("19-36")){
                            bet.setNineteenToThirtysix(true);
                        }else if(clicked.getClientProperty("squareValue").equals("3rd")){
                            bet.setThird(true);
                        }else if(clicked.getClientProperty("squareValue").equals("2nd")){
                            bet.setSecond(true);
                        }else if(clicked.getClientProperty("squareValue").equals("1st")){
                            bet.setFirst(true);
                        }else{
                            bet.setNumberPresent(Integer.parseInt((String) clicked.getClientProperty("squareValue")));
                        }
                        bets.add(bet);

                        //size the chip and places it on the square and updates bet amount
                        placedChipScaled = placedChip.getImage().getScaledInstance(30,30,Image.SCALE_REPLICATE);
                        clicked.setIcon(new ImageIcon(placedChipScaled));
                        betAmount.setText("$"+ totalRouletteBet.getBet());
                        header.refresh();
            }
        };
        //adds action listenrs to entire tables buttons
        for(int i= 0; i< squares.length; i++){
            squares[i].addActionListener(selectSquare);
        }
        doubleZero.addActionListener(selectSquare);
        zero.addActionListener(selectSquare);
        for(int i =0; i < endOfTable.length; i++){
            endOfTable[i].addActionListener(selectSquare);
        }
        for(int i = 0; i < ranges.length;i++){
            ranges[i].addActionListener(selectSquare);
        }
    }

    //sets number to waht was spun and calculates if it was a win for each bet made
    private void calculateWin(){
        int number = -1;
        if(rouletteGame.getNumber().equals("00")){
            number = 37;
        }else{
            number = Integer.parseInt(rouletteGame.getNumber());
        }

        for(int i = 0; i < bets.size();i++){
            if(bets.get(i).getRed() && rouletteGame.getColor() == 'r'){
                totalRouletteBet.setWinAmount(totalRouletteBet.getWinAmount() + bets.get(i).getWinAmount());
            }else if(bets.get(i).getBlack() && rouletteGame.getColor() == 'b'){
                totalRouletteBet.setWinAmount(totalRouletteBet.getWinAmount() + bets.get(i).getWinAmount());
            }else if(bets.get(i).getEven() && number % 2 == 0 && number != 0){
                totalRouletteBet.setWinAmount(totalRouletteBet.getWinAmount() + bets.get(i).getWinAmount());
            }else if(bets.get(i).getOdd() && number %2 != 0 && number != 37){
                totalRouletteBet.setWinAmount(totalRouletteBet.getWinAmount() + bets.get(i).getWinAmount());
            }else if(bets.get(i).getOneToTwelve() && number < 13 && number > 0){
                totalRouletteBet.setWinAmount(totalRouletteBet.getWinAmount() + bets.get(i).getWinAmount());
            }else if(bets.get(i).getThirteenToTwentyfour() && number < 25 && number > 12){
                totalRouletteBet.setWinAmount(totalRouletteBet.getWinAmount() + bets.get(i).getWinAmount());
            }else if(bets.get(i).getTwentyfiveToThirtysix() && number < 37 && number > 24){
                totalRouletteBet.setWinAmount(totalRouletteBet.getWinAmount() + bets.get(i).getWinAmount());
            }else if(bets.get(i).getOneToEighteen() && number < 19 && number > 0){
                totalRouletteBet.setWinAmount(totalRouletteBet.getWinAmount() + bets.get(i).getWinAmount());
            }else if(bets.get(i).getNineteenToThirtysix() && number < 37 && number > 18){
                totalRouletteBet.setWinAmount(totalRouletteBet.getWinAmount() + bets.get(i).getWinAmount());
            }else if(bets.get(i).getNumberPresent() == number){
                totalRouletteBet.setWinAmount(totalRouletteBet.getWinAmount() + bets.get(i).getWinAmount());
            }else if(bets.get(i).getThird() && number % 3 ==0){
                totalRouletteBet.setWinAmount(totalRouletteBet.getWinAmount() + bets.get(i).getWinAmount());
            }else if(bets.get(i).getSecond() && number % 3 == 2){
                totalRouletteBet.setWinAmount(totalRouletteBet.getWinAmount() + bets.get(i).getWinAmount());
            }else if(bets.get(i).getFirst() && number % 3 == 1){
                totalRouletteBet.setWinAmount(totalRouletteBet.getWinAmount() + bets.get(i).getWinAmount());
            }
        }
    }
    
    //creats the dialog box that displays win results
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
        dialog.setSize(480,280);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);
        dialog.getRootPane().setDefaultButton(continueButton);
        dialog.setVisible(true);
    }

    //creates dialog box that displays next player
    private void nextPlayer(){
        JDialog next = new JDialog(SwingUtilities.getWindowAncestor(this), "Next Player", Dialog.ModalityType.APPLICATION_MODAL);
        next.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel content = new JPanel(new BorderLayout(0,16));
        content.setBackground(CasinoColors.DEEP_BURGUNDY);
        content.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(CasinoColors.GOLDEN_YELLOW, 3), BorderFactory.createEmptyBorder(20,24,20,24)));
        
        JLabel title = new JLabel("Next Player", SwingConstants.CENTER);
        title.setFont(new Font(Font.MONOSPACED, Font.BOLD, 28));
        title.setForeground(CasinoColors.GOLDEN_YELLOW);

        JButton close = new JButton("Close");
        close.setBackground(CasinoColors.RASPBERRY);
        close.setForeground(CasinoColors.PALE_CREAM);
        close.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
        close.addActionListener(e -> next.dispose());


        content.add(title, BorderLayout.CENTER);
        content.add(close, BorderLayout.SOUTH);

        next.add(content);

        next.setContentPane(content);
        next.setSize(480,280);
        next.setResizable(false);
        next.setLocationRelativeTo(this);
        next.getRootPane().setDefaultButton(close);
        next.setVisible(true);


    }
    
}
