package Chapter_12;

public class Exer12_5 {
    public static void main(String[] args) {
        try {
            // Example: Create a valid triangle
            Triangle triangle1 = new Triangle(3, 4, 5); // Valid triangle
            System.out.println("Perimeter: " + triangle1.getPerimeter());
            System.out.println("Area: " + triangle1.getArea());

            // Example: Try to create an invalid triangle
            Triangle triangle2 = new Triangle(1, 2, 3); // Invalid triangle, should throw exception
        } catch (IllegalTriangleException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

class GeometricObject{
    private String color = "white";
    private boolean filled;
    private java.util.Date dateCreated;

    public GeometricObject() {
        dateCreated = new java.util.Date();}

    public GeometricObject(String color, boolean filled) {
        dateCreated = new java.util.Date();
        this.color = color;
        this.filled = filled;}

    public String getColor() {
        return color;}

    public void setColor(String color) {
        this.color = color;}

    public boolean isFilled() {
        return filled;}

    public void setFilled(boolean filled) {
        this.filled = filled;}
    public java.util.Date getDateCreated() {
        return dateCreated;}

    public String toString() {
        return "created on " + dateCreated + "\ncolor: " + color +
                " and filled: " + filled;
    }
}
class Triangle extends GeometricObject {
    private double side1 = 1.0;
    private double side2 = 1.0;
    private double side3 = 1.0;
    public Triangle(){
        super();
    }
    public Triangle(double side1, double side2, double side3) throws IllegalTriangleException {
        super();
        if (side1 + side2 <= side3 || side2 + side3 <= side1 || side1 + side3 <= side2 ){
            throw new IllegalTriangleException("Invalid triangle.");
        }
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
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
    public double getArea(){
        double s = (side1 + side2 + side3)/2.0;

        double area = Math.sqrt(s * (s-side1) * (s-side2) * (s-side3));
        return area;
    }
    public double getPerimeter(){
        return (side1 + side2 + side3);
    }
    public String toString(){
        return "Triangle: side1 = " + side1 + " side2 = " + side2 + " side3 = " + side3;
    }
}

