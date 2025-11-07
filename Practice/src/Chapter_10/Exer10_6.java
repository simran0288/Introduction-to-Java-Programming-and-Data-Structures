package Chapter_10;

public class Exer10_6 {
    public static void main(String[] args) {
        StackOfIntegers primes = new StackOfIntegers();
        for (int i = 2; i < 120; i++){
            if (MyInteger.isPrime(i)){
                primes.push(i);
            }
        }
        for (int j = primes.getSize() - 1; j >= 0; j--){
            System.out.print(primes.pop()+" ");
        }
    }
}
