package Chapter_13;

import java.math.BigInteger;
import java.util.Scanner;

public class Exer13_21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter integer values for a, b, c: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        BigInteger n1 = BigInteger.valueOf(-1 * b);
        BigInteger d1 = BigInteger.valueOf(2 * a);
        BigInteger n2 = BigInteger.valueOf( (4 * a * c - b * b));
        BigInteger d2 = BigInteger.valueOf(4 * a);
        Rational2 r1 = new Rational2(n1, d1);
        Rational2 r2 = new Rational2(n2, d2);
        System.out.println("h is "+r1+" k is "+r2);
    }
}
