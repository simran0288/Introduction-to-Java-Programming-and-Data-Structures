package Chapter_10;

public class Exer10_4 {
    public static void main(String[] args) {
        MyPoint obj1 = new MyPoint(0, 0);
        MyPoint obj2 = new MyPoint(10, 30.5);
        System.out.println("Distance = "+MyPoint.distance(obj1, obj2));
    }
}
class MyPoint{
    private double x;
    private double y;
    double getX(){
        return x;
    }
    double getY(){
        return y;
    }
    MyPoint(){
        x = 0;
        y = 0;
    }
    MyPoint(double x1, double y1){
        x = x1;
        y = y1;
    }
    double distance(MyPoint obj2){
        return Math.sqrt((obj2.getX() - x) * (obj2.getX() - x) + ((obj2.getY() - y) * (obj2.getY() - y)));
    }

    double distance(double x1, double y1){
        return Math.sqrt((x1 - x) * ( x1 - x) + (y1 - y) * (y1 - y));
    }

    static double distance(MyPoint obj1, MyPoint obj2){
        double x1 = obj1.getX();
        double y1 = obj1.getY();
        double x = obj2.getX();
        double y = obj2.getY();
        return Math.sqrt((x1 - x) * ( x1 - x) + (y1 - y) * (y1 - y));
    }

}
