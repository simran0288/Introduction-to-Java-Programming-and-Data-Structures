package Chapter_5;
import java.util.Scanner;

public class Exer5_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any positive integer: ");
        int num1 = sc.nextInt();
        System.out.println("Enter any positive integer: ");
        int num2 = sc.nextInt();
        int d = Math.min(num1, num2);
        int gcd = 0;
        while (gcd == 0){
            if (num1 % d == 0 && num2 % d == 0){
                gcd = d;
            }
            d--;
        }
        System.out.println("The greatest common divisor of "+num1+" and "+num2+" is: " + gcd);
    }
}
