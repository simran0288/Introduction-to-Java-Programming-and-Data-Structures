package Chapter_7;

import java.util.Arrays;

public class Exer7_16 {
    public static void main(String[] args) {
        int[] array = new int[100000];
        for (int i = 0; i < 100000; i++){
            int number = (int) (Math.random()*10000);
            array[i] = number;
        }
        int key = (int) (Math.random()*10000);
        System.out.println("Linear search time = "+linearSearchTime(array,key));
        System.out.println("Binary search time = "+binarySearchTime(array,key));

    }
    public static long linearSearchTime(int[] array, int key){
        long startTime = System.nanoTime();
        for (int i = 0; i < array.length; i++){
            if (array[i] == key){
                long endTime = System.nanoTime();
                return (endTime-startTime);
            }
        }
        long endTime = System.nanoTime();
        return (endTime-startTime);

    }
    public static long binarySearchTime(int[] array, int key){
        long startTime = System.nanoTime();
        Arrays.sort(array);
        int index = Arrays.binarySearch(array, key);
        long endTime = System.nanoTime();
        return (endTime - startTime);
    }

}
