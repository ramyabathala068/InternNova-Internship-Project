import java.util.*;
class Employee
{
	String eName;
	int eId;
	int salary;
	void print()
	{
		System.out.println("-----Employee Details-----");
		System.out.println("Name       : "+eName);
		System.out.println("Id         : "+eId);
		System.out.println("salary     : "+salary);
	}
}
class Developer extends Employee
{
	String role = "Developer";
	String dept;
	Developer(String name,int id,int salary,String dept)
	{
		this.eName = name;
		this.eId = id;
		this.salary = salary;
		this.dept = dept;
	}
	@Override
	void print()
	{
		super.print();
		System.out.println("Role       : "+role);
		System.out.println("Department : "+dept);
	}
}
class Manager extends Employee
{
	String role = "Manager";
	String dept;
	Manager(String name,int id,int salary,String dept)
	{
		this.eName = name;
		this.eId = id;
		this.salary = salary;
		this.dept = dept;
	}
	@Override
	void print()
	{
		super.print();
		System.out.println("Role       : "+role);
		System.out.println("Department : "+dept);
	}
}
class Main
{
	public static void main(String[] args)
	{
		Developer dev = new Developer("Ramya",200210,50000,"IT");
		dev.print();
		Manager man = new Manager("Manoj",201097,90000,"VLSI");
		man.print();
	}
}
