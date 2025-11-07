import java.util.Scanner;

public class Exer3_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number1 = (int) (System.currentTimeMillis() % 10);
        int number2 = (int) (System.currentTimeMillis() / 10 % 10);
        int number3 = (int) (System.currentTimeMillis() / 100 % 100);
        System.out.println("What is " + number1 + " + " + number2 + " + " + number3+"?");
        int userAnswer = input.nextInt();
        int answer = number1 + number2 + number3;
        if (userAnswer == answer) {
            System.out.println("You are correct!");
        }
        else {
            System.out.println("You are incorrect!");
            System.out.println(number1 + " + " + number2 + " + " + number3 + " = " + answer);}

    }
}
