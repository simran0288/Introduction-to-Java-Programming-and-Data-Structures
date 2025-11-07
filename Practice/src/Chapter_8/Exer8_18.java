package Chapter_8;

import java.util.Arrays;

public class Exer8_18 {
    public static void main(String[] args) {
        int[][] m = {{1, 2}, {3, 4}, {5, 6}, {7, 8}, {9, 10}};
        shuffle(m);
        System.out.println(Arrays.deepToString(m));
    }
    public static void shuffle(int[][] m){
        for (int i = 0; i < m.length; i++){
            int index = (int) (Math.random()*m.length);
            int[] temp = m[index];
            m[index] = m[i];
            m[i] = temp;
        }
    }
}
