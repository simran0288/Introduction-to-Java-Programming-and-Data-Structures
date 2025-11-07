package Chapter_11;


public class Exer11_1 {
    public static void main(String[] args) {
        Triangle triangle = new Triangle(3, 4, 2);
        triangle.setColor("grey");
        triangle.setFilled(true);
        System.out.println();
        System.out.println(triangle);
        System.out.println("Area: " + triangle.getArea());
        System.out.println("Perimeter: " + triangle.getPerimeter());
        System.out.println("Color: " + triangle.getColor());
        System.out.println("Filled: " + triangle.isFilled());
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
class Triangle extends GeometricObject{
    private double side1 = 1.0;
    private double side2 = 1.0;
    private double side3 = 1.0;
    public Triangle(){
        super();
    }
    public Triangle(int s1, int s2, int s3){
        super();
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
