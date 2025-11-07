package Chapter_9;

import java.util.Scanner;

public class Exer9_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter values of coefficients a, b and c: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        QuadraticEquation eq = new QuadraticEquation(a,b,c);
        if (eq.getDiscriminant() > 0){
            System.out.println("Two roots are: "+eq.getRoot1()+" "+eq.getRoot2());
        }
        else if (eq.getDiscriminant() == 0){
            System.out.println("The only root of the equation is "+eq.getRoot1());
        }
        else
            System.out.println("The equation has no roots.");
    }
}
class QuadraticEquation{
    private double a;
    private double b;
    private double c;
    QuadraticEquation(double a, double b, double c){
        this.a = a;
        this.b = b;
        this.c = c;
    }
    double getA(){
        return this.a;
    }
    double getB(){
        return this.b;
    }
    double getC(){
        return this.c;
    }
    double getDiscriminant(){
        return (this.b*this.b - 4 * this.a * this.c);
    }
    double getRoot1(){
        if (getDiscriminant() >= 0){
            return ((-1*this.b + Math.sqrt(getDiscriminant()))/(2.0*this.a));
        }
        return 0;
    }
    double getRoot2(){
        if (getDiscriminant() >= 0){
            return ((-1*this.b - Math.sqrt(getDiscriminant()))/(2.0*this.a));
        }
        return 0;
    }

}