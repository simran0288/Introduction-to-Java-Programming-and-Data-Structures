package Chapter_8;

import java.util.Arrays;

public class Exer8_13 {
    public static void main(String[] args) {
        double[][] a = {{23.5, 35, 2, 10} , {4.5, 3, 45, 3.5}, {35, 44, 5.5, 9.6}};
        System.out.println(Arrays.toString(locateLargest(a)));
    }
    public static int[] locateLargest(double[][] a){
        int[] indices = new int[2];
        double max = 0;
        for (int i = 0; i < a.length; i++){
            for (int j = 0; j < a[i].length; j++){
                if (a[i][j] > max){
                    max = a[i][j];
                    indices[0] = i;
                    indices[1] = j;
                }
            }
        }
        return indices;
    }
}
