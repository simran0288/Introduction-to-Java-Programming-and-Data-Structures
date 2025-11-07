package Chapter_8;

import java.util.Arrays;
import java.util.Scanner;

public class Exer8_9 {
    public static final int X = 1;
    public static final int O = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] board = creatBoard();
        boolean won = won(board);
        System.out.println(Arrays.deepToString(board));
        while (!won){
            for (int i = 0; i < 3; i++){
                System.out.println("-------------------");
                for (int j = 0; j < 3; j++){
                    String show = "";
                    if (board[i][j] == -1)
                        show = "     ";
                    else if (board[i][j] == 0)
                        show = "  O  ";
                    else
                        show = "  X  ";
                    System.out.print("|"+show);
                }
                System.out.println("|");
            }
            System.out.println("-------------------");
            if (full(board)){
                System.out.println("It is a tie. ");
                System.exit(0);}
            System.out.println("Enter a row (0, 1, or 2) for player X: ");
            System.out.println("Enter a column (0, 1, or 2) for player X: ");
            int row = sc.nextInt();
            int column = sc.nextInt();
            if (canPlay(board, row, column))
                play(board, X, row, column);
            for (int i = 0; i < 3; i++){
                System.out.println("-------------------");
                for (int j = 0; j < 3; j++){
                    String show = "";
                    if (board[i][j] == -1)
                        show = "     ";
                    else if (board[i][j] == 0)
                        show = "  O  ";
                    else
                        show = "  X  ";
                    System.out.print("|"+show);
                }
                System.out.println("|");
            }
            System.out.println("-------------------");
            if (won(board)){
                System.out.println("Player X won.");
                System.exit(0);
            }
            System.out.println("Enter a row (0, 1, or 2) for player O: ");
            System.out.println("Enter a column (0, 1, or 2) for player O: ");
            row = sc.nextInt();
            column = sc.nextInt();
            for (int i = 0; i < 3; i++){
                System.out.println("-------------------");
                for (int j = 0; j < 3; j++){
                    String show = "";
                    if (board[i][j] == -1)
                        show = "     ";
                    else if (board[i][j] == 0)
                        show = "  O  ";
                    else
                        show = "  X  ";
                    System.out.print("|"+show);
                }
                System.out.println("|");
            }
            System.out.println("-------------------");
            if (canPlay(board, row, column))
                play(board, O, row, column);
            if (won(board)){
                System.out.println("Player O won.");
                System.exit(0);
            }
        }
    }
    public static int[][] creatBoard(){
        int[][] board = new int[3][3];
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++)
                board[i][j] = -1;
        }
        return board;
    }
    public static int[][] play(int[][] board, int piece, int row, int column){
        board[row][column] = piece;
        return board;
    }
    public static boolean canPlay(int[][] board, int row, int column ){
        if (board[row][column] == -1)
            return true;
        return false;
    }
    public static boolean full(int[][] board){
        for (int i = 0; i < board.length; i++){
            for (int j = 0; j < board[i].length; j++){
                if (board[i][j] == -1)
                    return false;
            }
        }
        return true;
    }

    public static boolean winInRow(int[][] board, int piece){
        int length = board.length;
        for (int i = 0; i < length; i++){
            boolean allSame = true;
            for (int j = 0; j < board[0].length ; j ++){
                if (board[i][j] != piece)
                    allSame = false;
            }
            if (allSame)
                return true;
        }
        return false;
    }
    public static boolean winInColumn(int[][] board, int piece){
        int length = board.length;
        for (int i = 0; i < board[0].length; i++){
            boolean allSame = true;
            for (int j = 0; j < length - 1 ; j ++){
                if (board[i][j] != piece)
                    allSame = false;
            }
            if (allSame)
                return true;
        }
        return false;
    }
    public static boolean winInDiagonal(int[][] board, int piece){
        int length = board.length;
        boolean allSame = true;
        for (int i = 0, j = 0; i < board[0].length && j < length; i++, j++){
            if (board[i][j] != piece)
                    allSame = false;
        }
        if (allSame)
                return true;
        boolean same2 = true;
        for (int i = board.length - 1, j = 0; i >= 0 && j < board[0].length; i--, j++){
            if (board[i][j] != piece)
                    same2 = false;
            }
            if (same2)
                return true;
        return false;
    }
    public static boolean won(int[][] board){
        if (whoWon(board) != -1){
            return true;
        }
        return false;
    }
    public static int whoWon(int[][] board){
        if (winInColumn(board, O) || winInRow(board, O) || winInDiagonal(board, O))
                return 0;
        if (winInColumn(board, X) || winInRow(board, X) || winInDiagonal(board, X))
                return 1;
        return -1;
    }

}
