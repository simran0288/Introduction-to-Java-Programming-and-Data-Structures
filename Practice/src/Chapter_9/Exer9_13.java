package Chapter_9;

import java.util.Scanner;

public class Exer9_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();
        double[][] array = new double[rows][cols];
        System.out.println("Enter the values for the 2D array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                array[i][j] = sc.nextDouble();
            }
        }
        Location object1 = Location.locateLargest(array);
        System.out.println("The largest element is " + object1.maxValue + " at location (" + object1.row + ", " + object1.column + ")");
    }
}
class Location{
    public int row;
    public int column;
    public double maxValue;
    public Location(int row, int column, double maxValue){
        this.row = row;
        this.column = column;
        this.maxValue = maxValue;
    }
    public static Location locateLargest(double[][] a){
        double max = 0;
        int row = 0;
        int column = 0;
        for (int i = 0; i < a.length; i++){
            for (int j = 0; j < a[i].length; j++){
                if (a[i][j] > max){
                    max = a[i][j];
                    row = i;
                    column = j;
                }
            }
        }
        return new Location(row, column, max);
    }
}