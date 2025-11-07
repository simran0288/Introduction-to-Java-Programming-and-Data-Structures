
package Chapter_1;
/** Population Projection
 * One birth every 7 seconds.
 * One death every 13 seconds.
 * One new immigrant every 45 seconds.
 * Current US population is 312,032,486.
 * One year has 365 days.
 * This program will display the population for each of next five years.
 */

public class Exer1_11 {
    public static void main(String[] args){
        int daysInYear = 365;
        int currentPopulation = 312032486;
        int secondsInYear = 86400 * daysInYear;
        double birthInYear = secondsInYear / 7.0;
        double deathInYear = secondsInYear / 13.0;
        double immigrantsPerYear = secondsInYear / 45.0;
        int populationIncreasePerYear = (int) birthInYear - (int) deathInYear + (int) immigrantsPerYear;
        int populationAfterOneYear = currentPopulation + populationIncreasePerYear;
        System.out.println("Population after one year = " + populationAfterOneYear);

        int populationAfterTwoYears = populationAfterOneYear + populationIncreasePerYear;
        System.out.println("Population after two years = " + populationAfterTwoYears);

        int populationAfterThreeYears = populationAfterTwoYears + populationIncreasePerYear;
        System.out.println("Population after three years = " + populationAfterThreeYears);

        int populationAfterFourYears = populationAfterThreeYears + populationIncreasePerYear;
        System.out.println("Population after four years = " + populationAfterFourYears);

        int populationAfterFiveYears = populationAfterFourYears + populationIncreasePerYear;
        System.out.println("Population after five years = " + populationAfterFiveYears);

    }
}
