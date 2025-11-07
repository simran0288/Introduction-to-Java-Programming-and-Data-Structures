package Chapter_7;
public class Exer7_24 {
    public static void main(String[] args) {
        int countSpade = 0;
        int countClub = 0;
        int countHeart = 0;
        int countDiamonds = 0;
        int numberOfPicks = 0;
        while (countHeart == 0 || countDiamonds == 0 || countSpade == 0 || countClub == 0) {
            int cardNum = 1 + (int) (Math.random() * 52);
            numberOfPicks += 1;
            String output = String.valueOf(cardNum);//getString(cardNum);
            if (cardNum <= 13 && countSpade == 0) {
                countSpade = 1;
                System.out.println(output + " of Spades.");
            } else if (cardNum <= 26 && countDiamonds == 0) {
                countDiamonds = 1;
                System.out.println(output + " of Diamonds.");
            } else if (cardNum <= 39 && countClub == 0) {
                countClub = 1;
                System.out.println(output + " of Clubs");
            } else if (cardNum <= 52 && countHeart == 0) {
                countHeart = 1;
                System.out.println(output + " of Hearts");
            }
        }
        System.out.println("Number of picks = " + numberOfPicks);
    }
}