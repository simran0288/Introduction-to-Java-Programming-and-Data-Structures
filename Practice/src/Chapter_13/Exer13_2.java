package Chapter_13;

import java.util.ArrayList;
import java.util.Collections;

public class Exer13_2 {
    public static void main(String[] args) {
        ArrayList<Number> list = new ArrayList<>();
        for (int i = 0; i < 100; i++) list.add(i);

        System.out.println(list);
        System.out.println("Shuffling list...");
        shuffle(list);
        System.out.println(list);
        shuffle2(list);
        System.out.println(list);
    }

    public static void shuffle(ArrayList<Number> list) {
        int size = list.size();
        for (int i = 0; i < size - 1; i++) {
            int random = i + (int) (Math.random() * (size - i));
            Number temp = list.get(i);
            list.set(i, list.get(random));
            list.set(random, temp);
        }
    }
    //Alternate way
    public static void shuffle2(ArrayList<Number> list) {
        Collections.shuffle(list);
    }
}
