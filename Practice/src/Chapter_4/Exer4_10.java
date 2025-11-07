package Chapter_4;
import java.util.Scanner;

public class Exer4_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String set1 = "1, 3, 5, 7,\n" +
                "9, 11, 13, 15, \n" +
                "17, 19, 21, 23, \n" +
                "25, 27, 29, 31\n";
        String set2 = "2, 3, 6, 7, 10, 11, 14, 15, 18, 19, 22, 23, 26, 27, 30, 31";
        String set3 = "4, 5, 6, 7, 12, 13, 14, 15, 20, 21, 22, 23, 28, 29, 30, 31";
        String set4 = "8, 9, 10, 11, 12, 13, 14, 15, 20, 21, 22, 23, 28, 29, 30, 31";
        String set5 = "16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31";
        int sum = 0;
        System.out.println("Is the day of your birthday in this set. Enter Y for yes and N for no? \n" + set1);
        char ans1 = sc.next().charAt(0);
        if (ans1 == 'Y') {
            sum += 1;
        }
        System.out.println("Is the day of your birthday in this set. Enter Y for yes and N for no? " + set2);
        char ans2 = sc.next().charAt(0);
        if (ans2 == 'Y') {
            sum += 2;
        }
        System.out.println("Is the day of your birthday in this set. Enter Y for yes and N for no? " + set3);
        char ans3 = sc.next().charAt(0);
        if (ans3 == 'Y') {
            sum += 4;
        }
        System.out.println("Is the day of your birthday in this set. Enter Y for yes and N for no? " + set4);
        char ans4 = sc.next().charAt(0);
        if (ans4 == 'Y') {
            sum += 8;
        }
        System.out.println("Is the day of your birthday in this set. Enter Y for yes and N for no? " + set5);
        char ans5 = sc.next().charAt(0);
        if (ans5 == 'Y') {
            sum += 16;
        }
        System.out.println("Your birthday is on "+sum);
    }
}
