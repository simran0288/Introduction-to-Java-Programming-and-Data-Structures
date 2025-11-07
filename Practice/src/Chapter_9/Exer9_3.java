package Chapter_9;

import java.util.Date;

public class Exer9_3 {
    public static void main(String[] args) {
        Date object1 = new Date();
        System.out.println(object1.toString());
        object1.setTime(10000);
        System.out.println(object1.toString());
        object1.setTime(100000);
        System.out.println(object1.toString());
        object1.setTime(1000000);
        System.out.println(object1.toString());
        object1.setTime(10000000);
        System.out.println(object1.toString());
        object1.setTime(100000000);
        System.out.println(object1.toString());
        object1.setTime(1000000000);
        System.out.println(object1.toString());
        object1.setTime(10000000000L);
        System.out.println(object1.toString());
        object1.setTime(100000000000L);
        System.out.println(object1.toString());
        object1.setTime(1000000000000L);
        System.out.println(object1.toString());
        object1.setTime(10000000000000L);
        System.out.println(object1.toString());
    }
}
