package Chapter_6;

public class Exer6_8 {
    public static void main(String[] args) {
        System.out.println("Celsius     Fahrenheit     |     Fahrenheit     Celsius");
        System.out.println("-------------------------------------------------------");
        for (double i = 40.0, j = 120.0; i >= 31.0 && j >= 30.0 ;i--,j-=10 ){
            System.out.printf("%-12.1f %-10.1f     |     %-10.1f     %-7.2f%n", i, celsiusToFahrenheit(i), j , fahrenheitToCelsius(j));
        }

    }
    public static double celsiusToFahrenheit(double celsius){
        double fahrenheit = (celsius * 9.0/5) + 32;
        return fahrenheit;
    }
    public static double fahrenheitToCelsius(double fahrenheit){
        double celsius = (fahrenheit - 32) * 5.0/9;
        return celsius;
    }

}
