package Chapter_13;

import java.util.Date;

public class Exer13_5 {

    public static void main(String[] args) {
        Circle2 c1 = new Circle2(5);
        Circle2 c2 = new Circle2(7);

        System.out.println("Larger circle: " + GeometricObject2.max(c1, c2));

        Rectangle2 r1 = new Rectangle2(4, 5);
        Rectangle2 r2 = new Rectangle2(6, 8);

        System.out.println("Larger rectangle: " + GeometricObject2.max(r1, r2));
    }
}

abstract class GeometricObject2 {
    private String color = "white";
    private boolean filled;
    private Date dateCreated;

    /** Construct a default geometric object */
    protected GeometricObject2() {
        dateCreated = new Date();
    }

    /** Construct a geometric object with color and filled value */
    protected GeometricObject2(String color, boolean filled) {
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

    public int compare(GeometricObject2 o1) {
        if (o1.getArea() < this.getArea()) {
            return 1;
        }
        else if (o1.getArea() == this.getArea()){
            return 0;
        }
        return -1;
    }

    public static GeometricObject2 max(GeometricObject2 o1, GeometricObject2 o2){
        if (o1.compare(o2) > 0){
            return o1;
        }
            return o2;
    }
}
class Circle2 extends GeometricObject2 {
    private double radius;

    public Circle2(double radius) {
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

class Rectangle2 extends GeometricObject2 {
    private double width;
    private double height;

    public Rectangle2(double width, double height) {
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
