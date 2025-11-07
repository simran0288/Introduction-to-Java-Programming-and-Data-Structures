package Chapter_9;

public class Exer9_9 {
    public static void main(String[] args) {
        RegularPolygon object1 = new RegularPolygon();
        RegularPolygon object2 = new RegularPolygon(6,4);
        RegularPolygon object3 = new RegularPolygon(10,4,5.6,7.8);
        System.out.println("First polygon area and perimeter: "+object1.getArea()+" "+object1.getPerimeter());
        System.out.println("Second polygon area and perimeter: "+object2.getArea()+" "+object2.getPerimeter());
        System.out.println("Third polygon area and perimeter: "+object3.getArea()+" "+object3.getPerimeter());
    }
}
class RegularPolygon{
    private int n;
    private double side;
    private double x;
    private double y;
    RegularPolygon(){
        this.n = 3;
        this.side = 1;
        this.x = 0;
        this.y = 0;
    }
    RegularPolygon(int n, double side){
        this.n = n;
        this.side = side;
        this.x = 0;
        this.y = 0;
    }
    RegularPolygon(int n, double side, double x, double y){
        this.n = n;
        this.side = side;
        this.x = x;
        this.y = y;
    }
    int getNumberOfSides(){
        return this.n;
    }
    double getSideLength(){
        return this.side;
    }
    double getX(){
        return this.x;
    }
    double getY(){
        return this.y;
    }
    void setNumberOfSides(int n){
        this.n = n;
    }
    void setSideLength(double side){
        this.side = side;
    }
    void setX(double x){
        this.x = x;
    }
    void setY(double y){
        this.y = y;
    }
    double getPerimeter(){
        return (this.n * this.side);
    }
    double getArea(){
        return ((this.n * this.side * this.side)/(4.0 * Math.tan(Math.PI/this.n)));
    }
}
