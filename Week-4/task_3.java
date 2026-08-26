import java.util.*;
class Course
{
	public static void addCourse(HashSet<String> set,String course)
	{
		boolean added = set.add(course);
		System.out.println("Is it first time adding Course : "+added);
	}
	public static void duplicateCourse(HashSet<String> set,String course)
	{
		boolean added = set.add(course);
		System.out.println("Is it first time adding Course : "+added);
	}
	public static void searchCourse(HashSet<String> set,String course)
	{
		boolean flag = false;
		for(String subj : set)
		{
			if(subj.equals(course))	flag = true;		
		}
		if(flag)	System.out.println(course+" is present in the set.");
		else
			System.out.println(course+" is not present in the set.");
	}
	public static void display(HashSet<String> set)
	{
		for(String sub : set)
			System.out.println(sub);
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		HashSet<String> set = new HashSet<String>();
		set.add("DAA");
		set.add("DBMS");
		set.add("OOPS");
		set.add("DS");
		set.add("COA");
		set.add("DLD");
		set.add("OOPS");
		while(true)
		{
			System.out.print("\n1.Add Course \n2.Add Duplicate Course \n3.Search Course \n4.Display Courses \n5.Exit \nselect which operation to perform : ");
			int choice = sc.nextInt();
			switch(choice)
			{
				case 1:
					sc.nextLine();
					System.out.print("\nEnter Course Name : ");
					String course = sc.nextLine();
					addCourse(set,course);
					break;
				case 2:
					sc.nextLine();
					System.out.print("\nEnter course Name : ");
					String course1 = sc.nextLine();
					duplicateCourse(set,course1);
					break;
				case 3:
					sc.nextLine();
					System.out.print("\nEnter course Name to search : ");
					String course2 = sc.nextLine();
					searchCourse(set,course2);
					break;
				case 4:
					display(set);
					break;
			}
			if(choice == 5)	break;	
		}
		
	}
}
