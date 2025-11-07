package Chapter_2;

import java.util.Scanner;

public class Exer2_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a value in feet: ");
        double feet = sc.nextDouble();
        double metres = feet * 0.305;
        System.out.printf("%.2f feet in metres is %.2f metres", feet , metres);
    }
}
