package games.blackjack;
import java.util.Arrays;
import java.util.Collections;


public class DeckOfCards{

    private String[][] deck = new String[52][4];
    private int cardsLeft = 52;
    
    private void populateDeck(){
        String[] cardColor = {"Red", "Black"};
        String[] cardType = {"Diamond", "Hearts", "Spades", "Clubs"};
        String[] cardFace = {"Jack", "Queen", "King", "Default"};
        String[] cardNumber = {"2", "3", "4", "5", "6", "7", "8", "9", "10"};

        for(int i = 0; i < 26; i++){
            this.deck[i][0] = cardColor[0];     //set colors
            this.deck[26+i][0] = cardColor[1];
        }
        for(int i = 0; i < 13; i++){
            this.deck[i][1] = cardType[0];
            this.deck[13+i][1] = cardType[1];   //set the red suites
            this.deck[26+i][1] = cardType[2];
            this.deck[39+i][1] = cardType[3];
        }
        for(int i = 0; i < 25; i++){
            if(9 <= i && i <=11){
                this.deck[i][3] = cardNumber[8];
                this.deck[i][2] = cardFace[i-9];
                continue;
            }else if(i > 12){
                if(i > 21){
                    this.deck[i][2] = cardFace[i-22];
                    this.deck[i][3] = cardNumber[8];
                }else{
                    this.deck[i][3] = cardNumber[(i + 5) % 9];
                    this.deck[i][2] = cardFace[3];
                }
            }else if(i < 9){
                this.deck[i][3] = cardNumber[i % 9];
                this.deck[i][2] = cardFace[3];
            }else{
                continue;
            }
        }
        
        for(int i = 26; i < 51; i++){
            if(35 <= i && i <=37){
                this.deck[i][3] = cardNumber[8];
                this.deck[i][2] = cardFace[i-35];
                continue;
            }else if(i > 38){
                if(i > 47){
                    this.deck[i][2] = cardFace[i-48];
                    this.deck[i][3] = cardNumber[8];
                }else{
                    this.deck[i][3] = cardNumber[(i + 6) % 9];
                    this.deck[i][2] = cardFace[3];
                }
            }else if(i < 35){
                this.deck[i][3] = cardNumber[(i+1) % 9];
                this.deck[i][2] = cardFace[3];
            }else{
                continue;
            }
        }
        this.deck[12][2] = "Ace";
        this.deck[25][2] = "Ace";
        this.deck[38][2] = "Ace";
        this.deck[51][2] = "Ace";
    }

    private void printDeck(){ 
        for(int i = 0; i < 52; i++){
            for(int j = 0; j < 4; j++){
                System.out.print(this.deck[i][j] + ",");
            }
            System.out.println();
        }
    }

    public void shuffleDeck() {
        populateDeck();
        Collections.shuffle(Arrays.asList(this.deck));
    }

    public String[] getTopCard(){
        String[] card = new String[4];
        String idx = "";
        int id = 51;
        while (true){
            idx = this.deck[id][0];
            if(idx == null){
                id--;
            }else{
                for(int i = 0; i < 4; i++){
                    card[i] = this.deck[id][i];
;               }
                for(int i = 0; i < 4; i++){
                    this.deck[id][i] = null;
                }
                this.cardsLeft--;
                break;
            }
        }
        return card; //could be null
    }
    public int getCardAmount(){
        return this.cardsLeft;
    }




    //For testing
    public static void main(){
        DeckOfCards cards = new DeckOfCards();
        System.out.println("Here are the cards: ");
        cards.populateDeck();
        cards.printDeck();
        System.out.println("Here are the cards SHUFFLED: ");
        cards.shuffleDeck();
        cards.printDeck();

        System.out.print("Here is the top card: ");
        String[] card = cards.getTopCard();
        System.out.print("(");
        for(int i = 0; i < 4; i++){
            System.out.print(card[i] + ",");
        }
        System.out.println(")");
        System.out.println("Here is the deck now:");
        cards.printDeck();

        System.out.print("Here is the other top card: ");
        String[] card2 = cards.getTopCard();
        System.out.print("(");
        for(int i = 0; i < 4; i++){
            System.out.print(card2[i] + ",");
        }
        System.out.println(")");
        cards.printDeck();

    }
}