package Chapter_10;

public class Exer10_12 {
    public static void main(String[] args) {
        Triangle2D t1 = new Triangle2D(new MyPoint(2.5, 2), new MyPoint(4.2, 3), new MyPoint(5, 3.5));
        System.out.println("Area and perimeter = "+t1.getArea()+" "+t1.getPerimeter());
        System.out.println(t1.contains(new MyPoint(3,3)));
        System.out.println(t1.contains(new Triangle2D(new MyPoint(2.9, 2), new MyPoint(4, 1), new MyPoint(1, 3.4))));
        System.out.println(t1 .overlaps(new Triangle2D(new MyPoint(2, 5.5), new MyPoint (4, -3), new  MyPoint(2, 6.5))));
    }
}
class Triangle2D{
    private MyPoint p1;
    private MyPoint p2;
    private MyPoint p3;

    MyPoint getP1(){
        return p1;
    }
    MyPoint getP2(){
        return p2;
    }
    MyPoint getP3(){
        return p3;
    }
    void setP1(MyPoint p){
        p1 = p;
    }
    void setP2(MyPoint p){
        p2 = p;
    }
    void setP3(MyPoint p){
        p3 = p;
    }
    Triangle2D(){
        p1 = new  MyPoint();
        p2 = new MyPoint(1,1);
        p3 = new MyPoint(2,5);
    }
    Triangle2D(MyPoint p1, MyPoint p2, MyPoint p3){
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }
    double getArea(){
        double x1 = p1.getX();
        double y1 = p1.getY();
        double x2 = p2.getX();
        double y2 = p2.getY();
        double x3 = p3.getX();
        double y3 = p3.getY();
        double side1 = Math.sqrt(Math.pow((x2-x1),2) + Math.pow((y2-y1), 2));
        double side2 = Math.sqrt(Math.pow((x3-x2),2) + Math.pow((y3-y2), 2));
        double side3 = Math.sqrt(Math.pow((x3-x1),2) + Math.pow((y3-y1),2));
        double s = (side1 + side2 + side3)/2.0;
        if (s * (s-side1) < 0 || (s-side2) < 0 || (s-side3) < 0)
            return 0;
        double area =  Math.sqrt(s * (s-side1) * (s-side2) * (s-side3));
        return area;
    }
    double getPerimeter(){
        double x1 = p1.getX();
        double y1 = p1.getY();
        double x2 = p2.getX();
        double y2 = p2.getY();
        double x3 = p3.getX();
        double y3 = p3.getY();
        double side1 = Math.sqrt(Math.pow((x2-x1),2) + Math.pow((y2-y1), 2));
        double side2 = Math.sqrt(Math.pow((x3-x2),2) + Math.pow((y3-y2), 2));
        double side3 = Math.sqrt(Math.pow((x3-x1),2) + Math.pow((y3-y1),2));
        double s = (side1 + side2 + side3)/2.0;
        if (s * (s-side1) < 0 || (s-side2) < 0 || (s-side3) < 0)
            return 0;
        return (side1 + side2 + side3);
    }

    boolean contains(MyPoint p){
        double area = getArea();
        Triangle2D obj1 = new Triangle2D(p, p1, p2);
        Triangle2D obj2 = new Triangle2D(p, p3, p2);
        Triangle2D obj3 = new Triangle2D(p, p3, p1);
        if (obj1.getArea() + obj2.getArea() + obj3.getArea() == area)
            return true;
        return false;
    }

    boolean contains(Triangle2D t){
        MyPoint p4 = t.getP1();
        MyPoint p5 = t.getP2();
        MyPoint p6 = t.getP3();
        return (contains(p4) && contains(p5) && contains(p6));
    }

    boolean overlaps(Triangle2D t){
        MyPoint p4 = t.getP1();
        MyPoint p5 = t.getP2();
        MyPoint p6 = t.getP3();
        return (contains(p4) || contains(p5) || contains(p6) || t.contains(p1) || t.contains(p2) || t.contains(p3));
    }

}
