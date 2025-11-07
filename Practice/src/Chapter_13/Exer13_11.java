package Chapter_13;

public class Exer13_11 {
    public static void main(String[] args) throws CloneNotSupportedException {
        Octagon myOct = new Octagon(5);
        System.out.println(myOct.getArea());
        System.out.println(myOct.getPerimeter());
        Octagon clone = myOct.clone();
        myOct.setSide(6);
        System.out.println(myOct.compareTo(clone));
    }
}
class Octagon extends GeometricObject implements Comparable<Octagon>, Cloneable{

    private double side;

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = side;
    }

    public Octagon(){
        side = 0;
    }

    public Octagon(double s){
        side = s;
    }

    @Override
    public double getArea() {
        return ( (2 + (4.0  / Math.sqrt(2)) ) * side * side);
    }

    @Override
    public double getPerimeter() {
        return 8 * side;
    }

    @Override
    public int compareTo(Octagon o) {
        if (this.getArea() > o.getArea())
            return 1;
        else if (this.getArea() == o.getArea()) {
            return 0;
        }
        return -1;
    }

    @Override
    public Octagon clone() throws CloneNotSupportedException{
        return (Octagon) super.clone();
    }
}
