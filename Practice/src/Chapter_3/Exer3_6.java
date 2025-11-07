import java.util.Scanner;

public class Exer3_6 {
    public static void main(String[] args) {
        final double KILOGRAMS_PER_POUND = 0.45359237;
        final double METERS_PER_INCH = 0.0254;
        final double INCHES_PER_FEET = 12;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter weight in pounds ");
        double weight = input.nextDouble();
        System.out.println("Enter feet: ");
        double feet = input.nextDouble();
        System.out.println("Enter inches: ");
        double inches = input.nextDouble();
        double heightInMeters = (feet * INCHES_PER_FEET + inches ) * METERS_PER_INCH;
        double weightInKilograms = weight * KILOGRAMS_PER_POUND;
        double bmi = weightInKilograms / Math.pow(heightInMeters, 2);
        System.out.println("BMI is " + bmi);
        if (bmi < 18.5)
            System.out.println("You are underweight");
        else if (bmi >= 18.5 && bmi < 25.0)
            System.out.println("You are normal");
        else if (bmi >= 25.0 && bmi < 30.0)
            System.out.println("You are overweight");
        else if (bmi >= 30.0)
            System.out.println("You are obese");
    }
}
