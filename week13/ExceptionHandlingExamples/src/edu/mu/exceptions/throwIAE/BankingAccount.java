package edu.mu.exceptions.throwIAE;

public class BankingAccount {

	private int balance;
	
	public BankingAccount(int balance) {
		if (balance < 0) {
			throw new IllegalArgumentException("Balance cannot be negative");
		}
		this.balance = balance;
	}
	
	public void deposit(int amount) {
		this.balance = balance + amount;
	}
	
	public void withdraw(int amount) {
		if (balance - amount < 0) {
			throw new IllegalArgumentException("Balance cannot be negative");
		}
		this.balance = balance - amount;
	}
	
	public int getBalance() {
		return balance;
	}
	
	public static void main(String[] args) {
		BankingAccount ba = new BankingAccount(0);
		System.out.println(ba.getBalance());
		ba.deposit(100);
		ba.withdraw(150);
		System.out.println(ba.getBalance());
	}	
	
}
