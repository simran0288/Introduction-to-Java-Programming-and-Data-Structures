package Chapter_8;

import java.util.Arrays;

public class Exer8_4 {
    public static void main(String[] args) {
        int[][] array = {{2,4,3,4,5,8,8},{7,3,4,3,3,4,4},{3,3,4,3,3,2,2},{9,3,4,7,3,4,1}};
        int[][] output1 = totalHours(array);
        int[][] output2 = decreasingOrder(output1);
        System.out.println(Arrays.deepToString(output2));
    }
    public static int[][] totalHours(int[][] weeklyHours){
        int[][] totalHours = new int[weeklyHours.length][2];
        for (int i = 0; i < weeklyHours.length; i++){
            int hours = 0;
            for (int j = 0; j < weeklyHours[i].length; j++){
                hours += weeklyHours[i][j];
                totalHours[i][0] = i;
                totalHours[i][1] = hours;
            }
        }
        return totalHours;
    }
    public static int[][] decreasingOrder(int[][] array){
        for (int i = 0; i < array.length; i++){
            int current = array[i][1];
            for (int j = i + 1; j < array.length; j++){
                if (array[j][1] > current){
                    int currentRow = array[i][0];
                    array[i][0] = array[j][0];
                    array[i][1] = array[j][1];
                    array[j][0] = currentRow;
                    array[j][1] = current;
                }
            }
        }
        return array;
    }
}
