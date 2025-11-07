package Chapter_2;
import java.util.Scanner;

public class Exer2_8IMPORTANT {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the time zone offset to GMT (in hours): ");
        int offset = input.nextInt();
        long milli =  System.currentTimeMillis();
        long totalSeconds = milli/1000;
        long currentSecond = totalSeconds % 60;
        long totalMinutes = totalSeconds/60;
        long currentMinute = totalMinutes % 60;
        long totalHours = totalMinutes/60;
        long currentHour = (totalHours + offset) % 24;
        System.out.println(currentHour + ":" + currentMinute + ":" + currentSecond);
         }
}
