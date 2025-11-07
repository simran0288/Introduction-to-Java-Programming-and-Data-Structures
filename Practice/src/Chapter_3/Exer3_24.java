import java.util.Scanner;

public class Exer3_24 {
    public static void main(String[] args) {
        int deck = (int) (Math.random() * 4);
        int card = (int) (Math.random() * 13);
        String deckName = "";
        switch (deck) {
            case 0:
                deckName = "Clubs";
                break;
            case 1:
                deckName = "Diamonds";
                break;
            case 2:
                deckName = "Hearts";
                break;
            case 3:
                deckName = "Spades";
                break;
        }
        String cardName = "";
        switch (card) {
            case 0:
                cardName = "Ace";
                break;
            case 1:
                cardName = "2";
                break;
            case 2:
                cardName = "3";
                break;
            case 3:
                cardName = "4";
                break;
            case 4:
                cardName = "5";
                break;
            case 5:
                cardName = "6";
                break;
            case 6:
                cardName = "7";
                break;
            case 7:
                cardName = "8";
                break;
            case 8:
                cardName = "9";
                break;
            case 9:
                cardName = "10";
                break;
            case 10:
                cardName = "Jack";
                break;
            case 11:
                cardName = "Queen";
                break;
            case 12:
                cardName = "King";
                break;
        }
        System.out.println("The card you picked is " + cardName + " of " + deckName);
    }
}
