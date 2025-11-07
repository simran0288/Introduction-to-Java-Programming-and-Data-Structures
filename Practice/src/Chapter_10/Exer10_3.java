package Chapter_10;

import java.util.Arrays;

public class Exer10_3 {
    public static void main(String[] args) {
        MyInteger num1 = new MyInteger(10);
        MyInteger num2 = new MyInteger(7);

        System.out.println("num1 isEven? " + num1.isEven()); // true
        System.out.println("num2 isOdd? " + num2.isOdd()); // true
        System.out.println("num2 isPrime? " + num2.isPrime()); // true
        System.out.println("Is 15 prime? " + MyInteger.isPrime(15)); // false
        System.out.println("Does num1 equal 10? " + num1.equals(10)); // true
        System.out.println("Does num1 equal num2? " + num1.equals(num2)); // false

        char[] charArray = {'1', '2', '3'};
        String str = "456";
        System.out.println("Parsed int from char[]: " + MyInteger.parseInt(charArray)); // 123
        System.out.println("Parsed int from String: " + MyInteger.parseInt(str)); // 456
    }
}
class MyInteger{
    private int value;
    MyInteger(int value){
        this.value = value;
    }
    int getValue(){
        return this.value;
    }
    boolean isEven(){
        return (this.value % 2 == 0);
    }
    boolean isOdd(){
        return (this.value % 2 != 0);
    }
    boolean isPrime(){
        for (int i = 2; i <= Math.sqrt(this.value) ; i++){
            if (this.value % i == 0)
                return false;
        }
        return true;

    }
    static boolean isEven(int value){
        MyInteger ob1 = new MyInteger(value);
        return ob1.isEven();
    }
    static boolean isOdd(int value){
        MyInteger ob1 = new MyInteger(value);
        return ob1.isOdd();
    }
    static boolean isPrime(int value){
        MyInteger ob1 = new MyInteger(value);
        return ob1.isPrime();
    }
    static boolean isEven(MyInteger ob){
        int value = ob.getValue();
        return isEven(value);
    }
    static boolean isOdd(MyInteger ob){
        int value = ob.getValue();
        return isOdd(value);
    }
    static boolean isPrime(MyInteger ob){
        int value = ob.getValue();
        return isPrime(value);
    }
    static int parseInt(char [] array){
        String s =  new String(array);
        return Integer.parseInt(s);
    }
    static int parseInt(String s){
        return Integer.parseInt(s);
    }
    boolean equals(int num){
        return (num == this.value);}
    boolean equals(MyInteger obj){
        return (obj.getValue() == this.value);
    }

}
