import java.util.*;
class BankAccount
{
	private int accountNo;
	private String accountName;
	private float balance;
	public void setDetails(int num,String name,float balance)
	{
		this.accountNo = num;
		this.accountName = name;
		this.balance = balance;
	}
	public void getDetails()
	{
		System.out.println("Account Holder Name : "+this.accountName);
		System.out.println("Account Number      : "+this.accountNo);
		System.out.println("Balance             : "+this.balance);
	}
}
abstract class Account
{
	String holderName = "Manoj";
	int accountNo = 1097;
	float balance = 1500000.50f;
	abstract public void calculateInterest();
	public void accDetails()
	{
		System.out.println("---Account Details---");
		System.out.println("Account Holder Name     : "+holderName);
		System.out.println("Account Number          : "+accountNo);
		System.out.println("Balance(before Interest): "+balance);
	}
}
class SavingAccount extends Account
{
	String type = "Savings Account";
	int interest = 5;
	@Override
	public void accDetails()
	{
		super.accDetails();
		System.out.println("Type of Account         : "+type);
		System.out.println("Interest                : "+interest+"%");
	}
	public void calculateInterest()
	{
		balance = balance + ((balance * interest) / 100);
		System.out.println("Balance(after interest) : "+balance);
	}
}
class Main
{
	public static void main(String[] args)
	{
		BankAccount acc = new BankAccount();
		acc.setDetails(210,"Ramya",400000f);
		acc.getDetails();
		SavingAccount sacc = new SavingAccount();
		sacc.accDetails();
		sacc.calculateInterest();
	}
}
