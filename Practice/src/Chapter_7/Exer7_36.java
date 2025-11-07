package Chapter_7;
import java.util.Arrays;

public class Exer7_36 {
    public static void main(String[] args) {
        Integer[][] board = makeBoard();
        if (placeQueen(board, 0)){
            for (Integer[] integers : board) {
                System.out.println(Arrays.toString(integers));
            }
        }
        else
            System.out.println("No solution found");
    }

    public static boolean canAttackInRow(Integer[][] board, int row) {
        for (int i = 0; i < board[row].length; i++) {
            if (board[row][i] == 1)
                return true;
        }
        return false;
    }

    public static boolean canAttackInColumn(Integer[][] board, int column) {
        for (Integer[] integers : board) {
            if (integers[column] == 1)
                return true;
        }
        return false;
    }

    public static boolean canAttackForwardSlash(Integer[][] board, int row, int column) {
        for (int i = 0; i < board.length; i++) {
            if (isValid(board, row - i, column + i) && board[row - i][column + i] == 1) {
                return true;
            } else if (isValid(board, row + i, column - i) && board[row + i][column - i] == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean canAttackBackSlash(Integer[][] board, int row, int column) {
        for (int i = 0; i < board.length; i++) {
            if (isValid(board, row - i, column - i) && board[row - i][column - i] == 1) {
                return true;
            } else if (isValid(board, row + i, column + i) && board[row + i][column + i] == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean canAttackDiagonal(Integer[][] board, int row, int column) {
        return canAttackBackSlash(board, row, column) || canAttackForwardSlash(board, row, column);
    }

    public static boolean isValid(Integer[][] board, int row, int column) {
        return row >= 0 && row < board.length && column >= 0 && column < board.length;
    }

    public static boolean isSafe(Integer[][]board,int row,int column){
        return !canAttackInRow(board, row) && !canAttackInColumn(board, column) && !canAttackDiagonal(board, row, column);
    }

    public static boolean placeQueen(Integer[][] board, int row) {
        if (row == 8)
            return true;
        for (int col = 0; col < 8; col++){
            if (isSafe(board, row, col)){
                board[row][col] = 1;
                if (placeQueen(board, row + 1)){
                    return true;
                }
                board[row][col] = 0;
            }
        }
        return false;
    }

    public static Integer[][] makeBoard(){
        Integer[][] board = new Integer[8][8];
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 8; j++){
                board[i][j] = 0;
            }
        }
        return board;
    }
}
