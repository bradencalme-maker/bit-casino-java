package games.blackjack;
import player.GameSession;
import java.util.Arrays;
import java.util.Collections;


public class BJGame{
    Dealer dealer = new Dealer();

    private String[][] userHand = new String[10][4];


    public int[] startRound(DeckOfCards cards){
        int[] userDealerCardValue = new int[2];
        dealer.refreshDealerHand(getTwoCards(cards));
        String[][] twoCards = getTwoCards(cards);
        for(int i = 0; i < 4; i++){
            this.userHand[0][i] = twoCards[0][i];
            this.userHand[1][i] = twoCards[1][i];
        }

        userDealerCardValue[0] = getCardValue(this.userHand[0]) + getCardValue(this.userHand[1]);
        userDealerCardValue[1] = getCardValue(dealer.getDealersHand()[0]);  
        return userDealerCardValue;
    }

    public int userHit(DeckOfCards cards){
        addUserHand(cards.getTopCard());
        return getCardValueScore();
    }
    
    public int dealerHit(DeckOfCards cards){
        return dealer.hit(cards);
    }


    private int getCardValue(String[] hand){
        int cardValue; 
        if(hand[3] != null){
            cardValue = Integer.parseInt(hand[3]);
        }else{
            cardValue = 100;
        }
        
        return cardValue;
    }

    private String[][] getTwoCards(DeckOfCards cards){
        String[][] twoCards = new String[2][4];
        for(int i = 0; i < 2; i++){
            twoCards[i] = cards.getTopCard();
        }
        return twoCards;
    }

    public String[][] getUserHand(){
        int count = 0;                                                           
        while(count < this.userHand.length && this.userHand[count][0] != null){  
            count++;
        }
        return Arrays.copyOf(this.userHand, count);                              
    }

    public String[][] getDealerHand(){
        return this.dealer.getDealersHand();
    }

    private void addUserHand(String[] newCard){
        int idx = 0;
        while (this.userHand[idx][0] != null){
            idx++;
        }
        for(int i = 0; i < 4; i++){           
            this.userHand[idx][i] = newCard[i];
        }
    }

    private int getCardValueScore(){
        int score = 0;
        for(int i = 0; i < 10; i++){
            if(this.userHand[i][1] != null){            
                if(this.userHand[i][3] != null){
                    score += Integer.parseInt(this.userHand[i][3]);
                }else{
                    score += 100;                           
                }
            }
        }
        return score;
    }
    
    public int getDealerScore(){   
        return dealer.getCardValueScore();
    }
    

    
}