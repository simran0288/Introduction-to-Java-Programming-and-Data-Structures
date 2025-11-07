import java.util.Scanner;

public class Exer3_30 {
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
            if (currentHour > 12) {
                currentHour -= 12;
                System.out.println(currentHour + ":" + currentMinute + ":" + currentSecond + " PM");
        }
            else
                System.out.println(currentHour + ":" + currentMinute + ":" + currentSecond + " AM");

    }
}
