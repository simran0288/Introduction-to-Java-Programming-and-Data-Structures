package Chapter_11;
import java.util.ArrayList;
import Chapter_10.Circle2D;
import Chapter_10.MyDate;

public class Exer11_6 {
    public static void main(String[] args) {
        ArrayList<Object> list = new ArrayList<>();
        MyDate date = new MyDate();
        Circle2D circle = new Circle2D(2.3, 3.0, 1.0);
        String stri = new String("How are you?");
        list.add(date);
        list.add(circle);
        list.add(stri);
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
}
