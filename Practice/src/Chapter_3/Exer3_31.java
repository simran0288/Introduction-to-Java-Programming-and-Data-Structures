import java.util.Scanner;

public class Exer3_31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the exchange rate from currency in U.S. dollars to Chinese RMB. ");
        double rate = sc.nextDouble();
        System.out.println("Enter 0 to convert from U.S. dollars to Chinese RMB and 1 to convert from Chinese RMB to U.S. dollars.");
        int exchange = sc.nextInt();
        System.out.println("Enter the amount in U.S. dollars or Chinese RMB to convert it to Chinese RMB or U.S. dollars, respectively. ");
        double amount = sc.nextDouble();
        double dollars;
        if (exchange == 0) {
            dollars = amount * rate;
            System.out.println("$" + amount + " = " + dollars + "yuan");

        }
        else if (exchange == 1) {
            dollars = amount / rate;
            System.out.println("yuan" + amount + " = $"+ dollars);
        }
        else {
            System.out.println("Incorrect input");
        }
    }
}
