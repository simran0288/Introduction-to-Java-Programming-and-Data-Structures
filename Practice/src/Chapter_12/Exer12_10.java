package Chapter_12;

public class Exer12_10 {
    public static void main(String[] args) {
        try {
            int[] array = new int[Integer.MAX_VALUE];
            System.out.println("Success");
        } catch (OutOfMemoryError e) {
            System.out.println("Out of memory error \"" + e.getMessage()+"\"");
        }
    }
}
