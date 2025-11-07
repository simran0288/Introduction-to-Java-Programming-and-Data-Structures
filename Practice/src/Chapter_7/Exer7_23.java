package Chapter_7;

import java.util.Arrays;

public class Exer7_23 {
    public static void main(String[] args) {
        boolean[] lockers = new boolean[100];
        for (int i = 1; i <= 100; i++){
            for (int j = i-1; j < 100; j += i){
                lockers[j] = !lockers[j];
            }
        }
        int count = 0;
        for (int j = 0; j < 100; j++){
            if (lockers[j]){
                System.out.print((j+1) + " ");
                count++;
            }
        }
        System.out.println("\nOpen lockers = "+count);
    }

}
