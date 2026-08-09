import java.util.*;
import java.lang.*;
class Main
{
	public static double squareRoot(int num)
	{
		double result = Math.sqrt(num);
		return result;
	}
	public static double cubeRoot(int num)
	{
		double result = Math.cbrt(num);
		return result;
	}
	public static float average(int num1,int num2,int num3)
	{
		float avg = (num1+num2+num3) / 3.0f;
		return avg;
	}
	public static int max(int a,int b)
	{
		return (a > b) ? a : b;
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter first number : ");
		int a = sc.nextInt();
		System.out.print("Enter second number : ");
		int b = sc.nextInt();
		System.out.print("Enter third number : ");
		int c = sc.nextInt();
		double sqrt = squareRoot(a);
		System.out.println("Squareroot of "+a+" : "+sqrt);
		double cubrt = cubeRoot(b);
		System.out.println("Cuberoot of "+b+" : "+cubrt);
		float avg = average(a,b,c);
		System.out.println("Average of "+a+","+b+" and "+c+" : "+avg);
		int maxi = max(b,c);
		System.out.println("Maximum of "+a+" and "+b+" : "+maxi);
	}
}
