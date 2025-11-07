package ClassWorkOops;
class Bank_Account {
	private String account_Number;
    private double balance;
    public String getAccount_Number() {
        return account_Number;
    }
    public void setAccount_Number(String account_Number) {
        this.account_Number = account_Number;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance amount!");
        }
    } 
public void display() {
    System.out.println("Account Number: " + account_Number);
    System.out.println("Balance: $" + balance);
}
}
public class BankDetailsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Bank_Account account = new Bank_Account();
		 account.setAccount_Number("ACC12345");
	        account.setBalance(1500.50);
	        System.out.println("Bank Account Details:");
	        account.display();
	        System.out.println("\nAccessing individual details using getters:");
	        System.out.println("Account Number: " + account.getAccount_Number());
	        System.out.println("Balance: $" + account.getBalance());
	    


	}

}
