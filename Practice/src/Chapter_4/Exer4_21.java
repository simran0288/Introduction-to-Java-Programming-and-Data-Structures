package Chapter_4;
import java.util.Scanner;

public class Exer4_21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a SSN: ");
        String ssn = sc.nextLine();
        boolean lengthvalid = false;
        boolean valid = false;
        if (ssn.length() == 11) {
            lengthvalid = true;
            char ch1 = ssn.charAt(0);
            char ch2 = ssn.charAt(1);
            char ch3 = ssn.charAt(2);
            char ch4 = ssn.charAt(3);
            char ch5 = ssn.charAt(4);
            char ch6 = ssn.charAt(5);
            char ch7 = ssn.charAt(6);
            char ch8 = ssn.charAt(7);
            char ch9 = ssn.charAt(8);
            char ch10 = ssn.charAt(9);
            char ch11 = ssn.charAt(10);
            if (ch4 == '-' && ch7 == '-') {
                if (Character.isDigit(ch1) && Character.isDigit(ch2) && Character.isDigit(ch3) && Character.isDigit(ch5)
                        && Character.isDigit(ch6) && Character.isDigit(ch10) && Character.isDigit(ch8) && Character.isDigit(ch9) && Character.isDigit(ch11)) {
                    valid = true;
                }
            }
        }
        if (lengthvalid && valid) {
            System.out.println(ssn + " is a valid social security number");
        }
        else {
            System.out.println(ssn + " is not a valid social security number");
        }
    }
}
