import java.util.Scanner;

class BankAccount {
    int accountNo;
    double balance;

    private static String bankName;
    private static double interestRate;

    public BankAccount(int accountNo, double balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }

    public static void setBankName(String name) {
        bankName = name;
    }

    public static String getBankName() {
        return bankName;
    }

    public static void setInterestRate(double rate) {
        interestRate = rate;
    }

    public static double getInterestRate() {
        return interestRate;
    }

    public void displayDetails() {
        System.out.println("Account No: " + accountNo);
        System.out.println("Balance: " + balance);
        System.out.println("Bank Name: " + bankName);
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

public class A3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bank Name: ");
        String name = sc.nextLine();
        BankAccount.setBankName(name);

        System.out.print("Enter Interest Rate: ");
        double rate = sc.nextDouble();
        BankAccount.setInterestRate(rate);

        BankAccount[] accounts = new BankAccount[3];

        for (int i = 0; i < accounts.length; i++) {
            System.out.println("\nEnter details for Account " + (i + 1));
            System.out.print("Enter Account Number: ");
            int accNo = sc.nextInt();
            System.out.print("Enter Balance: ");
            double bal = sc.nextDouble();

            accounts[i] = new BankAccount(accNo, bal);
        }

        System.out.println("\nBank Account Details");
        for (BankAccount acc : accounts) {
            acc.displayDetails();
        }

        sc.close();
    }
}
