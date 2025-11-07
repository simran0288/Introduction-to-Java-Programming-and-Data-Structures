package Chapter_13;

public class Exer13_7 {
    public static void main(String[] args) {
        Square square = new Square(5);  // Creating a Square with side 5
        square.howToColor();            // Calling the howToColor method
        System.out.println("Area: " + square.getArea());         // Prints Area
        System.out.println("Perimeter: " + square.getPerimeter()); // Prints Perimeter
    }
}
interface Colorable{
    public void howToColor();
}

class Square extends GeometricObject implements Colorable{

    private double side;

    public Square(){
        side = 0;
    }

    @Override
    public double getArea() {
        return side * side;
    }

    @Override
    public double getPerimeter() {
        return 4 * side;
    }

    public Square(double s){
        super();
        side = s;
    }

    @Override
    public void howToColor() {
        System.out.println("Color all four sides.");
    }

    public double getSide() {
        return side;
    }

    public void setSide(double s){
        side = s;
    }
}
