package Chapter_13;

public class Exer13_14 {
    public static void main(String[] args) {
        Rational r1 = new Rational(3, 4); // Represents 3/4
        Rational r2 = new Rational(5, 6); // Represents 5/6

        // Perform operations
        Rational sum = r1.add(r2);
        Rational difference = r1.subtract(r2);
        Rational product = r1.multiply(r2);
        Rational quotient = r1.divide(r2);

        // Display the results
        System.out.println("r1: " + r1); // Should print 3/4
        System.out.println("r2: " + r2); // Should print 5/6
        System.out.println("Sum: " + sum); // Should print 38/24 (simplified to 19/12)
        System.out.println("Difference: " + difference); // Should print -2/24 (simplified to -1/12)
        System.out.println("Product: " + product); // Should print 15/24 (simplified to 5/8)
        System.out.println("Quotient: " + quotient); // Should print 18/20 (simplified to 9/10)

        // Compare two rationals
        System.out.println("Comparison: " + r1.compareTo(r2)); // Should output a comparison result (-1, 0, or 1)

        // Check for equality
        System.out.println("Are r1 and r2 equal? " + r1.equals(r2)); // Should print false since 3/4 != 5/6
    }
}
class Rational extends Number implements Comparable<Rational> {

    private long[] r = new long[2];


    // Default constructor
    public Rational() {
        r[0] = 0;
        r[1] = 1;
    }

    // Constructor with specified numerator and denominator
    public Rational(long numerator, long denominator) {
        long gcd = gcd(numerator, denominator);
        r[0] = (denominator > 0 ? 1 : -1) * numerator / gcd;
        r[1] = Math.abs(denominator) / gcd;
    }

    // Find GCD of two numbers
    private static long gcd(long n, long d) {
        long n1 = Math.abs(n);
        long n2 = Math.abs(d);
        int gcd = 1;

        for (int k = 1; k <= n1 && k <= n2; k++) {
            if (n1 % k == 0 && n2 % k == 0) {
                gcd = k;
            }
        }
        return gcd;
    }

    // Return numerator
    public long getNumerator() {
        return r[0];
    }

    // Return denominator
    public long getDenominator() {
        return r[1];
    }

    // Add a rational number to this rational
    public Rational add(Rational secondRational) {
        long n = r[0] * secondRational.getDenominator() + r[1] * secondRational.getNumerator();
        long d = r[1] * secondRational.getDenominator();
        return new Rational(n, d);
    }

    // Subtract a rational number from this rational
    public Rational subtract(Rational secondRational) {
        long n = r[0] * secondRational.getDenominator() - r[1] * secondRational.getNumerator();
        long d = r[1] * secondRational.getDenominator();
        return new Rational(n, d);
    }

    // Multiply a rational number by this rational
    public Rational multiply(Rational secondRational) {
        long n = r[0] * secondRational.getNumerator();
        long d = r[1] * secondRational.getDenominator();
        return new Rational(n, d);
    }

    // Divide a rational number by this rational
    public Rational divide(Rational secondRational) {
        long n = r[0] * secondRational.getDenominator();
        long d = r[1] * secondRational.getNumerator();
        return new Rational(n, d);
    }

    @Override
    public double doubleValue() {
        return r[0] * 1.0 / r[1];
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
        if (r[1] == 1) {
            return r[0] + "";
        } else {
            return r[0] + "/" + r[1];
        }
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Rational) {
            return this.subtract((Rational) other).getNumerator() == 0;
        }
        return false;
    }

    @Override
    public int compareTo(Rational o) {
        if (this.subtract(o).getNumerator() > 0) return 1;
        else if (this.subtract(o).getNumerator() < 0) return -1;
        else return 0;
    }
}
