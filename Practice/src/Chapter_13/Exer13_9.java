package Chapter_13;

import java.util.Objects;

public class Exer13_9 {
    public static void main(String[] args) {

    }
}
class Circle3 extends GeometricObject implements Comparable<Circle3>{
    double radius;

    public Circle3(double radius){
        this.radius = radius;
    }

    @Override
    public int compareTo(Circle3 o) {
        if (this.getArea() > o.getArea()){
            return 1;
        }
        else if (this.getArea() == o.getArea()){
            return 0;
        }
        return -1;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Circle3 circle = (Circle3) o;
        return Double.compare(radius, circle.radius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(radius);
    }

    @Override
    public double getArea(){
        return Math.PI * radius *radius;
    }

    @Override
    public double getPerimeter(){
        return 2 * Math.PI * radius;
    }
}
