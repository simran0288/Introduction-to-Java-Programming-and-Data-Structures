package Chapter_9;
import java.util.GregorianCalendar;

public class Exer9_5 {
    public static void main(String[] args) {
        GregorianCalendar object1 = new GregorianCalendar();
        System.out.println(object1.get(GregorianCalendar.YEAR));
        System.out.println(object1.get(GregorianCalendar.MONTH));
        System.out.println(object1.get(GregorianCalendar.DAY_OF_MONTH)+1);
        object1.setTimeInMillis(1234567898765L);
        System.out.println(object1.get(GregorianCalendar.YEAR));
        System.out.println(object1.get(GregorianCalendar.MONTH)+1);
        System.out.println(object1.get(GregorianCalendar.DAY_OF_MONTH));
    }
}
