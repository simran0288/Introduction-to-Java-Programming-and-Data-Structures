package Chapter_11;
import java.util.ArrayList;

public class Exer11_18 {
    public static void main(String[] args) {
        System.out.println(toCharacterArray("abc"));
    }

    public static ArrayList<Character> toCharacterArray(String s){
        ArrayList<Character> array = new ArrayList<>();
        for (int i = 0; i < s.length(); i++){
            array.add(s.charAt(i));
        }
        return array;
    }
}
