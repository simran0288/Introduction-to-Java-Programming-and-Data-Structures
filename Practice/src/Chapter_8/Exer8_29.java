package Chapter_8;

import java.util.Scanner;

public class Exer8_29 {
    public static void main(String[] args) {
        System.out.println("Enter a 3-by3 matrix: ");
        Scanner sc = new Scanner(System.in);
        double[][] m1 = new double[3][3];
        for (int i = 0; i < 3; i++){
            for (int j = 0; j <3 ; j++){
                m1[i][j] = sc.nextDouble();
            }
        }
        System.out.println("Enter a 3-by3 matrix: ");
        double[][] m2 = new double[3][3];
        for (int i = 0; i < 3; i++){
            for (int j = 0; j <3 ; j++){
                m2[i][j] = sc.nextDouble();
            }
        }
        System.out.println(equals(m1, m2));
    }
    public static boolean equals(double[][] m1, double[][] m2){
        if (m1.length != m2.length)
            return false;
        if (m1[0].length != m2[0].length)
            return false;
        for (int i = 0; i < m1.length; i++) {
            for (int j = 0; j < m1[i].length; j++) {
                boolean found = false;
                for (int k = 0; k < m1.length; k++) {
                    for (int n = 0; n < m1[i].length; n++) {
                if (m1[i][j] == m2[k][n])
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
