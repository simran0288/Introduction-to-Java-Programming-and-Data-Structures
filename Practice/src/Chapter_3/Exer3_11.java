import java.util.Scanner;

public class Exer3_11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter month as an integer: ");
        int monthInt = input.nextInt();
        System.out.print("Enter year: ");
        int year = input.nextInt();
        int days = 0;
        switch (monthInt) {
            case 1, 3, 5, 7, 8, 10, 12: days = 31; break;
            case 2:
                if (year % 4 == 0 && year % 100 != 0) days = 29;
                else days = 28;
                break;
            case 4, 6, 9, 11: days = 30; break;
        }
        String month;
        switch (monthInt) {
            case 1:{
                month = "January";
                break;}
            case 2:{
                month = "February";
                break;}
            case 3:{
                month = "March";
                break;
            }
            case 4:{
                month = "April";
                break;
            }
            case 5:{
                month = "May";
                break;
            }
            case 6:{
                month = "June";
                break;
            }
            case 7:{
                month = "July";
                break;
            }
            case 8:{
                month = "August";
                break;
            }
            case 9:{
                month = "September";
                break;
            }
            case 10:{
                month = "October";
                break;
            }
            case 11:{
                month = "November";
                break;
            }
            case 12:{
                month = "December";
                break;
            }
            default:{
                month = "Invalid month";
            }
        }
        System.out.println(month+" "+year+" has "+ days + " days.");
    }
}
