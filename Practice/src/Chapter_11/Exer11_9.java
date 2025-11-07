package Chapter_11;

import java.util.ArrayList;

public class Exer11_9 {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> array = randomArray(5);
        System.out.println(array);
        System.out.println(largestRows(array));
        System.out.println(largestColumns(array));

    }
    public static ArrayList<ArrayList<Integer>> randomArray(int size){
        ArrayList<ArrayList<Integer>> array = new ArrayList<>();
        for (int i = 0; i < size; i++){
            ArrayList<Integer> arr = new ArrayList<>();
            for (int j = 0; j < size; j++){
                arr.add((int) (Math.random() * 2));
            }
            array.add(arr);
        }
        return array;
    }
    public static ArrayList<Integer> largestRows(ArrayList<ArrayList<Integer>> array){
        ArrayList<Integer> rows = new ArrayList<>();
        int max = 0;
        for (int i = 0; i < array.size(); i++){
            int ones = 0;
            for (int j = 0; j < array.size(); j++){
                if (array.get(i).get(j) == 1)
                    ones++;
            }
            if (ones > max)
                max = ones;
        }
        for (int i = 0; i < array.size(); i++){
            int ones = 0;
            for (int j = 0; j < array.size(); j++){
                if (array.get(i).get(j) == 1)
                    ones++;
            }
            if (ones == max)
                rows.add(i);
        }
        return rows;
    }
    public static ArrayList<Integer> largestColumns(ArrayList<ArrayList<Integer>> array){
        ArrayList<Integer> columns = new ArrayList<>();
        int max = 0;
        for (int i = 0; i < array.size(); i++){
            int ones = 0;
            for (int j = 0; j < array.size(); j++){
                if (array.get(j).get(i) == 1)
                    ones++;
            }
            if (ones > max)
                max = ones;
        }
        for (int i = 0; i < array.size(); i++){
            int ones = 0;
            for (int j = 0; j < array.size(); j++){
                if (array.get(j).get(i) == 1)
                    ones++;
            }
            if (ones == max)
                columns.add(i);
        }
        return columns;
    }
}
