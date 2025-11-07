package Chapter_13;

import java.util.Scanner;

public class Exer13_17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user for two complex numbers
        System.out.print("Enter the first complex number (real and imaginary parts): ");
        double real1 = input.nextDouble();
        double imag1 = input.nextDouble();
        Complex c1 = new Complex(real1, imag1);

        System.out.print("Enter the second complex number (real and imaginary parts): ");
        double real2 = input.nextDouble();
        double imag2 = input.nextDouble();
        Complex c2 = new Complex(real2, imag2);

        // Perform and display the operations
        System.out.println(c1 + " + " + c2 + " = " + c1.add(c2));
        System.out.println(c1 + " - " + c2 + " = " + c1.subtract(c2));
        System.out.println(c1 + " * " + c2 + " = " + c1.multiply(c2));
        System.out.println(c1 + " / " + c2 + " = " + c1.divide(c2));
        System.out.println("|" + c1 + "| = " + c1.abs());

        // Compare the complex numbers
        System.out.println("Is " + c1 + " equal to " + c2 + "? " + (c1.compareTo(c2) == 0));
        System.out.println("Comparing the absolute values: " + c1 + " compared to " + c2 + " = " + c1.compareTo(c2));
    }
}
class Complex implements Cloneable,Comparable<Complex>{
    private double a;
    private double b;

    public Complex(double a, double b){
        this.a = a;
        this.b = b;
    }

    public Complex(double a){
        this.a = a;
        b = 0;
    }

    public Complex(){
        a = 0;
        b = 0;
    }
    public Complex clone(){
        try {
            return (Complex) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    @Override
    public int compareTo(Complex o) {
        if (this.abs() == o.abs()){
            return 0;
        }
        if (this.abs() > o.abs()){
            return 1;
        }
        return -1;
    }

    public double getRealPart() {
        return a;
    }

    public double getImaginaryPart() {
        return b;
    }

    public Complex add(Complex c2){
        double a2 = a + c2.getRealPart();
        double b2 = b + c2.getImaginaryPart();
        return new Complex(a2, b2);
    }
    public Complex subtract(Complex c2){
        double a2 = a - c2.getRealPart();
        double b2 = b - c2.getImaginaryPart();
        return new Complex(a2, b2);
    }
    public Complex multiply(Complex c2){
        double c = c2.getRealPart();
        double d = c2.getImaginaryPart();
        double a2 = a*c - b*d;
        double b2 = b*c + a*d;
        return new Complex(a2, b2);
    }

    public Complex divide(Complex c2){
        double c = c2.getRealPart();
        double d = c2.getImaginaryPart();
        double a2 = (a*c + b*d) / Math.pow(c2.abs(), 2);
        double b2 = (b*c - a*d) / Math.pow(c2.abs(), 2);
        return new Complex(a2, b2);
    }

    public double abs(){
        return Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
    }

    @Override
    public String toString(){
        if (b == 0)
            return Double.toString(a);
        return "("+a+" + "+b+"i)";
    }
}
