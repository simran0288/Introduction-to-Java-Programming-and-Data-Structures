package Chapter_5;
public class Exer5_11 {
        public static void main(String[] args) {
            String output = "";
            int length = 0;
            for (int i = 100; i <= 200; i++){
                if (i%5 == 0 ^ i % 6 == 0){
                    if (length < 10){
                        System.out.print(i + " ");
                        length++;
                    }
                    else{
                        System.out.print("\n"+i+" ");
                        length = 1;
                    }
                }
            }
        }
    }
