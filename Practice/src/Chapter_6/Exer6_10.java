package Chapter_6;

public class Exer6_10 {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 1; i < 10000; i++) {
            if (isPrime(i)) {
                //System.out.println(i );
                count += 1;
            }
        }
        System.out.println("The number of prime numbers less than 10000 is: " + count);
    }
    public static boolean isPrime(int number){
        for (int i = 2; i < number; i++){
            if (number % i == 0){
                return false;
            }
        }
        return true;

    }
}
