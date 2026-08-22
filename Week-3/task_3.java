import java.util.*;
class BankAccount
{
	static int numOfAccounts;
	String accName;
	int accNo;
	double balance;
	
	BankAccount(String name,int num,double balance)
	{
		this.accName = name;
		this.accNo = num;
		this.balance = balance;
		numOfAccounts++;
	}
	public void print()
	{
		System.out.println("Account Holder Name : "+this.accName);
		System.out.println("Account Number      : "+this.accNo);
		System.out.println("Account Balance     : "+this.balance);
	}
}
class Main
{
	public static void main(String[] args)
	{
		BankAccount acc1 = new BankAccount("Ramya",200210,500.95);
		System.out.println("-----Account Details-----");
		acc1.print();
		System.out.println("Number of Account present created : "+BankAccount.numOfAccounts);
		
		BankAccount acc2 = new BankAccount("Gnapika",220215,1500.45);
		System.out.println("-----Account Details-----");
		acc2.print();
		System.out.println("Number of Account present created : "+BankAccount.numOfAccounts);
		
		BankAccount acc3 = new BankAccount("Manoj",201097,15000.35);
		System.out.println("-----Account Details-----");
		acc3.print();
		System.out.println("Number of Account present created : "+BankAccount.numOfAccounts);
	}
}
