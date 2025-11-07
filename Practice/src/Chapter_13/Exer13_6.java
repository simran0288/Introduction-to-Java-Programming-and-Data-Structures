package Chapter_13;

public class Exer13_6 {
    public static void main(String[] args) {
        ComparableCircle circle1 = new ComparableCircle(5);
        ComparableCircle circle2 = new ComparableCircle(7);

        System.out.println("Larger Circle: " + (circle1.compareTo(circle2) > 0 ? circle1 : circle2));

        Rectangle rectangle = new Rectangle(4, 6);

        // Compare Circle with Rectangle (Note: They need to be compared based on area)
        int larger = circle2.compareTo(rectangle);
        String large = "";
        if (larger > 0){
            large = circle2.toString();
        }
        else
            large = rectangle.toString();
        System.out.println("Larger between Circle and Rectangle: " + large);
    }
}
class ComparableCircle extends Circle implements Comparable<GeometricObject>{

    public ComparableCircle(double radius) {
        super(radius);
    }

    public int compareTo(GeometricObject o) {
        if (this.getArea() > o.getArea()){
            return 1;
        }
        else if (this.getArea() == o.getArea()){
            return 0;
        }
        return -1;
    }
}
