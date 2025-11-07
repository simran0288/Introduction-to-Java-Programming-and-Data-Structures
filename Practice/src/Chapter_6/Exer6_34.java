package Chapter_6;
import Chapter_6.Exer6_33;

import java.util.Scanner;

public class Exer6_34 {
    public static void main(String[] args) {
        long totalDays = Exer6_33.totalDays();
        int dayOfTheWeek = (int) totalDays % 7;
        String day = "";
        switch (dayOfTheWeek) {
            case 4: day = "Sunday"; break;
            case 5: day = "Monday"; break;
            case 6: day = "Tuesday"; break;
            case 0: day = "Wednesday"; break;
            case 1: day = "Thursday"; break;
            case 2: day = "Friday"; break;
            case 3: day = "Saturday"; break;
        }
        System.out.println(day);
    }

}

