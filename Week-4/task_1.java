import java.util.*;
class Calculator
{
	public static void main(String[] args)
	{	
		System.out.println("-----WELCOME TO CALCULATOR APP-----");
		Scanner sc = new Scanner(System.in);
		boolean running = true;
		while(running)
		{	System.out.println("Enter 2 numbers : ");
			int num1=0 , num2=0;
			boolean input1=true,input2 = true;
			while(input1)
			{
				try
				{
					System.out.print("Number-1 : ");
					num1 = sc.nextInt();
					input1 = false;
					break;
				}
				catch(InputMismatchException e)
				{
					System.out.println("\nERROR!!!!...\nProvide a valid input for Number-1\n");
					sc.next();
				}
			}
			while(input2)
			{
				try
				{
					System.out.print("Number-2 : ");
					num2 = sc.nextInt();
					input2 = false;
					break;
				}
				catch(InputMismatchException e)
				{
					System.out.println("\nERROR!!!!...\nProvide a valid input for Number-2\n");
					sc.next();
				}
			}
			System.out.print("\n1.Addition \n2.Substraction \n3.Multiplication \n4.Division \n5.modulus \nSelect which operation to perform : ");
			int operation = sc.nextInt();
			switch(operation)
			{
				case 1:
					System.out.println("\nAddition of "+num1+"+"+num2+" is "+(num1+num2)+"\n");
					break;
				case 2:
					System.out.println("\nSubstraction of "+num1+"-"+num2+" is "+(num1-num2)+"\n");
					break;
				case 3:
					System.out.println("\nMultiplication of "+num1+"x"+num2+" is "+(num1*num2)+"\n");
					break;
				case 4:
					try
					{
						int res = num1 / num2;
						System.out.println("\nDivision of "+num1+"/"+num2+" is "+res+"\n");
					}
					catch(ArithmeticException e)
					{
						System.out.println("ERROR!!!....\n Division by 0 is not possible");
					}
					break;
				case 5:
					System.out.println("\nModulus of "+num1+"%"+num2+" is "+(num1%num2)+"\n");
					break;
			}
			System.out.print("Do you want to continue(1-continue & 0-exit) : ");
			int exit = sc.nextInt();
			if(exit == 0)
			{
				running = false;
				System.out.println("-----THANK YOU FOR USING CALCULATOR APP-----");
			}	
		}	
	}
}	
