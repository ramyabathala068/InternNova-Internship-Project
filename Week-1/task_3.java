import java.util.*;
class Main
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your full name : ");
		String name = sc.nextLine();
		System.out.print("\nEnter your age : ");
		int age = sc.nextInt();
		System.out.print("\nEnter your college name : ");
		sc.nextLine();
		String clgName = sc.nextLine();
		System.out.print("\nEnter your branch : ");
		String branch = sc.nextLine();
		System.out.print("\nEnter your city : ");
		String city = sc.nextLine();
		System.out.println("------Details of the Student------");
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		System.out.println("College Name : "+clgName);
		System.out.println("Branch : "+branch);
		System.out.println("City : "+city);
	}
}
	
