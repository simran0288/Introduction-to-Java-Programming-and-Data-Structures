package Chapter_4;
import java.util.Scanner;

public class Exer4_17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter year: ");
        int year = input.nextInt();
        System.out.print("Enter the first three letters of a month name (with the first letter in uppercase): ");
        String month = input.next();
        int monthInt = 0;
        switch (month) {
            case "Jan": monthInt = 1; break;
            case "Feb": monthInt = 2; break;
            case "Mar": monthInt = 3; break;
            case "Apr": monthInt = 4; break;
            case "May": monthInt = 5; break;
            case "Jun": monthInt = 6; break;
            case "Jul": monthInt = 7; break;
            case "Aug": monthInt = 8; break;
            case "Sep": monthInt = 9; break;
            case "Oct": monthInt = 10; break;
            case "Nov": monthInt = 11; break;
            case "Dec": monthInt = 12; break;
        }
        int days = 0;
        switch (monthInt) {
            case 1, 3, 5, 7, 8, 10, 12: days = 31; break;
            case 2:
                if (year % 4 == 0 && year % 100 != 0) days = 29;
                else days = 28;
                break;
            case 4, 6, 9, 11: days = 30; break;
        }
        if (days != 0)
            System.out.println(month+" "+year+" has "+ days + " days.");

        else
            System.out.println("Invalid input");

    }
}
