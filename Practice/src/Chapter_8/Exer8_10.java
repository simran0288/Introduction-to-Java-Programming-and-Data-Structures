package Chapter_8;

import java.util.Arrays;

public class Exer8_10 {
    public static void main(String[] args) {
        int[][] board = randomMatrix();
        for (int i = 0; i < 4; i++){
            System.out.println(Arrays.toString(board[i]));
        }
        System.out.println("Row index with max 1s: "+rowWithMax1(board));
        System.out.println("Column index with max 1s: "+columnWithMax1(board));

    }
    public static  int[][] randomMatrix(){
        int[][] output = new int[4][4];
        for (int i = 0; i < 4; i++){
            for (int j  = 0; j <4; j++)
                output[i][j] = (int) (Math.random() * 2);
        }
        return output;
    }
    public static int rowWithMax1(int[][] board) {
        int max = 0;
        int counting = 0;
        for (int i = 0; i < 4; i++) {
            int count = 0;
            for (int j = 0; j < 4; j++) {
                if (board[i][j] == 1)
                    count++;
            }
            if (count > counting){
                counting = count;
                max = i;}
        }
        return max;
    }
    public static int columnWithMax1(int[][] board) {
        int max = 0;
        int counting = 0;
        for (int i = 0; i < 4; i++) {
            int count = 0;
            for (int j = 0; j < 4; j++) {
                if (board[j][i] == 1)
                    count++;
            }
            if (count > counting){
                counting = count;
                max = i;}
        }
        return max;
    }
}
