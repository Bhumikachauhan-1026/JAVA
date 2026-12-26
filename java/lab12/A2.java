class ASB extends Exception{
    public ASB( String message){
        super(message);
    }
}
class Account{
    private double balance;
    private double minimumBalance;

    public Account(double initialBalance, double minimumBalance) {
        this.balance = initialBalance;
        this.minimumBalance = minimumBalance;
    }
public void deposit(double amount){
    balance +=amount;
    System.out.println("Deposited: " + amount + " | Current Balance: " + balance);
}
public void withdraw(double amount) throws ASB{
        if (balance - amount < minimumBalance) {
           throw new ASB("Withdrawal denied! Minimum balance requirement not met. Current Balance: " + balance);
        } 
        else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | Current Balance: " + balance);
        }
    }
    public double getBalance(){
        return balance;
    }
}
public class A2 {
    public static void main(String[] args) {
        Account account = new Account(5000, 1000);
        account.deposit(2000);
        try {
            account.withdraw(3000);  
            account.withdraw(4000);  
        } 
        catch (ASB e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
        System.out.println("Final Balance: " + account.getBalance());
    }
}
