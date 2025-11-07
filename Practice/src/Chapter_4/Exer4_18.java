package Chapter_4;
import java.util.Scanner;

public class Exer4_18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two characters: ");
        String a = sc.nextLine();
        char ch1 = a.charAt(0);
        char ch2 = a.charAt(1);
        String field = "";
        String exp = "";
        if (ch1 == 'M')
            field = "Mathematics";
        else if (ch1 == 'C')
            field = "Computer Science";
        else if (ch1 == 'I')
            field = "Information Technology";
        if (ch2 == '1')
            exp = "Freshman";
        else if (ch2 == '2')
            exp = "Sophomore";
        else if (ch2 == '3')
            exp = "Junior";
        else if (ch2 == '4')
            exp = "Senior";
        if (field != "" && exp != ""){
            System.out.println(field + " " + exp);
        }
        else
            System.out.println("Invalid input");
    }
}
