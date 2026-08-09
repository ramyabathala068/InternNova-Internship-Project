import java.util.*;
class Main
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int[] marks = new int[5];
		int sum=0,maxi=Integer.MIN_VALUE,mini=Integer.MAX_VALUE;
		for(int i=0;i<5;i++)
		{
			System.out.print("Enter marks of student-"+(i+1)+" : ");
			marks[i] = sc.nextInt();
		}
		System.out.print("\nMarks of 5 students : ");
		for(int i=0;i<5;i++)
		{
			System.out.print(marks[i]+" ");
		}
		for(int i=0;i<5;i++)
		{
			sum += marks[i];
			if(marks[i] > maxi)	maxi = marks[i];
			if(marks[i] < mini)	mini = marks[i];
		}
		System.out.println("\nTotal Marks: "+sum);
		System.out.println("Average Marks: "+sum/5.0f);
		System.out.println("Highest Marks: "+maxi);
		System.out.println("Lowest Marks: "+mini);
		
	}
}
