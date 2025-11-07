package Chapter_10;

import java.util.Date;
import java.util.GregorianCalendar;

class Exer10_14 {
    public static void main(String[] args) {
        MyDate obj1 = new MyDate();
        MyDate obj2 = new MyDate(561555550000L);
        System.out.println(obj1.getDay()+" "+ obj1.getMonth()+" "+ obj1.getYear());
        System.out.println(obj2.getDay()+" "+ obj2.getMonth()+" "+ obj2.getYear());
    }
}
public class MyDate{
    private int year;
    private int month;
    private int day;

    public MyDate(){
        GregorianCalendar obj1 = new GregorianCalendar();
        year = obj1.get(GregorianCalendar.YEAR);
        month = obj1.get(GregorianCalendar.MONTH);
        day = obj1.get(GregorianCalendar.DAY_OF_MONTH);
    }
    MyDate(long elapsedTime){
        setDate(elapsedTime);
    }
    MyDate(int day1, int month1, int year1){
        day = day1;
        month = month1;
        year = year1;
    }
    int getYear(){
        return year;
    }
    int getMonth(){
        return month;
    }
    int getDay(){
        return day;
    }
    void setDate(long elapsedTime){
        GregorianCalendar obj1 = new GregorianCalendar();
        obj1.setTimeInMillis(elapsedTime);
        year = obj1.get(GregorianCalendar.YEAR);
        month = obj1.get(GregorianCalendar.MONTH);
        day = obj1.get(GregorianCalendar.DAY_OF_MONTH);
    }

    @Override
    public String toString() {
        return "MyDate{" +
                "year = " + year +
                ", month = " + month +
                ", day = " + day +
                '}';
    }
}
