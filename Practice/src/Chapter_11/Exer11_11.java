package Chapter_11;

import java.util.ArrayList;
import java.util.Scanner;

public class Exer11_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> array = new ArrayList<>();
        for (int i = 0; i < 5; i++){
            array.add(sc.nextInt());
        }
        sort(array);
        System.out.println(array);
    }

    public static void sort(ArrayList<Integer> output){
        for (int i = 0; i < output.size() - 1; i++){
            for (int j = i + 1; j < output.size(); j++) {
                if (output.get(i) > output.get(j)) {
                    int temp = output.get(i);
                    output.set(i, output.get(j));
                    output.set(j, temp);
                }
            }
        }
    }
}

