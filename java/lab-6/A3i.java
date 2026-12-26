import java.util.Scanner;

class BankAccount {
    private int acc_no;
    private double balance;
    private int pin;

    // Constructor to initialize values
    public BankAccount(int acc_no, double balance, int pin) {
        this.acc_no = acc_no;
        this.balance = balance;
        this.pin = pin;
    }

    // Getter methods
    public int getAccNo() {
        return acc_no;
    }

    public double getBalance() {
        return balance;
    }

    // Setter methods
    public void setAccNo(int acc_no) {
        this.acc_no = acc_no;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    // Method to validate account number and pin
    public boolean validate(int acc_no, int pin) {
        return this.acc_no == acc_no && this.pin == pin;
    }
}

public class A3i {
    public static void main(String[] args) {
        // Create a BankAccount object with initial values
        BankAccount account = new BankAccount(12345, 5000.75, 4321);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        int enteredAccNo = sc.nextInt();

        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        // Validate account number and PIN
        if (account.validate(enteredAccNo, enteredPin)) {
            System.out.println("Account Number: " + account.getAccNo());
            System.out.println("Balance: " + account.getBalance());
        } else {
            System.out.println("Invalid PIN");
        }

        sc.close();
    }
}