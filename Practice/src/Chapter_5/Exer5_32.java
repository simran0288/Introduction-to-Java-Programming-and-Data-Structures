package Chapter_5;
import java.util.Scanner;

public class Exer5_32 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int lottery1 = (int) (Math.random()*10);
        System.out.println(lottery1);
        int lottery2 = (int) (Math.random()*10);
        System.out.println(lottery2);
        while(lottery1 == lottery2){
            lottery1 = (int) (Math.random()*10);
        }
        System.out.println(lottery1+" "+lottery2);
        System.out.println("Enter your guess of digits for the lottery");
        String guess = input.nextLine();
        char guessChar1 = guess.charAt(0);
        char guessChar2 = guess.charAt(1);
        int guess1 = Character.getNumericValue(guessChar1);
        int guess2 = Character.getNumericValue(guessChar2);
        if (guess1==lottery1 && guess2==lottery2) {
            System.out.println("Exact match: you win $10,000");
        }
        else if(guess1==lottery2 && guess2==lottery1){
            System.out.println("Match all digits: you win $3,000");
        }
        else if (guess1 == lottery1 || guess2 == lottery2 || guess1==lottery2 || guess2==lottery1){
            System.out.println("Match one digit: you win $1,000");
        }
        else
            System.out.println("Sorry, no match");
    }
}
