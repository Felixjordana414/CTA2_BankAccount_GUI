package bank_gui;

public class BankAccount{
	
	private double balance;
	
	public BankAccount(double initialBalance) {
		if (initialBalance < 0) {
			throw new IllegalArgumentException(
				"Initial balance cannot be negative."
			);
		}
		balance = initialBalance;
	}
	
	public void deposit(double amount) {
		if(amount <= 0) {
			throw new IllegalArgumentException(
				"Your deposit must be greater than zero."
			);
		}
		
		balance += amount;
	}
	
	public void withdraw(double amount) {
		if(amount <= 0) {
			throw new IllegalArgumentException(
				"Your withdrawal amount must be greater than zero."
			);
		}
			
		if(amount > getBalance()) {
			throw new IllegalArgumentException(
				"Insufficient funds."	
			);
		}
		
		balance -= amount;
	}
	
	public double getBalance() {
		return balance;
	}
}