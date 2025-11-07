package Chapter_1;

import java.util.Arrays;

public class NQueensIterative {
    public static void solveNQueens(int n) {
        int[] queens = new int[n];  // queens[row] = column
        int row = 0;
        Arrays.fill(queens, -1);

        while (row >= 0) {
            queens[row]++;

            while (queens[row] < n && !isSafe(queens, row)) {
                queens[row]++;
            }

            if (queens[row] < n) {
                if (row == n - 1) {
                    printSolution(queens);
                } else {
                    row++;  // go to next row
                    queens[row] = -1;  // reset column
                }
            } else {
                row--;  // backtrack
            }
        }
    }

    private static boolean isSafe(int[] queens, int row) {
        for (int i = 0; i < row; i++) {
            if (queens[i] == queens[row] || Math.abs(queens[i] - queens[row]) == row - i)
                return false;
        }
        return true;
    }

    private static void printSolution(int[] queens) {
        for (int row = 0; row < queens.length; row++) {
            for (int col = 0; col < queens.length; col++) {
                System.out.print(queens[row] == col ? "Q " : ". ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        solveNQueens(4);
    }
}
