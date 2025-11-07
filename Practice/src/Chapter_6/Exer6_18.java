package Chapter_6;
import java.util.Scanner;
public class Exer6_18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a password: ");
        String password = sc.nextLine();
        if (checkPassword(password)) {
            System.out.println("Valid Password");
        }
        else {
            System.out.println("Invalid Password");
        }
    }
    public static boolean checkPassword(String password) {
        if (password.length() < 8) {

            return false;
        }
        int digitCount = 0;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (!(Character.isDigit(c) || Character.isLetter(c))) {
                return false;
            }
            if (Character.isDigit(c))
                digitCount++;

        }
        if (digitCount < 2){
            return false;}
        return true;

    }
}
