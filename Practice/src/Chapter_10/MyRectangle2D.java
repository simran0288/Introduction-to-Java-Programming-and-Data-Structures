package Chapter_10;

class Exer10_13 {
    public static void main(String[] args) {
        MyRectangle2D r1 = new MyRectangle2D(2, 2, 5.5, 4.9);
        System.out.println("Area and perimeter = "+r1.getArea()+" "+r1.getPerimeter());
        System.out.println(r1.contains(3, 3));
        System.out.println(r1.contains(new MyRectangle2D(4, 5, 10.5, 3.2)));
        System.out.println(r1.notOverlaps(new MyRectangle2D(3, 5, 2.3, 5.4)));
    }
}
public class MyRectangle2D{
    private double x;
    private double y;
    private double width;
    private double height;

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    MyRectangle2D(){
        x = 0;
        y = 0;
        width = 1;
        height = 1;
    }
    MyRectangle2D(double x1, double y1, double w1, double h1){
        x = x1;
        y = y1;
        width = w1;
        height = h1;
    }
    double getArea(){
        return height * width;
    }
    double getPerimeter(){
        return 2 * (width + height);
    }


    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    void setX(double x1){
        x = x1;
    }
    void setY(double y1){
        y = y1;
    }


    boolean contains(double x, double y){
        double rightMostX = this.x + width/2.0;
        double leftMostX = this.x - width/2.0;
        double topMostY = this.y + height/2.0;
        double bottomMostY = this.y - height/2.0;
        return (x < rightMostX && x > leftMostX && y < topMostY && y > bottomMostY);
    }
    boolean contains(MyRectangle2D rect){
        double rightMostX = this.x + width/2.0;
        double leftMostX = this.x - width/2.0;
        double topMostY = this.y + height/2.0;
        double bottomMostY = this.y - height/2.0;
        double innerX = rect.getX();
        double innerY = rect.getY();
        double innerWidth = rect.getWidth()/2.0;
        double innerHeight = rect.getHeight()/2.0;
        double innerRightMostX = innerX + innerWidth;
        double innerLeftMostX = innerX - innerWidth;
        double innerTopMostY = innerY + innerHeight;
        double innerBottomMostY = innerY - innerHeight;
        return (innerRightMostX < rightMostX && innerLeftMostX > leftMostX && innerTopMostY < topMostY && innerBottomMostY > bottomMostY);
    }

    boolean notOverlaps(MyRectangle2D rect){
        double rightMostX = this.x + width/2.0;
        double leftMostX = this.x - width/2.0;
        double topMostY = this.y + height/2.0;
        double bottomMostY = this.y - height/2.0;
        double innerX = rect.getX();
        double innerY = rect.getY();
        double innerWidth = rect.getWidth()/2.0;
        double innerHeight = rect.getHeight()/2.0;
        double innerRightMostX = innerX + innerWidth;
        double innerLeftMostX = innerX - innerWidth;
        double innerTopMostY = innerY + innerHeight;
        double innerBottomMostY = innerY - innerHeight;
        return ((innerRightMostX < rightMostX || innerLeftMostX > leftMostX) && (innerTopMostY < topMostY || innerBottomMostY > bottomMostY));
    }
}