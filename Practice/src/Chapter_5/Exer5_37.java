package Chapter_5;
import java.util.Scanner;

public class Exer5_37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a decimal number: ");
        int decimal = sc.nextInt();
        int remainder = decimal;
        int quotient = decimal;
        String binary = "";
        while (quotient != 0){
            quotient = decimal/2;//8421
            remainder = decimal % 2;//0000
            decimal = quotient;
            binary = remainder + binary;//000
        }
        System.out.println(binary);
    }
}
