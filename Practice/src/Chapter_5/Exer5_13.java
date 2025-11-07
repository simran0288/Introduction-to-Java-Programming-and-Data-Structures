package Chapter_5;
public class Exer5_13 {
    public static void main(String[] args) {
        int n = 0;
        while (n * n * n < 12000)
            n++;
        n = n-1;
        System.out.println(n);
    }
}
