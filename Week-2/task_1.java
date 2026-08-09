import java.util.*;
class Main
{
	public static void main(String[] args)
	{
		//consider each subject has a maximum marks of 100;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Student name : ");
		String name = sc.nextLine();
		System.out.print("Enter subject-1 marks : ");
		int sub1 = sc.nextInt();
		System.out.print("Enter subject-2 marks : ");
		int sub2 = sc.nextInt();
		System.out.print("Enter subject-3 marks : ");
		int sub3 = sc.nextInt();
		int totalMarks = sub1+sub2+sub3;
		int percentage = ( totalMarks * 100 ) / 300;
		String result;
		//if percentage is less than 30 that student considered to be fail
		if(percentage < 30) 	result = "fail";
		else
			result = "pass";
		
		System.out.println("Student Name : "+name);
		System.out.println("Total Marks : "+totalMarks);
		System.out.println("Percentage : "+percentage);
		System.out.println("Result : "+result);
	}
}
		
