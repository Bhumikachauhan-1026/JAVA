//scan basic salary from user
//HRA 20% , DA 10%
//calculate gross salary

import java.util.Scanner;

public class Gross{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input basic salary
        System.out.print("Enter Basic Salary: ");
        double basicSalary = sc.nextDouble();

        // Input allowances
        System.out.print("Enter Allowances: ");
        double allowances = sc.nextDouble();

        // Input deductions
        System.out.print("Enter Deductions: ");
        double deductions = sc.nextDouble();

        // Calculate gross salary
        double grossSalary = basicSalary + allowances - deductions;

        // Display result
        System.out.println("Gross Salary = " + grossSalary);

        sc.close();
    }
}