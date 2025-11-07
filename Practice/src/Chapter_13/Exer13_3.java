package Chapter_13;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Exer13_3 {
    public static void main(String[] args) {
        ArrayList<Number> numbers = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            numbers.add(i);
        }
        Exer13_2.shuffle(numbers);
        System.out.println(numbers);
        sort(numbers);
        System.out.println(numbers);

    }

    public static void sort(ArrayList<Number> list){
        Comparator<Number> com = new Comparator<Number>() {
            @Override
            public int compare(Number o1, Number o2) {
                if (o1.doubleValue() > o2.doubleValue()){
                    return 1;
                } else if (o1.doubleValue() == o2.doubleValue()) {
                    return 0;

                }
                return -1;
            }
        };
        list.sort(com);
    }
}
