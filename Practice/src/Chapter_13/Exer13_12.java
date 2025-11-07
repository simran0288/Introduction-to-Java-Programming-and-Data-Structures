package Chapter_13;

public class Exer13_12 {
    public static void main(String[] args) {
        GeometricObject[] array = new GeometricObject[4];
        array[0] = new Circle(5);
        array[1] = new Circle(4);
        array[2] = new Rectangle(2, 4);
        array[3] = new Rectangle(4, 5);
        System.out.println(sumArea(array));
    }

    public static double sumArea(GeometricObject[] a){
        double sum = 0;
        for (GeometricObject obj: a){
            sum += obj.getArea();
        }
        return sum;
    }
}
