package games.blackjack;
import javax.swing.*;

import menu.CasinoColors;
import menu.CasinoFrame;
import menu.GameHeaderPanel;
import menu.GameNavigationPanel;
import player.GameSession;
import player.Player;
import java.util.ArrayList;
import java.awt.event.HierarchyEvent;
import java.awt.*;

//Blackjack screen. The table is in the middle, the betting panel is on the right,
public class BJPanel extends JPanel {
    private JPanel panel = new JPanel(null);   //the table itself, null layout so cards can go in exact spots
    private JPanel wrapper = new JPanel(new GridBagLayout());   //only job is keeping the table centered
    private GameSession gameSession;
    private GameHeaderPanel header;
    private GameNavigationPanel navigation;
    private CasinoFrame frame;
    private final double S = 2.0;   //scale for everything on the table, raise it to make the whole table bigger
    private JLabel userScoreLabel;
    private JLabel dealerScoreLabel;
    private JButton hitButton;
    private JButton standButton;
    private ArrayList<JLabel> dealerLabels = new ArrayList<>();   //dealer card labels, saved so they can be swapped out later
    private int userScore = 0;   //raw scores where every ace counts as 100 (see scoreText)
    private int dealerScore = 0;
    private Boolean playerReachLimit = false;   //player busted
    private Boolean dealerReachLimit = false;   //dealer busted
    private DeckOfCards cards;   //fields so the HIT and STAND listeners always use the current hand
    private BJGame game;
    private int bet = 0;   //credits on the current hand
    private boolean roundInProgress = false;   //true once DEAL gets pressed, false while betting
    private int[] chipValues = {1, 10, 100, 250, 500};   //same chips as roulette
    private JButton[] chipButtons = new JButton[5];
    private JLabel betLabel;
    private JLabel betPromptLabel;
    private JButton resetButton;
    private JButton dealButton;

    public BJPanel(CasinoFrame frame, GameSession gameSession) {
        this.frame = frame;
        this.gameSession = gameSession;
        setWindow();
        startBetting();   //table starts empty and waits for a bet
        //runs every time this screen gets opened, since credits might have changed in another game
        this.addHierarchyListener(e -> {
            if ((e.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) != 0
                && this.isShowing()) {
                header.refresh();
                updateBetButtons();
            }
        });
    }

    //Sets up everything on the screen. Only runs once, when the panel gets made
   public void setWindow(){
        //the table, dark plum with a gold border to match the rest of the casino
        panel.setPreferredSize(new Dimension(s(225), s(296)));
        panel.setBackground(CasinoColors.DARK_PLUM);
        panel.setBorder(BorderFactory.createLineBorder(CasinoColors.GOLDEN_YELLOW, 3));
        wrapper.setBackground(CasinoColors.DEEP_BURGUNDY);
        wrapper.add(panel);
        //header on top, QUIT/LOBBY bar on the left, table in the middle, bets on the right
        setLayout(new BorderLayout());
        header = new GameHeaderPanel("BLACKJACK", gameSession);
        navigation = new GameNavigationPanel(frame, gameSession);
        this.add(header, BorderLayout.NORTH);
        this.add(navigation, BorderLayout.WEST);
        this.add(wrapper, BorderLayout.CENTER);
        this.add(makeBetPanel(), BorderLayout.EAST);
        //score boxes. the dealer's sits above the dealer cards and the player's sits under theirs
        dealerScoreLabel = makeScoreLabel();
        userScoreLabel = makeScoreLabel();
        dealerScoreLabel.setBounds(s(100), s(8), s(36), s(16));
        userScoreLabel.setBounds(s(93), s(232), s(36), s(16));
        panel.add(dealerScoreLabel);
        panel.add(userScoreLabel);
        //"PLACE YOUR BET" in the middle of the table, only shows up while betting
        betPromptLabel = new JLabel("PLACE YOUR BET", SwingConstants.CENTER);
        betPromptLabel.setFont(new Font("Monospaced", Font.BOLD, s(11)));
        betPromptLabel.setForeground(CasinoColors.GOLDEN_YELLOW);
        betPromptLabel.setBounds(s(12), s(114), s(201), s(24));
        panel.add(betPromptLabel);
        //HIT and STAND go side by side under the player's cards
        hitButton = new JButton("HIT");
        hitButton.setFont(new Font("Monospaced", Font.BOLD, s(9)));
        hitButton.setForeground(CasinoColors.GOLDEN_YELLOW);
        hitButton.setBackground(CasinoColors.RASPBERRY);
        hitButton.setOpaque(true);   //macs tend to ignore the background color without this
        hitButton.setBorder(BorderFactory.createLineBorder(CasinoColors.GOLDEN_YELLOW, 2));
        hitButton.setFocusPainted(false);
        hitButton.setBounds(s(49), s(256), s(60), s(20));
        panel.add(hitButton);
        standButton = new JButton("STAND");
        standButton.setFont(new Font("Monospaced", Font.BOLD, s(9)));
        standButton.setForeground(CasinoColors.GOLDEN_YELLOW);
        standButton.setBackground(CasinoColors.RASPBERRY);
        standButton.setOpaque(true);
        standButton.setBorder(BorderFactory.createLineBorder(CasinoColors.GOLDEN_YELLOW, 2));
        standButton.setFocusPainted(false);
        standButton.setBounds(s(115), s(256), s(60), s(20));
        panel.add(standButton);

        //listeners only get added once here. if they were in playRound they'd stack up every hand
        //and one click would run them a bunch of times
        hitButton.addActionListener(e -> {
            //draw a card, put it on the table and update the score
            this.userScore = game.userHit(cards);
            addUserCard(game);
            this.userScoreLabel.setText(scoreText(this.userScore));
            //21 or over means the player's turn is done
            if(bestScore(this.userScore) >= 21){
                if(bestScore(this.userScore) > 21){
                    this.playerReachLimit = true;
                }
                dealerPlays(cards, game);
            }
        });

        //player is done, so it's the dealer's turn
        standButton.addActionListener(e -> {
            dealerPlays(cards, game);
        });
}
    //Starts a hand. The DEAL button calls this, and the bet is already taken out by then
    public void playRound(){
        //lock in the bet and switch the table from betting mode to playing mode
        this.roundInProgress = true;
        updateBetButtons();
        betPromptLabel.setVisible(false);
        userScoreLabel.setVisible(true);
        dealerScoreLabel.setVisible(true);
        hitButton.setEnabled(true);
        standButton.setEnabled(true);
        //fresh shuffled deck and a new game every hand
        this.cards = new DeckOfCards();
        cards.shuffleDeck();
        this.game = new BJGame();
        int[] userDealersNumbers = game.startRound(cards);   //[0] is the player's score, [1] is the dealer's face up card
        showCards(game.getUserHand(), game.getDealerHand());

        this.userScore = userDealersNumbers[0];
        userScoreLabel.setText(scoreText(userDealersNumbers[0]));
        dealerScoreLabel.setText(scoreText(userDealersNumbers[1]));

        //blackjack on the deal, so there's nothing for the player to do and the dealer goes right away
        if(bestScore(this.userScore) == 21){
            dealerPlays(cards, game);
        }
}
    //Deals the first 4 cards onto the table. The dealer's second card shows the card back
    public void showCards(String[][] userCards, String[][] dealerCards){
        String userCardPng = formStringPng(userCards[0]);
        String userCard2Png = formStringPng(userCards[1]);
        String dealerCardPng = formStringPng(dealerCards[0]);
        JLabel[] cardLabels = new JLabel[4];

        //load the pictures out of the assets folder
        ImageIcon userCard = new ImageIcon(getClass().getResource("/games/blackjack/blackjack_assets/" + userCardPng));
        ImageIcon userCard2 = new ImageIcon(getClass().getResource("/games/blackjack/blackjack_assets/" + userCard2Png));
        ImageIcon dealerCard = new ImageIcon(getClass().getResource("/games/blackjack/blackjack_assets/" + dealerCardPng));
        ImageIcon backOfCard = new ImageIcon(getClass().getResource("/games/blackjack/blackjack_assets/card_back.png"));

        //shrink them down to card size, the dealer's cards are a little smaller
        Image backOfCardScale = backOfCard.getImage().getScaledInstance(s(30), s(40), Image.SCALE_SMOOTH);
        Image userCardScale = userCard.getImage().getScaledInstance(s(31), s(42), Image.SCALE_SMOOTH);
        Image userCardScale2 = userCard2.getImage().getScaledInstance(s(31), s(42), Image.SCALE_SMOOTH);
        Image dealerCardScale = dealerCard.getImage().getScaledInstance(s(30), s(40), Image.SCALE_SMOOTH);
        cardLabels[0] = new JLabel(new ImageIcon(userCardScale));
        cardLabels[1] = new JLabel(new ImageIcon(userCardScale2));
        cardLabels[2] = new JLabel(new ImageIcon(dealerCardScale));
        cardLabels[3] = new JLabel(new ImageIcon(backOfCardScale));


        //spots are measured off the reference screenshot, the second card overlaps the first a bit
        cardLabels[0].setBounds(s(102), s(185), s(31), s(42));
        cardLabels[1].setBounds(s(89), s(182), s(31), s(42));
        cardLabels[2].setBounds(s(110), s(30), s(30), s(40));
        cardLabels[3].setBounds(s(97), s(30), s(30), s(40));

        for(int i = 0; i < 4; i++){
            panel.add(cardLabels[i]);
        }
        //saved so addDealerCard can take them off when the face down card flips
        dealerLabels.add(cardLabels[2]);
        dealerLabels.add(cardLabels[3]);
        panel.revalidate();
        panel.repaint();

    }

    //Turns a card into the name of its picture file, like "K_of_hearts.png"
    //card[1] is the suit, card[2] is the face (Jack, Queen, King, Ace or Default) and card[3] is the number
    public String formStringPng(String[] card){
        String[] imagePath = new String[2];   //[0] is the number or letter, [1] is the suit
        //10s and face cards both have "10" as the number, so the face decides which one it is
        if(card[3] == "10"){
            if(card[2] == "Default"){
                imagePath[0] = "10";
            }else{
                imagePath[0] = card[2].substring(0,1);   //J, Q or K
            }
              imagePath[1] = card[1].toLowerCase();
        }else if(card[3] != null){   //regular number cards, 2 through 9
            imagePath[0] = card[3];
            imagePath[1] = card[1].toLowerCase();
        }else{   //aces don't have a number, so they end up here
            imagePath[0] = "A";
            imagePath[1] = card[1].toLowerCase();
        }
        String formedString = imagePath[0] + "_of_" + imagePath[1] + ".png";
        System.out.println(formedString);   //handy for seeing which card got drawn
        return formedString;

    }
    //One of the gold score boxes on the table
    private JLabel makeScoreLabel() {
        JLabel label = new JLabel("0", SwingConstants.CENTER);
        label.setFont(new Font("Monospaced", Font.BOLD, s(10)));
        label.setForeground(CasinoColors.GOLDEN_YELLOW);
        label.setBackground(CasinoColors.DEEP_BURGUNDY);
        label.setOpaque(true);
        label.setBorder(BorderFactory.createLineBorder(CasinoColors.GOLDEN_YELLOW, 2));
        return label;
    }

    //Scales a size by S so everything on the table grows or shrinks together
    private int s(int v) {
        return (int)(v * S);
    }

    //Text for the score boxes. Aces get stored as 100 each, so the hundreds place is how many aces there are.
    //If counting one ace as 11 doesn't bust, it shows both totals like "7/17"
    private String scoreText(int score) {
        int aces = score / 100;
        int low = (score % 100) + aces;   //every ace counted as 1
        int high = low + 10;   //one ace counted as 11 (two of them would already be 22)

        if (aces > 0 && high == 21) {   //soft 21 just shows 21
            return "21";
        } else if (aces > 0 && high < 21) {
            return low + "/" + high;
        } else {
            return String.valueOf(low);
        }
    }

    //Dealer draws one card and the score box updates
    private void dealersTurn(DeckOfCards cards, BJGame game){
        this.dealerScore = game.dealerHit(cards);
        addDealerCard(game);
        if(bestScore(this.dealerScore) > 21){
            this.dealerReachLimit = true;
        }
        this.dealerScoreLabel.setText(scoreText(this.dealerScore));
    }

    //Loads a card picture, scales it and places it on the table. x, y, w and h get run through s() in here
    private JLabel makeCardLabel(String[] card, int x, int y, int w, int h) {
        String png = formStringPng(card);
        ImageIcon icon = new ImageIcon(getClass().getResource("/games/blackjack/blackjack_assets/" + png));
        Image scaled = icon.getImage().getScaledInstance(s(w), s(h), Image.SCALE_SMOOTH);
        JLabel label = new JLabel(new ImageIcon(scaled));
        label.setBounds(s(x), s(y), s(w), s(h));
        return label;
    }

    //Adds the newest card to the player's hand, fanned out to the right
    private void addUserCard(BJGame game) {
        String[][] hand = game.getUserHand();
        int i = hand.length - 1;   //index of the card that just got drawn
        int x = 102 + 13 * (i - 1);   //13 to the right of the last card
        int y = 185 - 3 * (i % 2);   //bumps up and down by 3 like the first two cards
        JLabel label = makeCardLabel(hand[i], x, y, 31, 42);
        panel.add(label);
        panel.setComponentZOrder(label, 0);   //0 means it gets drawn on top
        panel.revalidate();
        panel.repaint();
    }

    //Redraws the whole dealer hand from scratch. That way the face down card flips over
    //and any new cards show up, all in one go
    private void addDealerCard(BJGame game) {
        //clear off the old dealer cards first
        for (int i = 0; i < dealerLabels.size(); i++) {
        panel.remove(dealerLabels.get(i));
        }
        dealerLabels.clear();

        //the card that was face down goes on the bottom, everything else stacks on top going right
        String[][] hand = game.getDealerHand();
        addDealerLabel(hand[1], 97);
        addDealerLabel(hand[0], 110);
        for (int i = 2; i < hand.length; i++) {
        addDealerLabel(hand[i], 110 + 13 * (i - 1));
        }
        panel.revalidate();
        panel.repaint();
        }

        //Puts one dealer card on the table and adds it to dealerLabels
        private void addDealerLabel(String[] card, int x) {
        JLabel label = makeCardLabel(card, x, 30, 30, 40);
        panel.add(label);
        panel.setComponentZOrder(label, 0);
        dealerLabels.add(label);
    }
    //Same ace math as scoreText but returns the single total the game uses.
    //An ace counts as 11 unless that would bust, then it counts as 1
    private int bestScore(int score) {
        int aces = score / 100;
        int low = (score % 100) + aces;
        int high = low + 10;
        if (aces > 0 && high <= 21) {
            return high;
        } else {
            return low;
        }
    }

    //Dealer's turn. Flips the face down card, then keeps drawing until it has 17 or more
    private void dealerPlays(DeckOfCards cards, BJGame game) {
        hitButton.setEnabled(false);   //no hitting or standing while the dealer goes
        standButton.setEnabled(false);
        this.dealerScore = game.getDealerScore();
        addDealerCard(game);
        this.dealerScoreLabel.setText(scoreText(this.dealerScore));   //dealer's real total now that both cards are showing

        //a Timer draws one card every 0.8 sec. Thread.sleep would freeze the window and every card would pop in at once
        Timer dealerTimer = new Timer(800, e -> {
            if (bestScore(this.dealerScore) < 17) {   //stands on 17, soft 17 included
                dealersTurn(cards, game);
            } else {
                ((Timer) e.getSource()).stop();
                endRound();
            }
        });
        dealerTimer.start();
    }

    //Hand's over. Shows the final scores, pays out and takes a token, then brings up the popup
    private void endRound() {
        userScoreLabel.setText(String.valueOf(bestScore(this.userScore)));
        dealerScoreLabel.setText(String.valueOf(bestScore(this.dealerScore)));
        hitButton.setEnabled(false);
        standButton.setEnabled(false);
        String result = getResult();
        int winnings = payout(result);
        Player player = gameSession.getCurrentPlayer();
        player.setCredits(player.getCredits() + winnings);   //the bet already came out when the chips went down, so this just adds what they won
        player.setPlayTokens(player.getPlayTokens() - 1);   //each hand costs a token, same as a roulette spin
        header.refresh();
        //wait a second so the player can see how the hand ended before the popup covers it
        Timer delay = new Timer(1000, e -> showResult(result, winnings));
        delay.setRepeats(false);
        delay.start();
    }

    //Decides how the hand went. Gives back "win", "lose", "tie" or "blackjack"
    private String getResult() {
        int user = bestScore(this.userScore);
        int dealer = bestScore(this.dealerScore);
        boolean userNatural = game.getUserHand().length == 2 && user == 21;   //a natural is 21 on just the first two cards
        boolean dealerNatural = game.getDealerHand().length == 2 && dealer == 21;
        if (this.playerReachLimit) {   //busting loses even if the dealer busts too
            return "lose";
        } else if (userNatural && !dealerNatural) {   //pays 3 to 2
            return "blackjack";
        } else if (dealerNatural && !userNatural) {   //dealer's natural beats a 21 made with more cards
            return "lose";
        } else if (this.dealerReachLimit) {
            return "win";
        } else if (user > dealer) {
            return "win";
        } else if (user == dealer) {
            return "tie";
        } else {
            return "lose";
        }
    }

    //Wipes the table. Takes everything off, then puts back the stuff that's always there
    private void resetRound() {
        panel.removeAll();
        panel.add(betPromptLabel);
        panel.add(dealerScoreLabel);
        panel.add(userScoreLabel);
        panel.add(hitButton);
        panel.add(standButton);
        dealerLabels.clear();
        //scores back to 0 and nobody has busted yet
        this.userScore = 0;
        this.dealerScore = 0;
        this.playerReachLimit = false;
        this.dealerReachLimit = false;
    }

    //Popup at the end of a hand with the result, both scores and the money.
    //The button either starts a new hand or moves on to the next player
    private void showResult(String result, int winnings) {
        //the title and its color depend on how the hand went
        String title;
        Color titleColor;
        if (result.equals("blackjack")) {
            title = "BLACKJACK!";
            titleColor = CasinoColors.GOLDEN_YELLOW;
        } else if (result.equals("win")) {
            title = "YOU WIN!";
            titleColor = CasinoColors.GOLDEN_YELLOW;
        } else if (result.equals("lose")) {
            title = "YOU LOSE";
            titleColor = CasinoColors.RASPBERRY;
        } else {
            title = "TIE GAME";
            titleColor = CasinoColors.PALE_CREAM;
        }

        //money line, how much the player came out ahead or behind on this hand
        int net = winnings - this.bet;
        String moneyText;
        Color moneyColor;
        if (net > 0) {
            moneyText = "+$" + net;
            moneyColor = CasinoColors.GOLDEN_YELLOW;
        } else if (net == 0) {
            moneyText = "BET RETURNED";
            moneyColor = CasinoColors.PALE_CREAM;
        } else {
            moneyText = "-$" + this.bet;
            moneyColor = CasinoColors.RASPBERRY;
        }
        boolean playerFinished = gameSession.isPlayerFinished();   //if their turn is over the button says CONTINUE instead

        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Round Over", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setUndecorated(true);   //no title bar so it looks like part of the game

        //gold frame with a dark line inside it, kind of like a text box in an old video game
        JPanel content = new JPanel(new BorderLayout(0, 12));
        content.setBackground(CasinoColors.DEEP_BURGUNDY);
        content.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(CasinoColors.GOLDEN_YELLOW, 4),
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(CasinoColors.DARK_PLUM, 4),
                BorderFactory.createEmptyBorder(16, 24, 16, 24))));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 34));
        titleLabel.setForeground(titleColor);

        JLabel scoreLine = new JLabel("YOU: " + bestScore(this.userScore) + "   DEALER: " + bestScore(this.dealerScore), SwingConstants.CENTER);
        scoreLine.setFont(new Font("Monospaced", Font.BOLD, 18));
        scoreLine.setForeground(CasinoColors.PALE_CREAM);

        JLabel moneyLine = new JLabel(moneyText, SwingConstants.CENTER);
        moneyLine.setFont(new Font("Monospaced", Font.BOLD, 22));
        moneyLine.setForeground(moneyColor);

        //score line on top, money line right under it
        JPanel middle = new JPanel(new GridLayout(2, 1));
        middle.setOpaque(false);
        middle.add(scoreLine);
        middle.add(moneyLine);

        JButton playAgain;
        if (playerFinished) {
            playAgain = new JButton("CONTINUE");
        } else {
            playAgain = new JButton("PLAY AGAIN");
        }
        playAgain.setFont(new Font("Monospaced", Font.BOLD, 20));
        playAgain.setForeground(CasinoColors.GOLDEN_YELLOW);
        playAgain.setBackground(CasinoColors.RASPBERRY);
        playAgain.setOpaque(true);
        playAgain.setBorder(BorderFactory.createLineBorder(CasinoColors.GOLDEN_YELLOW, 3));
        playAgain.setFocusPainted(false);
        playAgain.setPreferredSize(new Dimension(0, 44));
        playAgain.addActionListener(e -> {
            dialog.dispose();
            if (playerFinished) {
                finishTurn();   //on to the next player
            } else {
                startBetting();   //back to the chips for another hand
            }
        });

        content.add(titleLabel, BorderLayout.NORTH);
        content.add(middle, BorderLayout.CENTER);
        content.add(playAgain, BorderLayout.SOUTH);

        dialog.setContentPane(content);
        dialog.setSize(400, 260);
        dialog.setLocationRelativeTo(this);
        dialog.getRootPane().setDefaultButton(playAgain);   //pressing enter clicks the button too
        dialog.setVisible(true);
    }

    private JPanel makeBetPanel() {
        JPanel betPanel = new JPanel(new BorderLayout(0, 10));
        betPanel.setBackground(CasinoColors.DEEP_BURGUNDY);
        betPanel.setPreferredSize(new Dimension(170, 0));   //only the width matters here, BorderLayout stretches the height
        betPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 3, 0, 0, CasinoColors.GOLDEN_YELLOW),   //gold line down the left edge like the side bar has
            BorderFactory.createEmptyBorder(12, 14, 12, 14)));

     
        JLabel betTitle = new JLabel("YOUR BET", SwingConstants.CENTER);
        betTitle.setFont(new Font("Monospaced", Font.BOLD, 16));
        betTitle.setForeground(CasinoColors.PALE_CREAM);

        betLabel = new JLabel("$0", SwingConstants.CENTER);
        betLabel.setFont(new Font("Monospaced", Font.BOLD, 28));
        betLabel.setForeground(CasinoColors.GOLDEN_YELLOW);

        JPanel top = new JPanel(new GridLayout(2, 1));
        top.setOpaque(false);
        top.add(betTitle);
        top.add(betLabel);

        //one chip per row, using the same chip pictures as roulette
        JPanel chipPanel = new JPanel(new GridLayout(5, 1, 0, 4));
        chipPanel.setOpaque(false);
        for (int i = 0; i < chipValues.length; i++) {
            ImageIcon chipIcon = new ImageIcon(getClass().getResource("/games/roulette/images/chip" + chipValues[i] + ".png"));
            Image scaled = chipIcon.getImage().getScaledInstance(64, 64, Image.SCALE_REPLICATE);   //REPLICATE keeps the pixel art from going blurry
            JButton chip = new JButton(new ImageIcon(scaled));
            chip.setContentAreaFilled(false);   //hides the button background so you just see the chip
            chip.setBorderPainted(false);
            chip.setFocusPainted(false);
            int value = chipValues[i];   //copied into its own variable so the lambda can use it
            chip.addActionListener(e -> addToBet(value));
            chipButtons[i] = chip;
            chipPanel.add(chip);
        }

        resetButton = makePixelButton("RESET");
        resetButton.addActionListener(e -> resetBet());
        dealButton = makePixelButton("DEAL");
        dealButton.addActionListener(e -> playRound());

    
        JPanel bottom = new JPanel(new GridLayout(2, 1, 0, 8));
        bottom.setOpaque(false);
        bottom.add(resetButton);
        bottom.add(dealButton);

        betPanel.add(top, BorderLayout.NORTH);
        betPanel.add(chipPanel, BorderLayout.CENTER);
        betPanel.add(bottom, BorderLayout.SOUTH);
        return betPanel;
    }

    //Makes a button that matches hit and stand
    private JButton makePixelButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Monospaced", Font.BOLD, 18));
        button.setForeground(CasinoColors.GOLDEN_YELLOW);
        button.setBackground(CasinoColors.RASPBERRY);
        button.setOpaque(true);
        button.setBorder(BorderFactory.createLineBorder(CasinoColors.GOLDEN_YELLOW, 2));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(0, 40));
        return button;
    }

    //Chip click. Moves credits from the player onto the bet, like putting a chip down in roulette
    private void addToBet(int amount) {
        Player player = gameSession.getCurrentPlayer();
        if (!roundInProgress && player.getCredits() >= amount) {   //only while betting, and only if they can afford it
            player.setCredits(player.getCredits() - amount);
            this.bet += amount;
            betLabel.setText("$" + this.bet);
            header.refresh();
            updateBetButtons();
        }
    }

    //RESET button. Gives the whole bet back to the player
    private void resetBet() {
        Player player = gameSession.getCurrentPlayer();
        player.setCredits(player.getCredits() + this.bet);
        this.bet = 0;
        betLabel.setText("$0");
        header.refresh();
        updateBetButtons();
    }

    //Turns the chips and bet buttons on or off. Chips the player can't afford get greyed out
    private void updateBetButtons() {
        Player player = gameSession.getCurrentPlayer();
        boolean betting = !roundInProgress && player != null;   //no betting once a hand has started
        for (int i = 0; i < chipButtons.length; i++) {
            chipButtons[i].setEnabled(betting && player.getCredits() >= chipValues[i]);
        }
        resetButton.setEnabled(betting && this.bet > 0);
        dealButton.setEnabled(betting && this.bet > 0 && player.getPlayTokens() > 0);   //need a bet and at least 1 token to deal
    }

    //Gets the table ready for a new bet. Runs when the panel gets made and after every hand
    private void startBetting() {
        resetRound();
        this.bet = 0;
        this.roundInProgress = false;
        betLabel.setText("$0");
        betPromptLabel.setVisible(true);
        userScoreLabel.setVisible(false);   //score boxes stay hidden until there are cards out
        dealerScoreLabel.setVisible(false);
        hitButton.setEnabled(false);
        standButton.setEnabled(false);
        updateBetButtons();
        panel.revalidate();
        panel.repaint();
    }

    //How many credits go back to the player when the hand ends
    private int payout(String result) {
        if (result.equals("blackjack")) {
            return this.bet + (this.bet * 3) / 2;   //3 to 2, so a $10 bet gets $25 back
        } else if (result.equals("win")) {
            return this.bet * 2;   //bet back plus the same amount on top
        } else if (result.equals("tie")) {
            return this.bet;   //just the bet back
        } else {
            return 0;
        }
    }

    //Runs when the current player's turn is over. Switches to the next player the same way slots and roulette do
    private void finishTurn() {
        gameSession.switchCurrentPlayer();
        startBetting();   //after the switch so the chips match the new player's credits
        if (gameSession.checkIfGameFinished()) {   //everyone's done, so show the results
            frame.showScreen("RESULTS");
        } else {
            frame.showScreen("LOBBY");
        }
        header.refresh();
    }

}