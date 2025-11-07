package Chapter_8;

import java.util.Scanner;

public class Exer8_24 {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter sudoku solution: ");
//        int[][] solution = new int[9][9];
//        for (int i  =0; i < 9; i++){
//            for ( int j = 0; j< 9; j++){
//                solution[i][j] = sc.nextInt();
//            }
//        }
        int[][] solution = {{5, 3, 4, 6, 7, 8, 9, 1, 2},
                {6, 7, 2, 1, 9, 5, 3, 4, 8}, {1, 9, 8, 3, 4, 2, 5, 6, 7}, {8, 5, 9, 7, 6, 1, 4, 2, 3}, {4, 2, 6, 8, 5, 3, 7, 9, 1}, {7, 1, 3, 9, 2, 4, 8, 5, 6}, {9, 6, 1, 5, 3, 7, 2, 8, 4}, {2, 8, 7, 4, 1, 9, 6, 3, 5}, {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };
        System.out.println(checkIntInSmallBox(solution)&&checkIntInCol(solution)&&checkIntInRow(solution));
    }
    public static boolean checkIntInRow(int[][] sudoku) {
        for (int number = 1; number <= 9; number++) {
            for (int i = 0; i < 9; i++) {
                boolean found = false;
                for (int j = 0; j < 9; j++) {
                    if (sudoku[i][j] == number)
                        found = true;
                }
                if (!found)
                    return false;
            }
        }
        return true;
    }
    public static boolean checkIntInCol(int[][] sudoku) {
        for (int number = 1; number <= 9; number++) {
            for (int i = 0; i < 9; i++) {
                boolean found = false;
                for (int j = 0; j < 9; j++) {
                    if (sudoku[j][i] == number)
                        found = true;
                }
                if (!found)
                    return false;
            }
        }
        return true;
    }
    public static boolean checkIntInSmallBox(int[][] sudoku) {
        int[][] indices = {{0, 0}, {0, 3}, {0, 6}, {3, 0}, {3, 3}, {3, 6}, {6, 0}, {6, 3}, {6, 6}};
        for (int number = 1; number <= 9; number++) {
            for (int j = 0; j < 9; j += 3) {
                boolean found = false;
                for (int k = indices[j][0]; k < indices[j][0] + 3; k++) {
                    for (int i = indices[j][1]; i < indices[j][1] + 3; i++) {
                        if (sudoku[k][i] == number)
                            found = true;
                    }
                }
                if (!found)
                    return false;
            }
        }
        return true;
    }
}


