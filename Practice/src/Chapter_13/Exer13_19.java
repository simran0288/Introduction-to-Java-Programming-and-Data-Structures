package Chapter_13;

import java.math.BigInteger;
import java.util.Scanner;

public class Exer13_19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter  decimal number: ");
        double decimal = sc.nextDouble();
        String[] array = Double.toString(decimal).split("\\.");
        BigInteger denominator = BigInteger.valueOf((long) Math.pow(10, array[1].length()));
        String num = array[0]+array[1];
        BigInteger numerator = BigInteger.valueOf(Integer.parseInt(num));
        Rational2 r1 = new Rational2(numerator, denominator);
        System.out.println(r1);
    }
}
