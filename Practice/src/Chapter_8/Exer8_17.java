package Chapter_8;

import java.util.Arrays;
import java.util.Scanner;

public class Exer8_17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length = 6;
        int limit = 201;
        double[] balance = new double[length];
        double[][] bank0 = {{1, 100.5}, {4, 320.5}};
        double[][] bank1 = {{2, 40}, {3, 85}};
        double[][] bank2 = {{0, 125}, {3, 75}};
        double[][] bank3 = {{0, 125}};
        double[][] bank4 = {{2, 125}};
        int[] bankrupters = new int[length];
        for (int i = 0; i < length; i++){
            bankrupters[i] = -1;
        }
        double[][][] borrowers = new double[length][length][2];
        for (int i = 0; i < length; i++){
            balance[i] = sc.nextDouble();
            int numOfBorrowers = sc.nextInt();
            for (int j = 0; j < numOfBorrowers; j++ ){
                borrowers[i][j][0] = sc.nextInt();
                borrowers[i][j][1] = sc.nextDouble();
            }
        }
        sc.close();
        boolean noAddedNew = false;
        while (!noAddedNew){
            noAddedNew = true;
            for (int i = 0; i < length; i++){
                double amount = balance[i];
                double[][] m = borrowers[i];
                boolean found = false;
                if (bankrupt(limit, amount, m, bankrupters)){
                    for (int k = 0; k < length; k++){
                        if (bankrupters[k] == i)
                            found = true;}
                    if (!found){
                    bankrupters[i] = i;
                    noAddedNew = false;}
                }
            }
        }
        System.out.println(Arrays.toString(bankrupters));

    }
    public static double totalAssets(double balance, double[][] m){
        double totalAssets  = balance;
        for (int i = 0; i < m.length; i++){
            totalAssets += m[i][1];
        }
        return totalAssets;
    }
    public static double totalAssestsIfBorrowerBankrupt(double balance, int[] bankruptBankNumber, double[][] m){
        for (int i = 0; i < m.length; i++){
            for (int j = 0; j < bankruptBankNumber.length; j++){
                if (m[i][0] == bankruptBankNumber[j])
                    m[i][1] = 0;
            }
        }
        double totalAssets = totalAssets(balance, m);
        return totalAssets;
    }
    public static boolean bankrupt(double limit, double balance, double[][] m, int[] bankruptBankNumber){
        if (totalAssestsIfBorrowerBankrupt(balance, bankruptBankNumber , m) < limit)
            return true;
        return false;
    }
}
