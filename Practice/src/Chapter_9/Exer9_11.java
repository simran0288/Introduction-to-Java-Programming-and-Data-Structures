package Chapter_9;

import java.util.Scanner;

public class Exer9_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter values of a, b, c, d, e and f: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double d = sc.nextDouble();
        double e = sc.nextDouble();
        double f = sc.nextDouble();
        LinearEquation object1 = new LinearEquation(a, b, c, d, e, f);
        if (object1.isSolvable()){
            System.out.println("x = "+object1.getX());
            System.out.println("y = "+object1.getY());
        }
        else
            System.out.println("These equations has no solution. ");
    }
}
class LinearEquation{
    private double a;
    private double b;
    private double c;
    private double d;
    private double e;
    private double f;
    LinearEquation(double a, double b, double c, double d, double e, double f){
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }
    double getA(){
        return this.a;
    }
    double getB() {
        return this.b;
    }
    double getC(){
        return this.c;
    }
    double getD(){
        return this.d;
    }
    double getE(){
        return this.e;
    }
    double getF(){
        return this.f;
    }
    boolean isSolvable(){
        if (this.a * this.d - this.b * this.c == 0)
            return false;
        return true;
    }
    double getX(){
        return ((this.e * this.d - this.b * this.f) / (this.a * this.d - this.b * this.c));
    }

    double getY() {
        return ((this.a * this.f - this.e * this.c) / (this.a * this.d - this.b * this.c));
    }

}

