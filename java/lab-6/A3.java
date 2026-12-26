import java.util.Scanner;

// Account class
class Account {
    private int accNum;
    private String accType;
    private double balance;

    // Getter and Setter methods
    public int getAccNum() {
        return accNum;
    }

    public void setAccNum(int accNum) {
        this.accNum = accNum;
    }

    public String getAccType() {
        return accType;
    }

    public void setAccType(String accType) {
        this.accType = accType;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Method to display account details
    public void displayAccount() {
        System.out.println("Account Number: " + accNum);
        System.out.println("Account Type: " + accType);
        System.out.println("Balance: " + balance);
        System.out.println("---------------------------");
    }
}

// BankDemo class
public class A3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create array of 3 accounts
        Account[] accounts = new Account[3];

        // Input details for each account
        for (int i = 0; i < accounts.length; i++) {
            accounts[i] = new Account();

            System.out.println("Enter details for Account " + (i + 1));

            System.out.print("Enter Account Number: ");
            int accNum = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter Account Type (Savings/Current): ");
            String accType = sc.nextLine();

            System.out.print("Enter Balance: ");
            double balance = sc.nextDouble();

            // Assign values using setters
            accounts[i].setAccNum(accNum);
            accounts[i].setAccType(accType);
            accounts[i].setBalance(balance);

            System.out.println();
        }

        // Display details of all accounts
        System.out.println("----- Account Details -----");
        for (Account acc : accounts) {
            acc.displayAccount();
        }

        sc.close();
    }
}