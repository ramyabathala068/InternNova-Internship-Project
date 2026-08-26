import java.util.*;
class Student
{
	public int studentId;
	public String studentName;
	public ArrayList<String> CourseName;
	public int age;
	Student(int id,String name,ArrayList<String> courseList,int age)
	{
		this.studentId = id;
		this.studentName = name;
		this.CourseName = courseList;
		this.age = age;
	}
}
class Main
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		HashMap<Integer,Student> map = new HashMap<>();
		HashSet<String> set = new HashSet<>();
		boolean running = true;
		while(running)
		{
			System.out.print("\n1.Add Student \n2.View Students \n3.Search Student \n4.Remove Student \n5.Display Unique Courses \n6.Exit \nSelect an operation : ");
			int choice = sc.nextInt();
			switch(choice)
			{
				case 1:
					try{
						ArrayList<String> courseList = new ArrayList<>();
						System.out.print("\nEnter Student ID : ");
						int id = sc.nextInt();
						sc.nextLine();
						System.out.print("\nEnter Student Name : ");
						String name = sc.nextLine();
						System.out.print("\nEnter No.of Courses Opted : ");
						int n = sc.nextInt();
						sc.nextLine();
						for(int i=0;i<n;i++)
						{
							courseList.add(sc.nextLine().trim());
						}
						System.out.print("\nEnter Student age : ");
						int age = sc.nextInt();
						Student newStudent = new Student(id,name,courseList,age);
						map.put(id,newStudent);
						System.out.print("\nSuccessfully added a student");
					}
					catch(InputMismatchException e)
					{
						System.out.println("\nProvide valid input!!!..");
						running = false;
					}
					break;
				case 2:
					if(map.isEmpty())
					{
						System.out.println("\n Map is Empty Don't have any records");
					}
					else{
						System.out.println("-----All students Record-----");
						System.out.println("ID\t\tStudent Name\tAge\t\tCourses Opted");	
						for(Student s : map.values())
						{
							System.out.println(s.studentId+"\t\t"+s.studentName+"\t\t"+s.age+"\t\t"+String.join(",",s.CourseName));
						}
					}
					break;
				case 3:
					try{
						if(map.isEmpty())
						{
							System.out.println("\n Map is Empty Don't have any records");
						}
						else{
							System.out.print("\nEnter Student Id to search : ");
							int sId = sc.nextInt();
							if(map.containsKey(sId))
							{
								System.out.println("\nStudent with id "+sId+" is present inside the map");
							}
							else
							{
								System.out.println("\nStudent with id "+sId+" is not present inside the map");
							}
						}
					}
					catch(InputMismatchException e)
					{
						System.out.println("\nProvide valid input!!!..");
						running = false;
					}
					break;
				case 4:
					try{
						if(map.isEmpty())
						{
							System.out.println("\n Map is Empty Don't have any records");
						}
						else{
							System.out.print("\nEnter Student Id to remove : ");
							int sId = sc.nextInt();
							if(map.containsKey(sId))
							{
								map.remove(sId);
								System.out.println("\nStudent with id "+sId+" is deleted successfully");
							}
							else
							{
								System.out.println("\nStudent with id "+sId+" is not present inside the map");
							}
						}
					}
					catch(InputMismatchException e)
					{
						System.out.println("\nProvide valid input!!!..");
						running = false;
					}
					break;
				case 5:
					if(map.isEmpty())
					{
						System.out.println("\n Map is Empty Don't have any records");
					}
					else
					{
						System.out.println("\nCourses Opted by students");
						for(Student s : map.values())
						{
							int m=s.CourseName.size();
							for(int i=0;i<m;i++)
							{
								set.add(s.CourseName.get(i));
							}
						}
						for(String course : set)
							System.out.println(course);	
					}
					break;					
			}
			if(choice == 6)	break;		
		}
	}
}
