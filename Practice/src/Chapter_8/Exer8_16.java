package Chapter_8;

import java.util.Arrays;

public class Exer8_16 {
    public static void main(String[] args) {
        int[][] m = {{4, 2},{1, 7},{4, 5},{1, 2},{1, 1},{4, 1}};
        sort(m);
        System.out.println(Arrays.deepToString(m));
    }
    public static void sort(int m[][]){
        for (int i = 0; i < m.length; i++){
            for (int j = i + 1; j < m.length; j++){
                if (m[i][0] > m[j][0]){
                    int[] temp = m[j];
                    m[j] = m[i];
                    m[i] = temp;
                }
            }
        }
        for (int i = 0; i < m.length; i++){
            for (int j = i + 1; j < m.length; j++){
                if (m[i][0] == m[j][0]){
                    if (m[i][1] > m[j][1]) {
                        int[] temp = m[j];
                        m[j] = m[i];
                        m[i] = temp;
                    }
                }
            }
        }
    }
}
