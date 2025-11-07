package Chapter_2;

import java.util.Scanner;
public class Exer2_4 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter a value in pounds: ");
        float pounds = input.nextFloat();
        float kgs = (float) (pounds * 0.454);
        System.out.printf("%.2f pounds in kilograms = %.2f km", pounds, kgs);
    }
}
