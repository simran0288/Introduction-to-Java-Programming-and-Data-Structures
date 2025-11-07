package Chapter_6;

import java.util.Scanner;

public class Exer6_36 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of sides: ");
        int n = input.nextInt();
        System.out.println("Enter the side: ");
        double side = input.nextDouble();
        System.out.println("The area of polygon is :"+area(n,side));
    }
    public static double area(int n, double side){
        double area = n * side * side / ( 4 * Math.tan(Math.PI / n));
        return area;
    }
}
