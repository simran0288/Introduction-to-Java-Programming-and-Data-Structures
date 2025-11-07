package Chapter_5;
import java.util.Scanner;

public class Exer5_45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 10 numbers: ");
        double sum = 0.0;
        double deviationSum = 0.0;
        for (int i = 1; i <= 10; i++) {
            double number = sc.nextDouble();
            sum += number;
            deviationSum += Math.pow(number, 2);
        }
        double mean = sum / 10;
        double deviation = Math.sqrt((deviationSum - Math.pow(sum, 2)/10)/9);
        System.out.println("The mean is " + mean);
        System.out.println("The deviation is " + deviation);

    }
}
