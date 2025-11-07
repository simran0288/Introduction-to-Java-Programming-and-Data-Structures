package Chapter_11;
import java.util.ArrayList;
import java.util.Scanner;

public class Exer11_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> array = new ArrayList<>();
        for (int i = 0; i < 10; i++){
            array.add(sc.nextInt());
        }
        removeDuplicate(array);
        System.out.println(array);
    }

    public static void removeDuplicate(ArrayList<Integer> list){
        ArrayList<Integer> temp = new ArrayList<>();
        for (int i = 0; i < list.size(); i++){
            if (!temp.contains(list.get(i))){
                temp.add(list.get(i));
            }
        }
        list.clear();
        list.addAll(temp);


//        ArrayList<Integer> indices = new ArrayList<>();
//        for (int i = 0; i < list.size() - 1; i++){
//            for (int j = i + 1; j < list.size(); j++){
//                if (list.get(i).equals(list.get(j)))
//                    indices.add(j);
//            }
//        }
//        int numOfElementsRemoved = 0;
//        for (int index: indices){
//            list.remove(index - numOfElementsRemoved);
//            numOfElementsRemoved++;
//        }
    }
}
