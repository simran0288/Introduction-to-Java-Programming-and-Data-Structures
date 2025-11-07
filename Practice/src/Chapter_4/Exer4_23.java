package Chapter_4;
import java.util.Scanner;

public class Exer4_23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter employee’s name: ");
        String name = sc.nextLine();
        System.out.println("Enter number of hours worked in a week: ");
        double hours = sc.nextDouble();
        System.out.println("Enter hourly pay rate: ");
        double payRate = sc.nextDouble();
        System.out.println("Enter federal tax withholding rate: ");
        double federalTaxRate = sc.nextDouble();
        System.out.println("Enter state tax withholding rate: ");
        double stateTaxRate = sc.nextDouble();
        double grossPay = hours * payRate;
        double federal = grossPay * federalTaxRate;
        double state = grossPay * stateTaxRate;
        double takeAway = grossPay  - state - federal;
        double deductioins = federal + state;
        System.out.println("Employee Name: "+name);
        System.out.println("Hours Worked: "+hours);
        System.out.println("Pay Rate: $"+payRate);
        System.out.println("Gross Pay: $"+grossPay);
        System.out.println("Deductions: ");
        System.out.printf("          Federal Withholding (%.1f%%) : %.2f%n", federalTaxRate*100, federal);
        System.out.printf("          State Withholding (%.1f%%) : %.2f%n", stateTaxRate*100, state);
        System.out.printf("          Total Deduction: $%.2f%n", deductioins);
        System.out.println("Net pay : $"+takeAway);
    }
}
