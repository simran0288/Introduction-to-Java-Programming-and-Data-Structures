package Chapter_11;
import java.util.ArrayList;
import java.util.Scanner;

public class Exer11_10 {
    public static void main(String[] args) {
        ArrayList<Object> array = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 5; i++){
            System.out.println("Enter a string. ");
            Object s = sc.nextLine();
            array.add(s);
        }
        sc.close();
        System.out.println(Stack.reversed(array));
    }
}
class Stack extends ArrayList<Object>{
    public static ArrayList<Object> reversed(ArrayList<Object> array){
        ArrayList<Object> newArray = new ArrayList<>();
        for (int i = array.size()-1; i >= 0; i--){
            newArray.add(array.get(i));
        }
        return newArray;
    }
}
