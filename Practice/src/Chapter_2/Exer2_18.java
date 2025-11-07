package Chapter_2;
public class Exer2_18 {
    public static void main(String[] args) {
        System.out.println("    a     b    pow(a,b)");
        int a = 1;
        int b = 2;
        int c = (int) Math.pow(a , b);
        System.out.printf("%5d %5d %5d%n",a,b,c);
        a += 1;
        b += 1;
        c = (int) Math.pow(a , b);
        System.out.printf("%5d %5d %5d%n",a,b,c);
        a += 1;
        b += 1;
        c = (int) Math.pow(a , b);
        System.out.printf("%5d %5d %6d%n",a,b,c);
        a += 1;
        b += 1;
        c = (int) Math.pow(a , b);
        System.out.printf("%5d %5d %8d%n",a,b,c);
        a += 1;
        b += 1;
        c = (int) Math.pow(a , b);
        System.out.printf("%5d %5d %9d%n",a,b,c);

    }
}
