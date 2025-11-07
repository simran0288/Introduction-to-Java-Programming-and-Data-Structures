package Chapter_2;
import java.util.Scanner;

public class Exer2_10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the weight of water in kilograms: ");
        double weightKilograms = input.nextDouble();
        System.out.print("Please enter the initial temperature of water in Celsius: ");
        double initialTemperature = input.nextDouble();
        System.out.print("Please enter the final temperature of water in Celsius: ");
        double finalTemperature = input.nextDouble();
        double energy = weightKilograms * (finalTemperature - initialTemperature) * 4184;
        System.out.println("Energy needed in Joules " + energy);
    }
}
