package Chapter_3;
import java.util.Scanner;

public class Exer3_21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter year: (e.g., 2012):");
        int year = sc.nextInt();
        System.out.println("Enter month: 1−12: ");
        int month = sc.nextInt();
        System.out.println("Enter the day of the month: 1−31: ");
        int dayOfMonth = sc.nextInt();
        if (month == 1 || month == 2){
            year -= 1;
            if (month == 1)
                month = 13;
            if (month == 2)
                month = 14;
        }
        int j = year / 100;
        int k = year % 100;
        int h = ( dayOfMonth + (26 * (month + 1)) / 10 + k + k / 4 + j / 4 + 5 * j) % 7;
        String day = "";
        switch (h) {
            case 1: day = "Sunday"; break;
            case 2: day = "Monday"; break;
            case 3: day = "Tuesday"; break;
            case 4: day = "Wednesday"; break;
            case 5: day = "Thursday"; break;
            case 6: day = "Friday"; break;
            case 0: day = "Saturday"; break;
        }
        System.out.println("Day of the week is " + day);
    }
}
