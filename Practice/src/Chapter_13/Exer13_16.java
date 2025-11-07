package Chapter_13;


import java.math.BigInteger;

import static Chapter_13.Calculator.calculator;

public class Exer13_16 {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Invalid arguments");
            System.exit(1);
        }
        String[] array1 = args[0].split("/");
        int n1 = Integer.parseInt(array1[0]);
        int d1 = Integer.parseInt(array1[1]);
        BigInteger numer1 = BigInteger.valueOf(n1);
        BigInteger denom1 = BigInteger.valueOf(d1);
        char operand = args[1].charAt(0);
        String[] array2 = args[2].split("/");
        int n2 = Integer.parseInt(array2[0]);
        int d2 = Integer.parseInt(array2[1]);
        BigInteger numer2 = BigInteger.valueOf(n2);
        BigInteger denom2 = BigInteger.valueOf(d2);
        Rational2 r1 = new Rational2(numer1, denom1);
        Rational2 r2 = new Rational2(numer2, denom2);
        calculator(r1, r2, operand);
    }
}
class Calculator {

    public static void calculator(Rational2 r1, Rational2 r2, char operand){

        // The result of the operation
        Rational2 result = new Rational2();

        // Determine the operator
        switch (operand) {
            case '+':
                result = (r1.add(r2));
                break;
            case '−':  // Handle the minus symbol
                result = r1.subtract(r2);
                break;
            case '.':  // Handle multiplication (to avoid conflict with command line wildcard *)
                result = r1.multiply(r2);
                break;
            case '/':
                result = r1.divide(r2);
                break;
            default:
                System.out.println("Invalid operator");
                System.exit(1);
        }

        System.out.println(r1 + " " + operand + " " + r2 + " = " + result);
    }
}

