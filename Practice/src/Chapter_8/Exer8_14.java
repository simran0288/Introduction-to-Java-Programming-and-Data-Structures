package Chapter_8;

import java.util.Arrays;

public class Exer8_14 {
    public static void main(String[] args) {
        int length = 4;
        int[][] board = randomMatrix(length);
        for (int i = 0; i < length; i++){
            System.out.println(Arrays.toString(board[i]));
        }
        if (winInRow(board, 1) != -1)
            System.out.println("All 1s on row "+winInRow(board, 1));
        if (winInRow(board, 0 ) != -1) {
            System.out.println("All 0s on row "+winInRow(board, 0));
        }
        if (winInColumn(board, 1) != -1)
            System.out.println("All 1s on column "+winInColumn(board, 1));
        if (winInColumn(board, 0 ) != -1) {
            System.out.println("All 0s on column "+winInColumn(board, 0));
        }
        if (winInDiagonal(board, 1) != -1)
            System.out.println("All 1s on major diagonal.");
        if (winInRow(board, 0 ) != -1) {
            System.out.println("All 0s on major diagonal. ");
        }

    }
    public static  int[][] randomMatrix(int length) {
        int[][] output;
        output = new int[length][length];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++)
                output[i][j] = (int) (Math.random() * 2);
        }
        return output;
    }
    public static int winInRow(int[][] board, int piece){
        int length = board.length;
        for (int i = 0; i < length; i++){
            boolean allSame = true;
            for (int j = 0; j < board[0].length ; j ++){
                if (board[i][j] != piece)
                    allSame = false;
            }
            if (allSame)
                return i;
        }
        return -1;
    }
    public static int winInColumn(int[][] board, int piece){
        int length = board.length;
        for (int i = 0; i < board[0].length; i++){
            boolean allSame = true;
            for (int j = 0; j < length - 1 ; j ++){
                if (board[i][j] != piece)
                    allSame = false;
            }
            if (allSame)
                return i;
        }
        return -1;
    }
    public static int winInDiagonal(int[][] newBoard, int piece){
        int length = newBoard.length;
        boolean allSame = true;
        for (int i = 0, j = 0; i < newBoard[0].length && j < length; i++, j++){
            if (newBoard[i][j] != piece)
                allSame = false;
        }
        if (allSame)
            return piece;
        boolean same2 = true;
        for (int i = newBoard.length - 1, j = 0; i >= 0 && j < newBoard[0].length; i--, j++){
            if (newBoard[i][j] != piece)
                same2 = false;
        }
        if (same2)
            return piece;
        return -1;
    }
    public static int whoWon(int[][] board){
        if ((winInColumn(board, 0) != -1) || (winInRow(board, 0) != -1) || (winInDiagonal(board, 0) != -1)){
            return 0;}
        if ((winInColumn(board, 1) != -1) || (winInRow(board, 1) != -1) || (winInDiagonal(board, 1) != -1)){
            return 1;}
        return -1;
    }


}
