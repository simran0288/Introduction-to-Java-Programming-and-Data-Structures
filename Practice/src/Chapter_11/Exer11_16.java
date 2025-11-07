package Chapter_11;
import java.util.ArrayList;
import java.util.Scanner;

public class Exer11_16 {
    public static void main(String[] args) {
        int number1 = (int)(Math.random() * 10);
        int number2 = (int)(Math.random() * 10);

        Scanner input = new Scanner(System.in);

        System.out.print("What is " + number1 + " + " + number2 + "? ");
        int answer = input.nextInt();

        ArrayList<Integer> answers = new ArrayList<>();
        //answers.add(answer);
        while (number1 + number2 != answer) {
            if (!answers.contains(answer)) {
                System.out.print("Wrong answer. Try again. What is " + number1 + " + " + number2 + "? ");
                answers.add(answer);
            }
            else
                System.out.println("You already entered "+answer +" Try again. What is " + number1 + " + " + number2 + "?");
            answer = input.nextInt();
        }
        System.out.println("You got it!");
    }
}
