package Chapter_2;

import java.util.Scanner;

public class Exer2_11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the number of years: ");
        int years = input.nextInt();
        int daysInYear = 365;
        int currentPopulation = 312032486;
        int secondsInYear = 86400 * daysInYear;
        double birthInYear = secondsInYear / 7.0;
        double deathInYear = secondsInYear / 13.0;
        double immigrantsPerYear = secondsInYear / 45.0;
        double populationIncreasePerYear =  birthInYear -  deathInYear +  immigrantsPerYear;
        double newPopulation = currentPopulation + (years * populationIncreasePerYear);
        int newPopulationAsInt = (int) newPopulation;
        System.out.println("The population after " + years + " years is: " + newPopulationAsInt);
    }
}
