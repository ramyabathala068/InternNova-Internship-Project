import java.util.*;
class Main
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("---Calculator App---");
		System.out.print("Enter first number : ");
		int firstNumber = sc.nextInt();
		System.out.print("\nEnter second number : ");
		int secondNumber = sc.nextInt();
		while(true)
		{
			System.out.println("\n 1.Addition \n 2.Substraction \n 3.Multiplication \n 4.Division \n 5.Modulus");
			System.out.print("Choose an operation : ");
			int operator = sc.nextInt();
			switch(operator)
			{
				case 1:
					System.out.println("\nAddition of "+firstNumber+" and "+secondNumber+" : "+(firstNumber+secondNumber));
					break;
				case 2:
					System.out.println("\nSubstraction of "+firstNumber+" and "+secondNumber+" : "+(firstNumber-secondNumber));
					break;
				case 3:
					System.out.println("\nMultiplication of "+firstNumber+" and "+secondNumber+" : "+(firstNumber*secondNumber));
					break;
				case 4:
					System.out.println("\nDivision of "+firstNumber+" and "+secondNumber+" : "+(firstNumber/secondNumber));
					break;
				case 5:
					System.out.println("\nModulus of "+firstNumber+" and "+secondNumber+" : "+(firstNumber%secondNumber));
					break;
			}
			sc.nextLine();
			System.out.print("\nDo you want to continue : ");
			String isContinue = sc.next();
			if(isContinue.equals("no")) 	break;
		}
	}
}
			
			
