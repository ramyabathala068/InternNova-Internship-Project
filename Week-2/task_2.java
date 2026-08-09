import java.util.*;
class Main
{
	public static void main(String[] args)
	{
		System.out.println("-----Numbers from 1 to 100-----");
		int sum=0;
		for(int i=1;i<=100;i++)
		{
			System.out.print(i+" ");
			sum += i;
		}
		System.out.println("\n-----Even Numbers from 1 to 100-----");
		int i=1;
		while(i <= 100)
		{
			if(i%2==0)
				System.out.print(i+" ");
			i++;
		}
		System.out.println("\n-----Odd Numbers from 1 to 100-----");
		i=1;
		do{
			if(i%2 != 0)
				System.out.print(i+" ");
			i++;
		}while(i <= 100);
		
		System.out.println("\n\nSum of numbers from 1 to 100 : "+sum);
	}
}
