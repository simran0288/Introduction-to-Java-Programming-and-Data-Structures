package Chapter_8;

import java.util.Arrays;

public class Exer8_19 {
    public static void main(String[] args) {
        int[][] board = createBoard(7,8);
        for (int i = 0; i < 7; i++)
            System.out.println(Arrays.toString(board[i]));
        if (isConsecutiveFour(board)){
            System.out.println("Found consecutive four. ");
        }
        else
            System.out.println("No consecutive fours found.");
    }
    public static boolean isConsecutiveFour(int[][] values){
        for (int k = 0; k <= 9; k++){
            int piece = k;
            int length = 4;
            if (winInAnyRow(values, piece, length) || winInAnyColumn(values, piece, length) || winInAnyDiagonal(values, piece, length))
                return true;
        }
        return false;
    }
    public static int[][] createBoard(int rows, int columns) {
        int[][] board = new int[rows][columns];
        for (int i = 0; i < rows; i++){
            for (int j = 0; j < columns; j++){
                board[i][j] = (int) (Math.random()*9);
            }
        }
        return board; // Return the initialized board.
    }
    private static boolean winInAnyRow(int[][] board, int piece, int length) {
        for (int row = 0; row < board.length; row++) {
            if (winInRow(board, row, piece, length)) {
                return true;
            }
        }
        return false;
    }
    private static boolean winInAnyColumn(int[][] board, int piece, int length) {
        for (int col = 0; col < board[0].length; col++) {
            if (winInColumn(board, col, piece, length)) {
                return true;
            }
        }
        return false;
    }
    private static boolean winInAnyDiagonal(int[][] board, int piece, int length) {
        return winInDiagonalBackslash(board, piece, length) || winInDiagonalForwardSlash(board, piece, length);
    }
    public static int rowCount(int[][] board) {
        return board.length; // Return the length of the board, which corresponds to the number of rows.
    }
    public static int columnCount(int[][] board) {
        return board[0].length; // Return the length of the first row, which corresponds to the number of columns.
    }
    public static boolean valid(int[][] board, int row, int column) {
        int totalRows = rowCount(board); // Get the total number of rows in the board.
        int totalColumns = columnCount(board); // Get the total number of columns in the board.
        return (row >= 0 && row < totalRows) && (column >= 0 && column < totalColumns); // Check if the indices are within valid bounds.
    }

    public static boolean winInRow(int[][] board, int row, int piece, int length) {
        int numOfConsecutivePieces;
        int totalColumns = columnCount(board); // Get the number of columns in the board.
        for (int col = 0; col < totalColumns; col++) { // Iterate through each column in the specified row.
            if (board[row][col] == piece) { // Check if the current position has the piece.
                numOfConsecutivePieces = 1; // Start counting consecutive pieces.
                for (int loopThreeColumn = col + 1; loopThreeColumn < totalColumns; loopThreeColumn++) {
                    if (board[row][loopThreeColumn] == piece) { // Check if the piece matches.
                        numOfConsecutivePieces++; // Increment the count of consecutive pieces.
                        if (numOfConsecutivePieces >= length) { // Check if the length is met.
                            return true; // A win is found, return true.
                        }
                    } else
                        numOfConsecutivePieces = 0; // Reset if pieces don't match.
                }
            }
        }
        return false; // No winning sequence found.
    }


    public static boolean winInColumn(int[][] board, int column, int piece, int length) {
        int numOfConsecutivePieces;
        int totalRows = rowCount(board);
        for (int row = 0; row < totalRows; row++) {
            if (board[row][column] == piece) {
                numOfConsecutivePieces = 1;
                for (int loopThreeRow = row + 1; loopThreeRow < totalRows; loopThreeRow++) {
                    if (board[loopThreeRow][column] == piece) { // Check if the piece matches.
                        numOfConsecutivePieces++; // Increment the count of consecutive pieces.
                        if (numOfConsecutivePieces >= length){ // Check if the length is met.
                            return true; // A win is found, return true.
                        }
                    }
                    else
                        numOfConsecutivePieces = 0; // Reset if pieces don't match.
                }
            }
        }
        return false; // No winning sequence found.
    }
    public static boolean winInDiagonalBackslash(int[][] board, int piece, int length) {
        int numOfConsecutivePieces;
        int totalColumns = columnCount(board); // Get the number of columns in the board.
        int totalRows = rowCount(board); // Get the number of rows in the board.
        // Loop through each row and column to find the first occurrence of the piece.
            for (int loopOnerow = totalRows-1; loopOnerow >= 0; loopOnerow--) {
            for (int loopOneColumn = totalColumns-1; loopOneColumn >= 0; loopOneColumn--) {
                if (board[loopOnerow][loopOneColumn] == piece) { // Check if the current position contains the piece.
                        int loopThreeRow = loopOnerow-1;
                        int loopThreeColumn = loopOneColumn-1;
                        numOfConsecutivePieces = 1; // Start counting consecutive pieces.
                        while (loopThreeRow >= 0 && loopThreeColumn >= 0 && board[loopThreeRow][loopThreeColumn] == piece) {
                            numOfConsecutivePieces++; // Increment the count of consecutive pieces.
                            if (numOfConsecutivePieces >= length) { // Check if the length is met.
                                // Check if any of the perpendicular cells have the same piece.
                                return true; // A win is found, return true.
                            }
                            loopThreeColumn--; // Move diagonally left and up.
                            loopThreeRow--; // Move diagonally left and up.
                        }
                }
            }
    }
        return false; // No winning sequence found.
}

public static boolean winInDiagonalForwardSlash(int[][] board, int piece, int length){
    int numOfConsecutivePieces;
    int totalColumns = columnCount(board); // Get the number of columns in the board.
    int totalRows = rowCount(board); // Get the number of rows in the board.
    // Loop through each row and column to find the first occurrence of the piece.
    for (int loopOneRow = totalRows-1; loopOneRow >= 0; loopOneRow--) {
        for (int loopOneColumn = 0; loopOneColumn < totalColumns; loopOneColumn++) {
            if (board[loopOneRow][loopOneColumn] == piece) { // Check if the current position contains the piece.
                //Check if any of the perpendicular cells has the same piece.
                    numOfConsecutivePieces = 1; // Start counting consecutive pieces.
                    //Iterate through each diagonal cell.
                    for (int loopThreeRow = loopOneRow - 1, loopThreeColumn = loopOneColumn + 1; loopThreeRow >= 0
                            && loopThreeColumn < totalColumns; loopThreeRow--, loopThreeColumn++) {
                        if (board[loopThreeRow][loopThreeColumn] == piece) { //Check if the current cell has the same piece.
                            numOfConsecutivePieces++;  // Increment the count of consecutive pieces.
                            if (numOfConsecutivePieces >= length) { // Check if the length is met.
                                    return true; // A win is found, return true

                            }
                        } else
                            numOfConsecutivePieces = 0; // Reset the count if no match is found.
                    }
            }
        }
    }
    return false; // No winning sequence found.
}

}
