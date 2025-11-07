package Chapter_9;

public class Exer9_1 {
    public static void main(String[] args) {
        Rectangle rec1 = new Rectangle();
        System.out.println("The area of the rectangle is :" + rec1.getArea());
        Rectangle rec2 = new Rectangle(2, 2);
        System.out.println("The area of the rectangle is :" + rec2.getArea());
        Rectangle rec3 = new Rectangle(5, 5);
        System.out.println("The area of the rectangle is :" + rec3.getArea());
        rec2.length = 5;
        System.out.println("The area of the rectangle is :" + rec2.getArea());
        rec1.setLength(6);
        System.out.println(rec1.getPerimeter());
    }
}

class Rectangle {
    double length;
    double width;

    public Rectangle() {
        length = 1;
        width = 1;
    }
    public Rectangle(double l, double w){
        length = l;
        width = w;
    }

    public void setLength(double l) {
        length = l;
    }

    public double getPerimeter() {
        return 2 * length * width;
    }

    public double getArea() {
        return length * width;
    }
}
