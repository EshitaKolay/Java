package com.dec4;

class BankAcount{
	private int accountNumber;
	private String accountHolder;
	private int balance;
	public int getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getAccountHolder() {
		return accountHolder;
	}
	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	
	void deposit(int amount) {
		this.balance+=amount;
		System.out.println(" Deposit Amount is:"+this.balance);
	}
	void withdral(int amount) {
		if(this.balance<amount) {
			System.out.println("Transaction  cancelled:(");
		}
		else {
			this.balance-=amount;
		}
	}
	
	void totalBalance() {
		System.out.println("After withdrawing balance is:"+this.balance);
	}
	
}
public class EncapAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAcount b=new BankAcount();
		b.setAccountNumber(191);
		b.setAccountHolder("ABC");
		b.setBalance(58000);
		
		System.out.println(b.getAccountNumber()+" "+b.getAccountHolder()+" "+b.getBalance());
		b.deposit(6000);
		b.withdral(2000);
		b.totalBalance();
	}

}
