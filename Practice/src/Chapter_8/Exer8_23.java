package Chapter_8;

import java.util.Arrays;
import java.util.Scanner;

public class Exer8_23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] board = new int[6][6];
        for (int i = 0; i < 6; i++){
            for (int j = 0; j < 6; j++)
                board[i][j] = sc.nextInt();
        }
        System.out.println(Arrays.toString(rowColumn(board)));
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
    public static boolean even(int[][] board){
        return evenOnesInEachColumn(board) && evenOnesInEachRow(board);
    }
    public static int[] rowColumn(int[][] board){
        for (int i = 0; i < board.length; i++){
            for (int j = 0; j < board[i].length; j++){
                flip(board, i, j);
                if (even(board))
                    return new int[]{i, j};
                else
                    flip(board, i, j);
            }
        }
        return new int[]{-1, -1};
    }
    public static void flip(int[][] board, int row, int column){
        if (board[row][column] == 0)
            board[row][column] = 1;
        else if (board[row][column] == 1)
            board[row][column] = 0;
    }
}


