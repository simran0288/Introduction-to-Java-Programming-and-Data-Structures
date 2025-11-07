package Chapter_8;

import java.util.Arrays;

public class Exer8_22 {
    public static void main(String[] args) {
        int[][] board = createBoard(6,6);
        System.out.println(evenOnesInEachColumn(board) && evenOnesInEachRow(board));
    }
    public static int[][] createBoard(int rows, int columns) {
        int[][] board = new int[rows][columns];
        for (int i = 0; i < rows; i++){
            for (int j = 0; j < columns; j++){
                board[i][j] = (int) (Math.random()*2);
            }
        }
        for (int i = 0; i < board.length; i++){
            System.out.println(Arrays.toString(board[i]));
        }
        return board; // Return the initialized board.
    }
    public static boolean evenOnesInEachRow(int[][] board){
        for (int i = 0; i < board.length; i++){
            int count = 0;
            for (int j = 0; j < board[i].length; j++){
                if (board[i][j] == 1)
                    count++;
            }
            if (count % 2 != 0){
                return false;
            }
        }
        return true;
    }
    public static boolean evenOnesInEachColumn(int[][] board){
        for (int i = 0; i < board[0].length; i++){
            int count = 0;
            for (int j = 0; j < board.length; j++){
                if (board[j][i] == 1)
                    count++;
            }
            if (count % 2 != 0){
                return false;
            }
        }
        return true;
    }
}
