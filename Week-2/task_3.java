import java.util.*;
class Main
{
	public static void addition(int a,int b)
	{
		System.out.println("Addition of "+a+" and "+b+" : "+(a+b));
	}
	public static void subtraction(int a,int b)
	{
		System.out.println("Substraction of "+a+" and "+b+" : "+(a-b));
	}
	public static void multiplication(int a,int b)
	{
		System.out.println("Multiplication of "+a+" and "+b+" : "+(a*b));
	}
	public static void division(int a,int b)
	{
		System.out.println("Division of "+a+" and "+b+" : "+(a/b));
	}
	public static void modulus(int a,int b)
	{
		System.out.println("Modulus of "+a+" and "+b+" : "+(a%b));
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter first number : ");
		int num1 = sc.nextInt();
		System.out.print("Enter second number : ");
		int num2 = sc.nextInt();
		addition(num1,num2);
		subtraction(num1,num2);
		multiplication(num1,num2);
		division(num1,num2);
		modulus(num1,num2);
	}
}
