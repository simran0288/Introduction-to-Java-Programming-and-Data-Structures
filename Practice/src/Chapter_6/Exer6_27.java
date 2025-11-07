package Chapter_6;

public class Exer6_27 {
    public static void main(String[] args) {
        int count = 0;
        int columnCount = 0;
        for (int i = 10; count < 100; i++) {
            int reversed = reverse(i);
            if (reversed != i) {
                if (isPrime(i) && isPrime(reversed)) {
                    count++;
                    if (columnCount < 10) {
                        System.out.print(i + " ");
                        columnCount++;
                    } else {
                        System.out.print("\n" + i + " ");
                        columnCount = 1;
                    }
                }
            }
        }
    }
    public static int reverse(int x) {
        int remainder = x % 10;
        int quotient = x / 10;
        StringBuilder s = new StringBuilder();
        s.append(remainder);
        while (quotient != 0) {
            remainder = quotient % 10;
            quotient = quotient / 10;
            s.append(remainder);
        }
        int reverse = Integer.parseInt(s.toString());
        return reverse;
    }
    public static boolean isPrime(int x) {
        for (int i = 2; i <= x / 2; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }
}
