package Chapter_7;

public class Exer7_21 {
    public static void main(String[] args) {
        int length = args.length;
        int[] array = new int[length];
        for (int i = 0; i < length; i++){
            array[i] = Integer.parseInt(args[i]);
        }
        System.out.println(sum(array));
    }
    public static int sum(int... x){
        int length = x.length;
        int sum = 0;
        for (int i = 0; i < length; i++){
            sum += x[i];
        }
        return sum;
    }
}
