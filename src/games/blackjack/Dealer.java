package games.blackjack;

import java.util.ArrayList;

public class Dealer{
    private String[][] hand = new String[10][4];

    public void refreshDealerHand(String[][] hand){
        for(int i = 0; i < 4; i++){
            this.hand[0][i] = hand[0][i];
            this.hand[1][i] = hand[1][i];

        }
        
    }

   public void addDealerHand(String[] newCard){
        int idx = 0;
        while (this.hand[idx][0] != null){
            idx++;
        }
        for(int i = 0; i < 4; i++){            
            this.hand[idx][i] = newCard[i];
        }
    }

    public String[][] getDealersHand(){
        ArrayList<ArrayList<String>> tmp = new ArrayList<>();
        int idx = 0;
        while(idx < this.hand.length && this.hand[idx][0] != null){
            ArrayList<String> row = new ArrayList<>();
            if(this.hand[idx] == null){
                break;
            }else{
                for(int i = 0; i < 4; i++){
                    row.add(this.hand[idx][i]);
                }
                idx++;
                tmp.add(row);
            }
        }
        String[][] arr = new String[tmp.size()][];
        for (int i = 0; i < tmp.size(); i++) {
            arr[i] = tmp.get(i).toArray(new String[0]);
        }
        return arr;
        
    }

    public int hit(DeckOfCards cards){
        addDealerHand(cards.getTopCard());
        return getCardValueScore();

    }

     public int getCardValueScore(){
        int score = 0;
        for(int i = 0; i < 10; i++){
            if(this.hand[i][1] != null){      
                if(this.hand[i][3] != null){
                    score += Integer.parseInt(this.hand[i][3]);
                }else{
                    score += 100;                         
                }
            }
        }
        return score;
    }
    




    
}