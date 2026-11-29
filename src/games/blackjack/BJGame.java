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
        userHand = getTwoCards(cards);
        
        userDealerCardValue[0] = getCardValue(this.userHand[0]) + getCardValue(this.userHand[1]);
        userDealerCardValue[1] = getCardValue(dealer.getDealersHand()[0]) + getCardValue(dealer.getDealersHand()[0]);
        //Value will be over 100 if atleast one value is an ace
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
        return this.userHand;
    }

    public String[][] getDealerHand(){
        return this.dealer.getDealersHand();
    }

    public void addUserHand(String[] newCard){
        int idx = 0;
        while (this.userHand[idx][0] != null){
            if(this.userHand[idx][0] == null){
                for(int i = 0; i < 4; i++){
                    this.userHand[idx][i] = newCard[i];
                }
            }else{
                idx++;
            }
        }
    }

    private int getCardValueScore(){
        int score = 0;
        for(int i = 0; i < 10; i++){
            if(this.userHand[i][3] != null){
                try{
                    score += Integer.parseInt(userHand[i][3]);
                }catch(NumberFormatException e){
                    score += 100;
                }
            }
        }
        return score;
    }

    
    

    
}