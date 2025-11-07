import java.util.Scanner;

public class Exer3_14 {
    public static void main(String[] args) {
        int number = (int) (Math.random() * 2);
        String actual = "";
        if (number == 1) {
            actual = "Heads";
        }
        else if (number == 0) {
            actual = "Tails";
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your guess if it is \"Heads\" or \"Tails\".");
        String guess = sc.nextLine();
        if (guess.equalsIgnoreCase(actual))
            System.out.println("You guessed correctly.");
        else
            System.out.println("Your guess is not correct. Actual is: " + actual);

    }
}
