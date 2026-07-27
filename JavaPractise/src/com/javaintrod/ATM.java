package com.javaintrod;

public class ATM {
	static String bankName = "State Bank";
	int accountNumber;
	int balance;

	void deposite() {
		int a= 500;
		// System.out.println("amount from " + amount);
		System.out.println("Deposite: " + (balance+a));
	}

	void withdraw() {
		// int amount = balance;
		int b = 1000;
		System.out.println("Withdraw: " + (balance-b));
	}

	void checkbalance() {
		System.out.println("Bank Name: " + bankName);
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Balance: " + balance);
	}

	public static void main(String[] args) {
		ATM account1 = new ATM();
		account1.accountNumber = 1073256;
		account1.balance = 10000;
		account1.deposite();
		account1.withdraw();
		account1.checkbalance();
		ATM account2 = new ATM();
		account2.accountNumber = 1073257;
		account2.balance = 50000;
		account2.deposite();
		account2.withdraw();
		account2.checkbalance();
        
		// TODO Auto-generated method stub

	}

}
