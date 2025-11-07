package Chapter_2;
import java.util.Scanner;

public class Exer2_23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter driving distance: ");
        double drivingDistance = sc.nextDouble();
        System.out.println("Please enter fuel efficiency in miles per gallon: ");
        double fuelEfficiency = sc.nextDouble();
        System.out.println("Please enter the fuel price per gallon: ");
        double fuelPricePerGallon = sc.nextDouble();
        double costOfDriving = (drivingDistance / fuelEfficiency ) * fuelPricePerGallon;
        System.out.printf("The cost of driving is: %.2f" , costOfDriving);
    }
}
