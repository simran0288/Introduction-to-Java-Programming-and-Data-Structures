package Chapter_11;

import java.util.ArrayList;
import java.util.Arrays;


public class Exer11_19 {
    public static void main(String[] args) {
        ArrayList<Double> weights = new ArrayList<>(Arrays.asList(7.0, 3.0, 2.0, 3.0, 5.0, 8.0));
        ArrayList<ArrayList<Double>> list = containers(weights);
        System.out.println(toString1(list));
    }
    public static ArrayList<ArrayList<Double>> containers(ArrayList<Double> weights){
        double max = 10.0;
        ArrayList<ArrayList<Double>> containers = new ArrayList<>();
        for (int i = 0; i < weights.size(); i++){
            double weight = weights.get(i);
            if (containers.isEmpty()){
                ArrayList<Double> l1 = new ArrayList<>();
                l1.add(weight);
                containers.add(l1);
            }
            else{
                boolean done = false;
                for (int j = 0; j < containers.size() && !done; j++) {
                    if ((sum(containers.get(j)) + weight <= max)) {
                        containers.get(j).add(weight);
                        done = true;
                    }
                }
                if (!done){
                    ArrayList<Double> l1 = new ArrayList<>();
                    l1.add(weight);
                    containers.add(l1);
                }
            }
        }
        return containers;
    }
    public static String toString1(ArrayList<ArrayList<Double>> array){
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < array.size(); i++){
            output.append("Container "+(i+1) +" contains objects with weight ");
            for (int j = 0; j < array.get(i).size(); j++){
                output.append(array.get(i).get(j)+" ");
            }
            output.append("\n");
        }
        return output.toString();
    }

    public static double sum(ArrayList<Double> list){
        double sum = 0;
        for (Double num: list){
            sum += num;
        }
        return sum;
    }
}
