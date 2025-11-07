package Chapter_6;

import java.util.Scanner;

public class Exer6_35 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the side of a pentagon: ");
        double side = input.nextDouble();
        System.out.println("The area of a pentagon is " + area(side));

    }
    public static double area(double side){
        double area = 5 * side * side / (4.0 * Math.tan(Math.PI / 5.0));
        return area;
    }
}
