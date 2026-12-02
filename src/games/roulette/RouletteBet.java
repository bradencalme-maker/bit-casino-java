package games.roulette;



public class RouletteBet {
    private int betAmount = 0;
    private int winAmount;
    private int numberPresent;
    private boolean oneToTwelve = false;
    private boolean thirteenToTwentyfour = false;
    private boolean twentyfiveToThirtysix = false;
    private boolean oneToEighteen = false;
    private boolean nineteenToThirtysix = false;
    private boolean even = false;
    private boolean odd = false;
    private boolean red = false;
    private boolean black = false;
    private boolean third = false;
    private boolean second = false;
    private boolean first = false;


    public void setNumberPresent(int nums){
        numberPresent = nums;
        winAmount = 36 * betAmount;
    }

    public int getNumberPresent(){
        return numberPresent;
    }

    public void setBet(int bet){
        betAmount = bet;
    }
    
    public int getBet(){
        return betAmount;
    }

    public int getWinAmount(){
        return winAmount;
    }

    public void setWinAmount(int num){
        winAmount = num;
    }
  
    public void setRed(boolean answer){
        red = answer;
        winAmount = 2 * betAmount;
    }

    public boolean getRed(){
        return red;
    }

    public void setBlack(boolean answer){
        black = answer;
        winAmount = 2 * betAmount;
    }

    public boolean getBlack(){
        return black;
    }

    public void setOneToTwelve(boolean answer){
        oneToTwelve = answer;
        winAmount = 3 * betAmount;
    }

    public boolean getOneToTwelve(){
        return oneToTwelve;
    }

    public void setThirteenToTwentyfour(boolean answer){
        thirteenToTwentyfour = answer;
        winAmount = 3 * betAmount;
    }
    
    public boolean getThirteenToTwentyfour(){
        return thirteenToTwentyfour;
    }

    public void setTwentyfiveToThirtysix(boolean answer){
        twentyfiveToThirtysix = answer;
        winAmount = 3 * betAmount;
    }

    public boolean getTwentyfiveToThirtysix(){
        return twentyfiveToThirtysix;
    }

    public void setOneToEighteen(boolean answer){
        oneToEighteen = answer;
        winAmount = 2 * betAmount;
    }

    public boolean getOneToEighteen(){
        return oneToEighteen;
    }

    public void setEven(boolean answer){
        even = answer;
        winAmount = 2 * betAmount;
    }

    public boolean getEven(){
        return even;
    }

    public void setOdd(boolean answer){
        odd = answer;
        winAmount = 2 * betAmount;
    }

    public boolean getOdd(){
        return odd;
    }

    public void setNineteenToThirtysix(boolean answer){
        nineteenToThirtysix = answer;
        winAmount = 2 * betAmount;
    }

    public boolean getNineteenToThirtysix(){
        return nineteenToThirtysix;
    }

    public void setThird(boolean answer){
        third = answer;
        winAmount = 3 * betAmount;
    }

    public boolean getThird(){
        return third;
    }

    public void setSecond(boolean answer){
        second = answer;
        winAmount = 3 * betAmount;
    }

    public boolean getSecond(){
        return second;
    }

    public void setFirst(boolean answer){
        first = answer;
        winAmount = 3 * betAmount;
    }

    public boolean getFirst(){
        return first;
    }

}
