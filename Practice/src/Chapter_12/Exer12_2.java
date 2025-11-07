package Chapter_12;

import java.util.Scanner;

public class Exer12_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        String num1 = sc.next();
        while (!isNumeric(num1)) {
            System.out.println("Invalid input " + num1);
            System.out.println("Enter first number: ");
            num1 = sc.next();
        }
        System.out.println("Enter second number: ");
        String num2 = sc.next();
        while (!isNumeric(num2)) {
            System.out.println("Invalid input " + num2);
            System.out.println("Enter second number: ");
            num2 = sc.next();
        }
        int result = Integer.parseInt(num1) + Integer.parseInt(num2);
        System.out.println(num1+" + "+num2+" = "+result);
    }

    public static boolean isNumeric(String num){
        try {
            Integer.parseInt(num);
            return true; // Valid integer
        } catch (NumberFormatException e) {
            return false; // Invalid integer
        }
    }
}
