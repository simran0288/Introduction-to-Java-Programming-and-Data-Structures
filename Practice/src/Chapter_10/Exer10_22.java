package Chapter_10;

import java.util.Arrays;

public class Exer10_22 {
    public static void main(String[] args) {
        MyString1 myStr = new MyString1(new char[]{'H', 'e', 'l', 'l', 'o'});
        System.out.println("String: " + Arrays.toString(myStr.getChars()));
        System.out.println("Length: " + myStr.length());
        System.out.println("Character at index 1: " + myStr.charAt(1));
        MyString1 u = myStr.substring(1, 4);
        System.out.println("Substring(1, 4): " + Arrays.toString(u.getChars()));
        System.out.println("Lowercase: " + myStr.toLowerCase());

        MyString1 anotherStr = new MyString1(new char[]{'h', 'e', 'l', 'l', 'o'});
        System.out.println("Equals another string? " + myStr.equals(anotherStr));

        MyString1 intStr = MyString1.valueOf(12345);
        System.out.println("Integer to MyString1: " + intStr.toString());

    }
}
class MyString1{
    char[] chars;
    public MyString1(char[] chars){
        this.chars = chars;
    }
    public char charAt(int index){
        return chars[index];
    }
    public int length(){
        return chars.length;
    }
    char[] getChars(){
        return chars;
    }

    public MyString1 substring(int begin, int end){
        char[] chars1 = new char[end - begin];
        int index = 0;
        for (int i = begin; i < end; i++){
            chars1[index] = chars[i];
            index++;
        }
        return new MyString1(chars1);
    }
    public MyString1 toLowerCase(){
        char[] chars1 = new char[chars.length];
        for  (int i = 0; i < chars.length; i++){
            if (Character.isLetter(chars[i])){
                chars1[i] = Character.toLowerCase(chars[i]);
            }
            else
                chars1[i] = chars[i];
        }
        return new MyString1(chars1);
    }
    public boolean equals(MyString1 s){
        char[] char2 = s.getChars();
        return Arrays.equals(chars, char2);
    };
    public static MyString1 valueOf(int i) {
        String str = Integer.toString(i);  // Convert integer to string
        char[] arr = str.toCharArray();    // Convert string to char array
        return new MyString1(arr);}
}
