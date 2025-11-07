package Chapter_11;

import java.util.ArrayList;
import java.util.Objects;

public class Exer11_17 {
    public static void main(String[] args) {
        System.out.println(smallestNum(1500));
    }
    public static int smallestNum(int m){
        ArrayList<Integer> divisors = new ArrayList<>();
        int quotient = m;
        while (quotient != 1){
            boolean divides = false;
            for (int i = 2; i <= quotient  && !divides; i++){
                if (quotient % i == 0){
                    quotient = quotient / i;
                    divisors.add(i);
                    divides = true;
                }
            }
        }
        ArrayList<Integer> oddDivisors = new ArrayList<>();
        ArrayList<Integer> done = new ArrayList<>();
        for (int i = 0; i < divisors.size() ; i++){
            int count = 1;
            if (i < divisors.size() - 1){

                if (!done.contains(divisors.get(i))){
                    for (int j = i+1; j < divisors.size(); j++){
                        if (Objects.equals(divisors.get(i), divisors.get(j))){
                            count++;
                        }
                    }
                    if (!(count % 2 == 0)){
                        oddDivisors.add(divisors.get(i));
                    }
                }
            }
            else if (i == divisors.size() - 1){
                if (!done.contains(divisors.get(i))){
                    oddDivisors.add(divisors.get(i));
                }
            }
            done.add(divisors.get(i));
        }
        int output = 1;
        for (int ogg: oddDivisors)
            output *= ogg;
        return output * m;
    }
}
