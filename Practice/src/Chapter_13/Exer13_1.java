package Chapter_13;

import java.util.Date;
import java.util.Scanner;

public class Exer13_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three sides of triangle: ");
        double s1 = sc.nextDouble();
        double s2 = sc.nextDouble();
        double s3 = sc.nextDouble();
        System.out.println("Enter the color of triangle: ");
        String color = sc.next();
        System.out.println("Is the triangle filled? Enter yes or no ");
        String fill = sc.next();
        boolean filled = false;
        if (fill.equalsIgnoreCase("yes")){
            filled = true;
        }
        Triangle triangle = new Triangle(s1, s2, s3, color, filled);
        System.out.println("Area = "+triangle.getArea());
        System.out.println("Perimeter = "+triangle.getPerimeter());
        System.out.println("Color = "+triangle.getColor());
        System.out.println("Filled = "+triangle.isFilled());
    }
}

abstract class GeometricObject {
    private String color = "white";
    private boolean filled;
    private Date dateCreated;

    /** Construct a default geometric object */
    protected GeometricObject() {
        dateCreated = new Date();
    }

    /** Construct a geometric object with color and filled value */
    protected GeometricObject(String color, boolean filled) {
        dateCreated = new Date();
        this.color = color;
        this.filled = filled;
    }

    /** Return color */
    public String getColor() {
        return color;
    }

    /** Set a new color */
    public void setColor(String color) {
        this.color = color;
    }

    /** Return filled. Since filled is boolean, the getter method is named isFilled */
    public boolean isFilled() {
        return filled;
    }

    /** Set a new filled */
    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    /** Get dateCreated */
    public Date getDateCreated() {
        return dateCreated;
    }

    @Override
    public String toString() {
        return "Created on " + dateCreated + "\nColor: " + color + " and filled: " + filled;
    }

    /** Abstract method getArea */
    public abstract double getArea();

    /** Abstract method getPerimeter */
    public abstract double getPerimeter();
}

class Triangle extends GeometricObject{
    private double side1;
    private double side2;
    private double side3;

    protected Triangle(){
        super();
        side1 = 1.0;
        side2 = 1.0;
        side3 = 1.0;
    }

    protected Triangle(double s1, double s2, double s3, String color, boolean filled){
        super(color, filled);
        side1 = s1;
        side2 = s2;
        side3 = s3;
    }

    public double getSide1(){
        return side1;
    }
    public double getSide2(){
        return side2;
    }
    public double getSide3(){
        return side3;
    }
    public void setSide1(double s1){
        side1 = s1;
    }

    public void setSide2(double s2){
        side2 = s2;
    }
    public void setSide3(double s3){
        side3 = s3;
    }
    @Override
    public double getArea(){
        double s = (side1 + side2 + side3) / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));    }

    /** Abstract method getPerimeter */
    @Override
    public double getPerimeter(){
        return side1 + side3 + side2;
    }
}
class Rectangle extends GeometricObject {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return "Rectangle with width " + width + " and height " + height;
    }
}
class Circle extends GeometricObject {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle with radius " + radius;
    }
}
