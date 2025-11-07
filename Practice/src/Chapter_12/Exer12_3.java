package Chapter_12;

import java.util.Scanner;

public class Exer12_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int index = sc.nextInt();
        try{
            int num = randomArray(100)[index];
            System.out.println(num);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Out of bounds");}
    }
    public static Integer[] randomArray(int size){
        Integer[] array = new Integer[size];
        for (int i = 0 ; i < size; i++){
            array[i] = (int) (Math.random() * 100);
        }
        return array;
    }
}
