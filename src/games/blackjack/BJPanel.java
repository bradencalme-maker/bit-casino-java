package games.blackjack;
import javax.swing.*;
import java.awt.*;

public class BJPanel{
    JFrame frame = new JFrame("BlackJack Panel");
    JPanel panel = new JPanel(null);
    JPanel wrapper = new JPanel(new GridBagLayout()); 
    private final double S = 3.0;
    public void main(){
       
        
        setWindow();
        playRound();
    }

    public Boolean playRound(){
        DeckOfCards cards = new DeckOfCards();
        cards.shuffleDeck();
        BJGame game = new BJGame();
        int[] userDealersNumbers = game.startRound(cards);
        showCards(game.getUserHand(), game.getDealerHand());
        //time.sleep() typa function

        if(userDealersNumbers[0] == 21){
            //Do stuff if user gets 21
        }

        
        return true;
    }

    public void setWindow(){
        frame.setSize(1500, 1000);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        panel.setPreferredSize(new Dimension(s(225), s(296)));
        panel.setBackground(new Color(30, 100, 50));   // green felt, so you can see where the table is

        wrapper.add(panel);

        frame.setContentPane(wrapper);
        frame.pack();
        frame.setVisible(true);
    }

    public void showCards(String[][] userCards, String[][] dealerCards){    
        String userCardPng = formStringPng(userCards[0]);
        String userCard2Png = formStringPng(userCards[1]);
        String dealerCardPng = formStringPng(dealerCards[0]);
        JLabel[] cardLabels = new JLabel[4];

        ImageIcon userCard = new ImageIcon("blackjack_assets/" + userCardPng);
        ImageIcon userCard2 = new ImageIcon("blackjack_assets/" + userCard2Png);
        ImageIcon dealerCard = new ImageIcon("blackjack_assets/" + dealerCardPng);
        ImageIcon backOfCard = new ImageIcon("blackjack_assets/card_back.png");
        
        Image backOfCardScale = backOfCard.getImage().getScaledInstance(s(30), s(40), Image.SCALE_SMOOTH);  
        Image userCardScale = userCard.getImage().getScaledInstance(s(31), s(42), Image.SCALE_SMOOTH);       
        Image userCardScale2 = userCard2.getImage().getScaledInstance(s(31), s(42), Image.SCALE_SMOOTH);    
        Image dealerCardScale = dealerCard.getImage().getScaledInstance(s(30), s(40), Image.SCALE_SMOOTH);  
        cardLabels[0] = new JLabel(new ImageIcon(userCardScale));     
        cardLabels[1] = new JLabel(new ImageIcon(userCardScale2));    
        cardLabels[2] = new JLabel(new ImageIcon(dealerCardScale));   
        cardLabels[3] = new JLabel(new ImageIcon(backOfCardScale));   


        cardLabels[0].setBounds(s(102), s(185), s(31), s(42)); 
        cardLabels[1].setBounds(s(89), s(182), s(31), s(42));  
        cardLabels[2].setBounds(s(110), s(30), s(30), s(40));  
        cardLabels[3].setBounds(s(97), s(30), s(30), s(40));   

        for(int i = 0; i < 4; i++){
            panel.add(cardLabels[i]);
        }
        panel.revalidate(); 
        panel.repaint();    

    }

    public String formStringPng(String[] card){
        String[] stuff = new String[2]; //num or Card, suit
        if(card[3] == "10"){
            if(card[2] == "Default"){
                stuff[0] = "10";
            }else{
                stuff[0] = card[2].substring(0,1);
            }
              stuff[1] = card[1].toLowerCase();
        }else if(card[3] != null){
            stuff[0] = card[3];
            stuff[1] = card[1].toLowerCase();
        }else{
            stuff[0] = "A";
            stuff[1] = card[1].toLowerCase();
        }
        // System.out.println(stuff[0]);
        // System.out.println(stuff[1]);

        String formedString = stuff[0] + "_of_" + stuff[1] + ".png";
        System.out.println(formedString);
        return formedString;

    }
    private int s(int v) {     
    return (int)(v * S);
}

}
