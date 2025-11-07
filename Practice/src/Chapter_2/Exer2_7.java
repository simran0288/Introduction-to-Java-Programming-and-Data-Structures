package Chapter_2;
import java.util.Scanner;

public class Exer2_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter number of minutes: ");
        int minutes = sc.nextInt();
        int totalDaysInYear = 365;
        int minutesInDay = 24*60;
        int minutesInYear = minutesInDay * totalDaysInYear;
        int years = minutes / minutesInYear;
        int remainingMinutes = minutes % minutesInYear;
        int days = remainingMinutes / minutesInDay;
        System.out.println(minutes + "is approximately " + years + " years and " + days + " days");
    }
}
