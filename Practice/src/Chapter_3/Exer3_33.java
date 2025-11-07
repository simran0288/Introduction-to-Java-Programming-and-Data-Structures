import java.util.Scanner;

public class Exer3_33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter weight and price for package 1: ");
        double weight1 = sc.nextDouble();
        double price1 = sc.nextDouble();
        System.out.println("Enter weight and price for package 2: ");
        double weight2 = sc.nextDouble();
        double price2 = sc.nextDouble();
        double p1 = price1 / weight1;
        double p2 = price2 / weight2;
        if (p1 > p2) {
            System.out.println("Package 2 has better price.");
        }
        else if (p1 < p2) {
            System.out.println("Package 1 has better price.");
        }
        else {
            System.out.println("Package 1 has the same price as package 2.");
        }
    }
}
