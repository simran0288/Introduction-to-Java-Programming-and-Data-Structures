package Chapter_4;
import java.util.Scanner;

public class Exer4_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a letter grade: ");
        char ch = sc.next().charAt(0);
        int grade;
        if (ch >= 'A' && ch <= 'D'){
            int number = (int) ch;
            grade = Math.abs(number - 69);
            System.out.println("The grade is: " + grade);
    }
        else if (ch == 'F'){
            grade = 0;
            System.out.println("The grade is: " + grade);}
        else System.out.println(ch + " is an invalid grade");
    }
}
