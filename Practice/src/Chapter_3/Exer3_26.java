import java.util.Scanner;

public class Exer3_26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer:");
        int n = sc.nextInt();
        System.out.println("Is "+ n + " divisible by 5 and 6? " + (n % 5 == 0 && n % 6 == 0));
        System.out.println("Is "+ n + " divisible by 5 or 6? " + (n % 5 == 0 || n % 6 == 0));
        System.out.println("Is " + n + " divisible by 5 or 6, but not both? " +
                    (n % 5 == 0 ^ n % 6 == 0));
    }
}
