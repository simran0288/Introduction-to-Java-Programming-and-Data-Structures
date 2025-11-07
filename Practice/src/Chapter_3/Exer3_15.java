import java.util.Scanner;

public class Exer3_15 {
    public static void main(String[] args) {
        int lottery = (int) (Math.random() *1000);
        int lotteryDigit1 = lottery / 100;
        int remainder = lottery % 100;
        int lotteryDigit2 = remainder / 10;
        int lotteryDigit3 = remainder % 10;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a guess of 3-digit number");
        int guess = sc.nextInt();
        System.out.println("Lottery number is " + lottery);
        System.out.println(lotteryDigit1+" "+lotteryDigit2+" "+lotteryDigit3);
        int guessDigit1 = guess / 100;
        int remainderGuess = guess % 100;
        int guessDigit2 = remainderGuess / 10;
        int guessDigit3 = remainderGuess % 10;
        System.out.println(guessDigit1+" "+guessDigit2+" "+guessDigit3);
        boolean won = false;
        if (lottery == guess){
            won = true;
            System.out.println("Congratulation! You guessed the exact number. You" +
                    " have won $10,000.");}
        else if ( guessDigit1 == lotteryDigit1){
            if (guessDigit2 == lotteryDigit2){
                if (guessDigit3 == lotteryDigit3){
                    won = true;
                    System.out.println("Congratulation! You won $3,000.");
                }
            }
            else if (guessDigit2 == lotteryDigit3){
                if (guessDigit3 == lotteryDigit2){
                    won = true;
                    System.out.println("Congratulation! You won $3,000.");
                }
            }
        }
        else if (guessDigit1 == lotteryDigit2){
            if (guessDigit2 == lotteryDigit3){
                if (guessDigit3 == lotteryDigit1){
                    won = true;
                    System.out.println("Congratulation! You won $3,000.");
                }
            }
            else if (guessDigit2 == lotteryDigit1){
                if (guessDigit3 == lotteryDigit3){
                    won = true;
                    System.out.println("Congratulation! You won $3,000.");
                }
            }
        }
        else if (guessDigit1 == lotteryDigit3){
            if (guessDigit2 == lotteryDigit2){
                if (guessDigit3 == lotteryDigit1){
                    won = true;
                    System.out.println("Congratulation! You won $3,000.");
                }
            }
            else if (guessDigit2 == lotteryDigit1){
                if (guessDigit3 == lotteryDigit2){
                    won = true;
                    System.out.println("Congratulation! You won $3,000.");
                }
            }
        }
        if (!won && (guessDigit1 == lotteryDigit1 || guessDigit1 == lotteryDigit2 || guessDigit1 == lotteryDigit3
        || guessDigit2 == lotteryDigit2 || guessDigit2 == lotteryDigit3 || guessDigit2 == lotteryDigit1||
        guessDigit3 == lotteryDigit3 || guessDigit3 == lotteryDigit2 || guessDigit3 == lotteryDigit1)){
            won = true;
            System.out.println("Congratulation! You won $1,000.");
        }
        else if (!won)
            System.out.println("Bad luck");

    }
}
