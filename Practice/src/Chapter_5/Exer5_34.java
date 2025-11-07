package Chapter_5;
import java.util.Scanner;

public class Exer5_34 {
    public static void main(String[] args) {
        int userWon = 0;
        int computerWon = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number 0, 1, or 2 representing scissor, rock, and paper ");
        while (Math.abs(userWon - computerWon) < 3) {

            int computer = (int) (Math.random() * 3);
        String comP = "";
        switch (computer) {
            case 0: comP = "scissor"; break;
            case 1: comP = "rock"; break;
            case 2: comP = "paper"; break;
        }
        int user = sc.nextInt();
        if (user == 0 || user == 1 || user == 2) {
        String userIs = "";
        switch (user) {
            case 0: userIs = "scisoor"; break;
            case 1: userIs = "rock"; break;
            case 2: userIs = "paper"; break;
        }

            if (computer == user) {
                computerWon++;
                userWon++;
                System.out.println("Computer is " + comP + ". You are " + userIs + ". It is a draw");
            } else if (computer == 0 && user == 2){
                computerWon++;
                System.out.println("Computer is " + comP + ". You are " + userIs + ". Computer won.");}
            else if (computer == 1 && user == 2){
                userWon++;
                System.out.println("Computer is " + comP + ". You are " + userIs + ". You won.");}
            else if (user == 1 && computer == 2){
                computerWon++;
                System.out.println("Computer is " + comP + ". You are " + userIs + ". Computer won.");}
            else if (user == 1 && computer == 0){
                userWon++;
                System.out.println("Computer is " + comP + ". You are " + userIs + ". You won.");}
            else if (user == 0 && computer == 1){
                computerWon++;
                System.out.println("Computer is " + comP + ". You are " + userIs + ". Computer won.");}
            else if (user == 0 && computer == 2){
                userWon++;
                System.out.println("Computer is " + comP + ". You are " + userIs + ". You won.");}
        }
        else
        System.out.println("Invalid input!");}
        if (computerWon > userWon) {
            System.out.println("Computer won " + computerWon + " times. You won "+userWon+" times.");
        }
        else
            System.out.println("You won " + userWon + " times. Computer won " + computerWon + " times.");
    }
}
