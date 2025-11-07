package Chapter_13;

import java.util.Objects;

public class Exer13_10 {
    public static void main(String[] args) {

    }
}
class Rectangle3 extends GeometricObject implements Comparable<Rectangle3>{

    public double length;
    public double width;

    public Rectangle3(double l, double w){
        length = l;
        width = w;
    }

    @Override
    public int compareTo(Rectangle3 o) {
        if (this.getArea() > o.getArea()){
            return 1;
        }
        else if (this.getArea() == o.getArea()){
            return 0;
        }
        return -1;
    }

    @Override
    public double getArea() {
        return length * width;
    }

    @Override
    public double getPerimeter() {
        return 2 * (length + width);
    }

    @Override
    public boolean equals(Object o){
        Rectangle3 rect = (Rectangle3) o;
        if (o == null || !o.getClass().equals(this.getClass())){
            return false;
        }
        if (this.compareTo(rect) == 0)
            return true;
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(length, width);
    }
}
