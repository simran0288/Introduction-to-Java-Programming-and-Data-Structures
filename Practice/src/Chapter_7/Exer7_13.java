package Chapter_7;

import java.util.Arrays;

public class Exer7_13 {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 0; i < 45; i++){
            if (count < 15){
                System.out.printf("%4d ", getRandom(1,100,4,8,95,93));
                count++;
            }
            else{
                System.out.printf("%n%4d ", getRandom(1,100,4,8,95,93));
                count = 1;
            }
        }
    }
    public static int getRandom(int start, int end, int... numbers){
        int random = start + 1 + (int) (Math.random() * (end - start - 1));
        Arrays.sort(numbers);
        int index = Arrays.binarySearch(numbers, random);
        while (index >= 0){
            random = (int) (start + 1 + Math.random()*(end - start - 1));
            index = Arrays.binarySearch(numbers, random);}
        return random;
    }
}
