package Chapter_5;
import java.util.Scanner;

public class Exer5_49 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String: ");
        String s = sc.nextLine();
        int vowels = 0;
        int consonants = 0;
        for (int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I'
            || ch == 'O' || ch == 'U'){
                vowels++;
            }
            else if (Character.isLetter(ch)){
                consonants++;}
        }
        System.out.println("The number of vowels is: " + vowels);
        System.out.println("The number of consonants is: " + consonants);
    }
}
