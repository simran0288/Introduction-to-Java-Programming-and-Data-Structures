import java.util.Scanner;

public class Exer3_18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter weight of parcel in pounds: ");
        double weight = sc.nextDouble();
        double cost = 0;
        if (weight <= 0) {
            System.out.println("Invalid input.");
        }
        else if (weight <= 1) {
            cost = 3.5;
        }
        else if (weight <= 3) {
            cost = 5.5;
        }
        else if (weight <= 10) {
            cost = 8.5;
        }
        else if (weight <= 20) {
            cost = 10.5;
        }
        else if (weight > 20) {
            System.out.println("The package cannot be shipped.");
        }
        if (cost > 0 )
            System.out.println("The cost is " + cost);
    }
}
