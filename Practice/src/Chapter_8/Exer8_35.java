package Chapter_8;

import java.util.Arrays;
import java.util.Scanner;

public class Exer8_35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int length = sc.nextInt();
        int[][] m = new int[length][length];
        for (int i = 0; i < length; i++){
            for (int j = 0; j < length; j++)
                m[i][j] = sc.nextInt();
        }
        System.out.println(Arrays.toString(findLargestBlock(m)));
    }
    public static int[] findLargestBlock(int[][] m){
        int[] output = new int[3];
        int maxLengthRow = 0;
        for (int i = 0; i < m.length; i++){
            for (int j = 0; j < m[i].length; j++){
                int lengthInRow = 0;
                if (m[i][j] == 1){
                    lengthInRow = 1;// 1 0 1 0 1 1 1 1 0 1 1 0 1 1 1 1 0 1 1 1 1 0 1 1 1
                    int k = j + 1;
                    while (k < m.length && m[i][k] == 1){
                            lengthInRow++;
                            k++;
                    }
                    int minInRows = lengthInRow;
                    if (lengthInRow > maxLengthRow){
                        int length2 = 0;
                        for (int n = i+1; n < i + lengthInRow && n < m.length; n++) {
                            int t = j;
                            while (t < j +lengthInRow && t < m.length && m[n][t] == 1){
                                    length2++;
                                    t++;
                            }
                            if (length2 < minInRows)
                                minInRows = length2;
                        }
                    }
                    if (minInRows > maxLengthRow){
                        maxLengthRow = minInRows;
                        output[2] = maxLengthRow;
                        output[0] = i;
                        output[1] = j;
                    }
                }
            }
        }
        return output;
    }
}
