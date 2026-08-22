import java.util.*;
class Student{
	String name;
	int rollNo;
	String branch;
	float cgpa;
	public void details(String studentName,int num,String branch,float cgpa)
	{
		this.name = studentName;
		this.rollNo = num;
		this.branch = branch;
		this.cgpa = cgpa;
	}
	public void print()
	{
		System.out.println("Student Name   : "+this.name);
		System.out.println("Student RollNo : "+this.rollNo);
		System.out.println("Student Branch : "+this.branch);
		System.out.println("Student cgpa   : "+this.cgpa);
	}
}
class Main{
	public static void main(String[] args)
	{
		Student std1 = new Student();
		std1.details("Ramya",200210,"CSE",9.2f);
		System.out.println("-----Details of the Student-1-----");
		std1.print();
		Student std2 = new Student();
		std2.details("Gnapika",220215,"CSE",8.9f);
		System.out.println("-----Details of the Student-2-----");
		std2.print();
		Student std3 = new Student();
		std3.details("Manoj",201097,"ECE",9.0f);
		System.out.println("-----Details of the Student-3-----");
		std3.print();
	}
}
