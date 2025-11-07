package Chapter_11;

import java.util.ArrayList;
import java.util.Arrays;

public class Exer11_7 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        shuffle(list);
        System.out.println(list);
    }
    public static void shuffle(ArrayList<Integer> list){
        for (int i = list.size() - 1; i > 0; i--){
            int random = (int) (Math.random()*(i+1));
            int temp = list.get(i);
            list.set(i, list.get(random));
            list.set(random, temp);
        }
    }
}
