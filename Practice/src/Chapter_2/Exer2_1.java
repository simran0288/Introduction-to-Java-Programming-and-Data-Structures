package Chapter_2;
import java.util.Scanner;
public class Exer2_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter temperature in degrees Celsius. ");
        double degreesInCelsius = sc.nextDouble();
        double fahrenheit = (9/5.0) * degreesInCelsius + 32;
        System.out.printf("Temperature in Fahrenheit = %.2f",fahrenheit);
    }
}
