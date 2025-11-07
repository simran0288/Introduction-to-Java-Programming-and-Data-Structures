package Chapter_10;

import java.util.Date;
import java.util.GregorianCalendar;

public class Exer10_1 {
    public static void main(String[] args) {
        long time =  555550000;
        Time ob1 = new Time();
        Time ob2 = new Time(time);
        Time ob3 = new Time(5,23,55);
        int hour = ob1.getHour();
        int min = ob1.getMinute();
        int sec = ob1.getSecond();
        System.out.println(hour+":"+min+":"+sec);
        ob2.setTime(time);
        int hour2 = ob2.getHour();
        int min2 = ob2.getMinute();
        int sec2 = ob2.getSecond();

        System.out.println(hour2+":"+min2+":"+sec2);
        int hour3 = ob3.getHour();
        int min3 = ob3.getMinute();
        int sec3 = ob3.getSecond();
        System.out.println(hour3+":"+min3+":"+sec3);
    }
}
class Time{
    private int hour;
    private int minute;
    private int second;
    Time(){
        long time = System.currentTimeMillis();
        this.second = (int) (time / 1000) % 60;
        this.minute = (int) ((time / 60000) % 60);
        this.hour = (int) ((time / (60*60*1000)) % 24);
    }
    Time(long timeElapsed){
        setTime(timeElapsed);
    }
    int getHour(){
        return this.hour;
    }
    int getMinute(){
        return this.minute;
    }
    int getSecond(){
        return this.second;
    }
    Time(int hour, int minute, int second){
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }
    void setTime(long elapsedTime){
        this.second = (int) (elapsedTime/(1000)) % 60;
        this.minute = (int) ((elapsedTime / 60000) % 60);
        this.hour = (int) ((elapsedTime / (60*60*1000)) % 24);

    }

}