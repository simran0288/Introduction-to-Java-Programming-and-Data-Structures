package Chapter_11;
import java.util.ArrayList;
import java.util.Arrays;

public class Exer11_14 {
    public static void main(String[] args) {
        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(3, 5, 45, 4, 3));
        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(3, 33,51,5,4,13));
        System.out.println(union(list1, list2));
    }

    public static ArrayList<Integer> union( ArrayList<Integer> list1, ArrayList<Integer> list2){
        ArrayList<Integer> output = new ArrayList<>();
        output.addAll(list1);
        output.addAll(list2);
        return output;
    }
}
