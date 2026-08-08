import java.util.*;
class Main
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an integer : ");
		int num = sc.nextInt();
		float floatNumber = num; //int and float is of same datatype it uses implicit typecasting
		double doubleNumber = floatNumber;//double is a larger datatype and float is smaller datatype it uses implicit typecasting
		System.out.println("Integer : "+num);
		System.out.println("Float : "+floatNumber);
		System.out.println("Double : "+doubleNumber);
		
		//suppose if we take double and assign it to int and float it uses explicit type casting
		System.out.println("Enter a Double : ");
		double number = sc.nextDouble();
		float floatNum = (float)number;
		int integerNum = (int)number;
		System.out.println("Integer : "+integerNum);
		System.out.println("Float : "+floatNum);
		System.out.println("Double : "+number);
	}
}
