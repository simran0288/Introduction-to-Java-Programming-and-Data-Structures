package Chapter_6;

import java.util.Scanner;

public class Exer6_25 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter milliseconds: ");
        long millis = input.nextLong();
        System.out.print(convertMillis(millis));
    }
    public static String convertMillis(long millis){
        long secondsTotal = millis / 1000;
        long seconds = secondsTotal % 60;
        long minutesTotal = secondsTotal / 60;
        long minutes = minutesTotal % 60;
        long hours = minutesTotal / 60;
        StringBuilder s = new StringBuilder();
        return hours + ":" + minutes + ":" + seconds;
    }
}
