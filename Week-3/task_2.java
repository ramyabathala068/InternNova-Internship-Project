import java.util.*;
class Employee
{
	int eId;
	String eName;
	String eDept;
	int salary;
	Employee(int id,String name,String dept,int salary)
	{
		this.eId = id;
		this.eName = name;
		this.eDept = dept;
		this.salary = salary;
	}
	Employee()
	{
		this.eId = 210;
		this.eName = "Ramya";
		this.eDept = "IT";
		this.salary = 40000;
	}
	public void print()
	{
		System.out.println("Employee Id         : "+this.eId);
		System.out.println("Employee Name       : "+this.eName);
		System.out.println("Employee Department : "+this.eDept);
		System.out.println("Employee Salary     : "+this.salary);
	}
}
class Main
{
	public static void main(String[] args)
	{
		Employee e1 = new Employee();
		System.out.println("-----Details of the Employee(default constructor)-----");
		e1.print();
		Employee e2 = new Employee(1097,"Manoj","VLSI",90000);
		System.out.println("-----Details of the Employee(parametarized constructor)-----");
		e2.print();
	}
}
