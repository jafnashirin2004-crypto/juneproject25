package ClassWorkOops;
abstract class BankAccount {
    protected double balance;
    
    BankAccount(double balance) {
        this.balance = balance;
    }   
        abstract void deposit(double amount);
        abstract void withdraw(double amount);
        
        void displayBalance() {
            System.out.println("Current Balance: $" + balance);
        }
    }
    class SavingsAccount extends BankAccount {

        SavingsAccount(double balance) {
            super(balance);
        }

        @Override
        void deposit(double amount) {
            balance += amount;
            System.out.println("Deposited $" + amount + " to Savings Account.");
        }

        @Override
        void withdraw(double amount) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println("Withdrew $" + amount + " from Savings Account.");
            } else {
                System.out.println("Insufficient balance in Savings Account!");
            }
        }
    }

    // CurrentAccount class
    class CurrentAccount extends BankAccount {

        CurrentAccount(double balance) {
            super(balance);
        }

        @Override
        void deposit(double amount) {
            balance += amount;
            System.out.println("Deposited $" + amount + " to Current Account.");
        }

        @Override
        void withdraw(double amount) {
            // Current accounts may allow overdraft of 500
            if (amount <= balance + 500) {
                balance -= amount;
                System.out.println("Withdrew $" + amount + " from Current Account.");
            } else {
                System.out.println("Withdrawal exceeds limit in Current Account!");
            }
        }
    }
public class AbstractCklass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        SavingsAccount sa = new SavingsAccount(1000);
        sa.deposit(500);
        sa.withdraw(300);
        sa.displayBalance();

        System.out.println();
        CurrentAccount ca = new CurrentAccount(2000);
        ca.deposit(1000);
        ca.withdraw(2500); 
        ca.displayBalance();



	}

}
