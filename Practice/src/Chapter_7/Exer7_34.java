package Chapter_7;

import java.util.Scanner;

public class Exer7_34 {
    public static void main(String[] args){
        System.out.println("Enter a string: ");
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(sort(s));
    }
    public static String sort(String s){
        int length = s.length();
        char[] array = new char[length];
        for (int i = 0; i < length; i++){
            array[i] = s.charAt(i);
        }
        for (int i = 0; i < length; i++){
            for (int j = i + 1; j < length; j++){
                if (array[i] > array[j]){
                    char temp = array[j];
                    array[j] = array[i];
                    array[i] = temp;
                }
            }
        }
        String output = "";
        for (int i = 0; i < length; i++){
            output = output + array[i];
        }
        return output;
    }
}
