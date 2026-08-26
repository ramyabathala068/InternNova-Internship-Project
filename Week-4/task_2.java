import java.util.*;
class Main
{
	public static void addStudent(ArrayList<String> student,String name)
	{
		student.add(name);
	}
	public static void deleteByIndex(ArrayList<String> student,int index)
	{
		if(index < student.size())
		{
			student.remove(index);
			System.out.println("Student at index "+index+" is successfully deleted.");
		}
		else
		{
			System.out.println("Index is out of bound!!!...");
		}
	}
	public static int searchElement(ArrayList<String> student,String name)
	{
		int index = -1;
		int n = student.size();
		for(int i=0;i<n;i++)
		{
			if(student.get(i).equals(name))	index=i;
		}
		return index;
	}
	public static void deleteByElement(ArrayList<String> student,String name)
	{
		int index = searchElement(student,name);
		if(index == -1)
		{
			System.out.println(name+" is not in the list.");
		}
		else{
			student.remove(name);
			System.out.println(name+" is successfully deleted.");
		}
	}
	public static void displayList(ArrayList<String> student)
	{
		int n=student.size();
		System.out.println("\nStudent List : ");
		for(int i=0;i<n;i++)
		{
			System.out.print(student.get(i)+"\n");
		}
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		ArrayList<String> student = new ArrayList<String>(5);
		while(true)
		{
			System.out.print("\n1.Add student name \n2.Remove student(by index) \n3.Remove student(by name)  \n4.Search student name \n5.Display student names \n6.Exit \nselect which operation to perform : ");
			int choice = sc.nextInt();
			switch(choice)
			{
				case 1:
					sc.nextLine();
					System.out.print("\nEnter Student Name : ");
					String name = sc.nextLine();
					addStudent(student,name);
					break;
				case 2:
					System.out.print("\nEnter index to delete student : ");
					int index = sc.nextInt();
					deleteByIndex(student,index);
					break;
				case 3:
					sc.nextLine();
					System.out.print("\nEnter Student Name to delete : ");
					String name1 = sc.nextLine();
					deleteByElement(student,name1);
					break;
				case 4:
					System.out.print("\nEnter Student Name to search : ");
					String name2 = sc.nextLine();
					int n = searchElement(student,name2);
					if(n == -1)
					{
						System.out.println(name2+" is not in the list.");
					}
					else{
						System.out.println(name2+" is at "+n+" position");
					}
					break;
				case 5:
					displayList(student);
					break;
			}
			if(choice == 6)	break;
		}
	}
}
