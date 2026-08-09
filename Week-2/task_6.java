import java.util.*;
class Main
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int[][] numbers = new int[3][3];
		int sum=0;
		System.out.println("--Enter 9 elements--");
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				System.out.print("Enter number : ");
				numbers[i][j] = sc.nextInt();
			}
		}
		System.out.print("\nElements of the matrix : \n");
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				System.out.print(numbers[i][j]+" ");
				sum += numbers[i][j];
			}
			System.out.println();
		}
		System.out.println("\nSum of numbers of the matrix : "+sum);
	}
}
		
		
