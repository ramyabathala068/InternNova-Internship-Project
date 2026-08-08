import java.util.*;
class Main
{
	public static void main(String[] args)
	{
		//implicit conversion - auto type casting of variables when a smaller datatype is assigned to a larger datatype variable
		System.out.println("---Implicit type casting---\n");
		int num = 1000;
		System.out.println("Before type casting : "+num);
		long number = num;//no need to convert int to long 
		System.out.println("After type casting : "+number);
		float weight = 55.5f;
		System.out.println("Before type casting : "+weight);
		double weigh = weight;//no need to convert float to double
		System.out.println("After type casting : "+weigh);
		
		
		//explicit conversion - type casting of variables when a larger datatype is assigned to a smaller datatype variable
		System.out.println("\n---Explicit type casting---\n");
		long number_1 = 200000000;
		System.out.println("Before type casting : "+number_1);
		/*we are assign a larger datatype value to smaller datatype variable so need type casting
		int age = number_1;
		System.out.println(age); this gives an error as we are not type casting it.*/
		//after type casting
		int age = (int)number_1;
		System.out.println("After type casting : "+age);
		
		double price = 655.550;
		System.out.println("Before type casting : "+price);
		float price_1 = (float)price;
		System.out.println("After type casting : "+price_1);
		
		
	}
}
