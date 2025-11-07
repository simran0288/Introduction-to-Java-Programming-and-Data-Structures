package Chapter_6;

import java.util.Scanner;

public class Exer6_5 {
    public static void main(String[] args) {
        System.out.println("Enter three numbers: ");
        Scanner input = new Scanner(System.in);
       double a = input.nextDouble();
       double b = input.nextDouble();
       double c = input.nextDouble();
        System.out.println("The numbers in increasing order are: ");
        displaySortedNumbers(a, b, c);

    }
    public static void displaySortedNumbers( double num1, double num2, double num3){
        if(num1 > num2 && num2 > num3){
            System.out.println(num3+" "+num2+" "+num1);
        }
        else if(num2 > num1 && num1 > num3){
            System.out.println(num3+" "+num1+" "+num2);

        }
        else if(num3 > num1 && num1 > num2){
            System.out.println(num2+" "+num1+" "+num3);
        }
        else if(num1 > num2 && num2 < num3){
            System.out.println(num2+" "+num3+" "+num1);
        }
        else if(num2 > num1 && num2 < num3){
            System.out.println(num1+" "+num2+" "+num3);
        }
        else if(num3 > num1 && num3 < num2){
            System.out.println(num1+" "+num3+" "+num2);
        }
    }
}
