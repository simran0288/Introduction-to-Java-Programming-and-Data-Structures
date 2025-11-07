package Chapter_11;
import java.util.ArrayList;
public class Exer11_4 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(100);
        list.add(90);
        list.add(80);
        list.add(70);
        list.add(290);
        list.add(60);
        list.add(50);
        list.add(20);
        System.out.println(max(list));
    }

    public static Integer max(ArrayList<Integer> list){
        if (list == null || list.isEmpty())
            return null;
        int max = list.get(0);
        for (int i = 1 ; i < list.size(); i++){
            if (list.get(i) > max){
                max = list.get(i);
            }
        }
        return max;
    }
}
