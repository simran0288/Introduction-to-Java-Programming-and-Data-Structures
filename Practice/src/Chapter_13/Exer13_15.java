package Chapter_13;

import java.math.BigInteger;
import java.util.Objects;
import java.util.Scanner;

public class Exer13_15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user to enter the first rational number
        System.out.print("Enter the first rational number (numerator denominator): ");
        BigInteger numerator1 = input.nextBigInteger();
        BigInteger denominator1 = input.nextBigInteger();
        Rational2 rational1 = new Rational2(numerator1, denominator1);

        // Prompt user to enter the second rational number
        System.out.print("Enter the second rational number (numerator denominator): ");
        BigInteger numerator2 = input.nextBigInteger();
        BigInteger denominator2 = input.nextBigInteger();
        Rational2 rational2 = new Rational2(numerator2, denominator2);

        // Display the two rational numbers
        System.out.println("First Rational Number: " + rational1);
        System.out.println("Second Rational Number: " + rational2);

        // Perform and display the results of the arithmetic operations
        System.out.println("Addition: " + rational1.add(rational2));
        System.out.println("Subtraction: " + rational1.subtract(rational2));
        System.out.println("Multiplication: " + rational1.multiply(rational2));
        System.out.println("Division: " + rational1.divide(rational2));
        System.out.println(rational2.doubleValue());

        // Close the scanner
        input.close();
    }
}
class Rational2 extends Number implements Comparable<Rational2> {
    private BigInteger numerator;
    private BigInteger denominator;

    // Default constructor
    public Rational2() {
        numerator = BigInteger.ZERO;
        denominator = BigInteger.ONE;
    }

    // Constructor with specified numerator and denominator
    public Rational2(BigInteger numerator, BigInteger denominator) {
        BigInteger gcd = gcd(numerator, denominator);
        this.numerator = ( denominator.compareTo(BigInteger.ZERO) > 0 ? BigInteger.valueOf(1) :
                BigInteger.valueOf(-1)).multiply(numerator.divide(gcd)) ;
        this.denominator = (denominator.abs().divide(gcd));
    }

    // Find GCD of two numbers
    private static BigInteger gcd(BigInteger n, BigInteger d) {
        BigInteger n1 = n.abs();
        BigInteger n2 = d.abs();
        BigInteger gcd = BigInteger.ONE;

        for (BigInteger k = BigInteger.ONE; k.compareTo(n1) <= 0 && k.compareTo(n2) <= 0; k = k.add(BigInteger.ONE)) {
            if (n1.remainder(k).equals(BigInteger.ZERO) && n2.remainder(k).equals(BigInteger.ZERO)) {
                gcd = k;
            }
        }
        return gcd;
    }

    // Return numerator
    public BigInteger getNumerator() {
        return numerator;
    }

    // Return denominator
    public BigInteger getDenominator() {
        return denominator;
    }

    public Rational2 add(Rational2 secondRational) {
        BigInteger n =  (numerator.multiply(secondRational.getDenominator()).add(denominator.multiply(secondRational.getNumerator())));
        BigInteger d = denominator.multiply(secondRational.getDenominator());
        return new Rational2(n, d);
    }

    public Rational2 subtract(Rational2 secondRational) {
        BigInteger n = numerator.multiply(secondRational.getDenominator()).subtract(denominator.multiply(secondRational.getNumerator()));
        BigInteger d = denominator.multiply(secondRational.getDenominator());
        return new Rational2(n, d);
    }

    public Rational2 multiply(Rational2 secondRational) {
        BigInteger n = numerator.multiply(secondRational.getNumerator());
        BigInteger d = denominator.multiply(secondRational.getDenominator());
        return new Rational2(n, d);
    }

    public Rational2 divide(Rational2 secondRational) {
        BigInteger n = numerator.multiply(secondRational.getDenominator());
        BigInteger d = denominator.multiply(secondRational.getNumerator());
        return new Rational2(n, d);
    }

    @Override
    public double doubleValue() {
        double numerator = getNumerator().doubleValue();
        double denominator = getDenominator().doubleValue();
        return numerator/denominator;
    }

    @Override
    public long longValue() {
        return (long) doubleValue();
    }

    @Override
    public int intValue() {
        return (int) doubleValue();
    }

    @Override
    public float floatValue() {
        return (float) doubleValue();
    }

    @Override
    public String toString() {
        if (Objects.equals(denominator, BigInteger.valueOf(1))){
            return numerator + "";
        } else {
            return numerator + "/" + denominator;
        }
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Rational2) {
            return Objects.equals(this.subtract((Rational2) other).getNumerator(), BigInteger.ZERO);
        }
        return false;
    }

    @Override
    public int compareTo(Rational2 o) {
        if (this.subtract(o).getNumerator().compareTo(BigInteger.ZERO) > 0) return 1;
        else if (this.subtract(o).getNumerator().compareTo(BigInteger.ZERO) < 0) return -1;
        else return 0;
    }
}

