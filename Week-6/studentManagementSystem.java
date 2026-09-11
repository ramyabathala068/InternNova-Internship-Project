import java.util.*;
import StudentManager.Student;
class StudentManagement
{
	private ArrayList<Student> studentList = new ArrayList<Student>();
	public void addStudent(String name,int id,int age,String branch,double marks)
	{
		if((age < 6 || age > 25 ) || (marks < 1.0 || marks > 10.0))
		{
			System.out.println("Enter valid Age and marks specified in the given range");
		}
		else
		{
			studentList.add(new Student(name,id,age,branch,marks));
			System.out.println("\nSuccessfully added Student.\n");
		}
	}
	public void deleteById(int id)
	{
		boolean found = false;
		for(int i=studentList.size()-1;i>=0;i--)
		{
			if(studentList.get(i).getId() == id)
			{
				studentList.remove(i);
				found = true;
				break;
			}
		}
		if(found)
		{
			System.out.println("\nSuccessfully deleted student with id "+id);
		}
		else
		{
			System.out.println("Didn't found student with id "+id);
		}
	}
	public void deleteByName(String name)
	{
		boolean found = false;
		for(int i=studentList.size()-1;i>=0;i--)
		{
			if(studentList.get(i).getName().equalsIgnoreCase(name))
			{
				studentList.remove(i);
				found = true;
			}
		}
		if(found)
		{
			System.out.println("\nSuccessfully deleted student with name "+name);
		}
		else
		{
			System.out.println("Didn't found student with name "+name);
		}
	}
	public boolean searchById(int id)
	{
		for(int i=studentList.size()-1;i>=0;i--)
		{
			if(studentList.get(i).getId() == id)
				return true;
		}
		return false;
	}
	public boolean searchByName(String name)
	{
		for(int i=studentList.size()-1;i>=0;i--)
		{
			if(studentList.get(i).getName().equalsIgnoreCase(name))
				return true;
		}
		return false;
	}
	public void updateId(int prevId,int newId)
	{
		for(int i=studentList.size()-1;i>=0;i--)
		{
			if(studentList.get(i).getId() == prevId)
			{
				studentList.get(i).setId(newId);
				break;
			}
		}
		System.out.println("Successfully updated Student Id.");
	}
	public void updateName(String prevName,String newName)
	{
		for(int i=studentList.size()-1;i>=0;i--)
		{
			if(studentList.get(i).getName().equalsIgnoreCase(prevName))
			{
				studentList.get(i).setName(newName);
				break;
			}
		}
		System.out.println("Successfully updated Student Name.");
	}
	public void updateAge(int id,int age)
	{
		for(int i=studentList.size()-1;i>=0;i--)
		{
			if(studentList.get(i).getId() == id)
			{
				studentList.get(i).setAge(age);
				break;
			}
		}
		System.out.println("Successfully updated Student Age.");
	}
	public void updateCourse(int id,String course)
	{
		for(int i=studentList.size()-1;i>=0;i--)
		{
			if(studentList.get(i).getId() == id)
			{
				studentList.get(i).setCourse(course);
				break;
			}
		}
		System.out.println("Successfully updated Student Course.");
	}
	public void updateMarks(int id,double marks)
	{
		for(int i=studentList.size()-1;i>=0;i--)
		{
			if(studentList.get(i).getId() == id)
			{
				studentList.get(i).setMarks(marks);
				break;
			}
		}
		System.out.println("Successfully updated Student Marks.");
	}
	public void printDetails()
	{
		System.out.println("\n---Student Details---\n");
		System.out.printf("%-10s %-15s %-8s %-15s %-10s%n","Id","Name","Age","Course","Marks");
		System.out.println("-".repeat(63));
		for(Student s:studentList)
		{
			System.out.printf("%-10s %-15s %-8s %-15s %-10s%n",s.getId(),s.getName(),s.getAge(),s.getCourse(),s.getMarks());
		}
	}
	public void sortById()
	{
		System.out.println("Sorted by Id\n");
		studentList.sort(Comparator.comparingInt(s -> s.getId()));
		printDetails();
	}
	public void sortByName()
	{
		System.out.println("Sorted by Name\n");
		studentList.sort(Comparator.comparing(s -> s.getName()));
		printDetails();
	}
	public void sortByAge()
	{
		System.out.println("Sorted by Age\n");
		studentList.sort(Comparator.comparingInt(s -> s.getAge()));
		printDetails();
	}
	public void sortByCourse()
	{
		System.out.println("Sorted by Course\n");
		studentList.sort(Comparator.comparing(s -> s.getCourse()));
		printDetails();
	}
	public void sortByMarks()
	{
		System.out.println("Sorted by Marks\n");
		studentList.sort(Comparator.comparingDouble(s -> s.getMarks()));
		printDetails();
	}
	public void viewById(int id)
	{
		boolean found = false;
		System.out.printf("%-10s %-15s %-8s %-15s %-10s%n","Id","Name","Age","Course","Marks");
		System.out.println("-".repeat(63));
		for(int i=studentList.size()-1;i>=0;i--)
		{
			Student s = studentList.get(i);
			if(s.getId() == id)
			{
				System.out.printf("%-10s %-15s %-8s %-15s %-10s%n",s.getId(),s.getName(),s.getAge(),s.getCourse(),s.getMarks());
				found = true;
			}
		}
		if(!found)
			System.out.println("\nStudent not found.");
	}
	public void viewByName(String name)
	{
		boolean found = false;
		System.out.printf("%-10s %-15s %-8s %-15s %-10s%n","Id","Name","Age","Course","Marks");
		System.out.println("-".repeat(63));
		for(int i=studentList.size()-1;i>=0;i--)
		{
			Student s = studentList.get(i);
			if(s.getName().equalsIgnoreCase(name))
			{
				System.out.printf("%-10s %-15s %-8s %-15s %-10s%n",s.getId(),s.getName(),s.getAge(),s.getCourse(),s.getMarks());
				found = true;
			}
		}
		if(!found)
			System.out.println("\nStudent not found.");
	}
	public void viewByAge(int age)
	{
		boolean found = false;
		System.out.printf("%-10s %-15s %-8s %-15s %-10s%n","Id","Name","Age","Course","Marks");
		System.out.println("-".repeat(63));
		for(int i=studentList.size()-1;i>=0;i--)
		{
			Student s = studentList.get(i);
			if(s.getAge() == age)
			{
				System.out.printf("%-10s %-15s %-8s %-15s %-10s%n",s.getId(),s.getName(),s.getAge(),s.getCourse(),s.getMarks());
				found = true;
			}
		}
		if(!found)
			System.out.println("\nStudent not found.");
	}
	public void viewByCourse(String course)
	{
		boolean found = false;
		System.out.printf("%-10s %-15s %-8s %-15s %-10s%n","Id","Name","Age","Course","Marks");
		System.out.println("-".repeat(63));
		for(int i=studentList.size()-1;i>=0;i--)
		{
			Student s = studentList.get(i);
			if(s.getCourse().equalsIgnoreCase(course))
			{
				System.out.printf("%-10s %-15s %-8s %-15s %-10s%n",s.getId(),s.getName(),s.getAge(),s.getCourse(),s.getMarks());
				found = true;
			}
		}
		if(!found)
			System.out.println("\nStudent not found.");
	}
	public void viewByMarks(double marks)
	{
		boolean found = false;
		System.out.printf("%-10s %-15s %-8s %-15s %-10s%n","Id","Name","Age","Course","Marks");
		System.out.println("-".repeat(63));
		for(int i=studentList.size()-1;i>=0;i--)
		{
			Student s = studentList.get(i);
			if(Math.abs(s.getMarks() - marks) < 0.0001)
			{
				System.out.printf("%-10s %-15s %-8s %-15s %-10s%n",s.getId(),s.getName(),s.getAge(),s.getCourse(),s.getMarks());
				found = true;
			}
		}
		if(!found)
			System.out.println("\nStudent not found.");
	}
}
class Main
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("-----WELCOME TO STUDENT MANAGEMENT SYSTEM-----");
		StudentManagement manager = new StudentManagement();
		while(true)
		{
			try
			{
				System.out.print("\n1.Add Student \n2.Delete Student \n3.Search Student \n4.Update Student \n5.Sort Students \n6.View Student \n7.Show All Students \n8.exit \nSelect an operation to proceed : ");
				int choice = sc.nextInt();
				sc.nextLine();
				switch(choice)
				{
					case 1:
						String name;
						while(true)
						{
							System.out.print("\nEnter Student Name : ");
							name = sc.nextLine();
							if(!name.trim().isEmpty())
								break;
							System.out.println("\n Invalid Name(only spaces are not accepted).");
						}
						String branch;
						while(true)
						{
							System.out.print("\nEnter Student Course : ");
							branch = sc.nextLine();
							if(!branch.trim().isEmpty())
								break;
							System.out.println("\n Invalid Course(only spaces are not accepted)");
						}
						int id;
						while(true)
						{
							System.out.print("\nEnter Student Id : ");
							id = sc.nextInt();
							if(id >= 200000 && id<=202000)
								break;
							System.out.println("\nInvalid Id(provide id in between 200000 and 202000)");
						}
						System.out.print("\nEnter Student Age(between 6 and 25) : ");
						int age = sc.nextInt();
						System.out.print("\nEnter Student marks(in cgpa below 10) : ");
						double marks = sc.nextDouble();
						if(manager.searchById(id))
						{
							System.out.println("Student with "+id+" is already exists.");
						}
						else
						{
							manager.addStudent(name,id,age,branch,marks);
						}
						break;
					case 2:
						System.out.println("---Deleting Student by ID and Name---");
						System.out.print("1.By Id \n2.By Name \nChoose by which you want to delete : ");
						int opt = sc.nextInt();
						if(opt == 1)
						{
							int sid;
							while(true)
							{
								System.out.print("\nEnter Student Id : ");
								sid = sc.nextInt();
								if(sid >= 200000 && sid<=202000)
									break;
								System.out.println("\nInvalid Id(provide id in between 200000 and 202000)");
							}
							manager.deleteById(sid);
						}
						else if(opt == 2)
						{
							sc.nextLine();
							System.out.print("Enter Student Name to delete : ");
							String sname = sc.nextLine();
							manager.deleteByName(sname);
						}
						else
						{
							System.out.println("\nChoose a valid oprtion.");
						}
						break;
					case 3:
						System.out.println("--Searching Student by Id and Name--");
						System.out.print("1.By Id \n2.By Name \nChoose any one operation to proceed : ");
						int option = sc.nextInt();
						if(option == 1)
						{
							System.out.print("\nEnter ID to search : ");
							int stuId = sc.nextInt();
							if(manager.searchById(stuId))
								System.out.println("Found Student with id "+stuId);
							else
								System.out.println("Not found any student with Id "+stuId);
						}
						else if(option == 2)
						{
							sc.nextLine();
							System.out.print("\nEnter Student Name to search : ");
							String stuName = sc.nextLine();
							if(manager.searchByName(stuName))
								System.out.println("Found Student with name "+stuName);
							else
								System.out.println("Not Found Student with name "+stuName);
						}
						else
						{
							System.out.println("Enter a valid option.");
						}
						break;
					case 4:
						System.out.println("---Updating Student Details---");
						System.out.print("1.Update Id \n2.Update Name \n3.Update Age \n4.Update Course \n5.Update Marks \nChoose an operation : ");
						int operation = sc.nextInt();
						sc.nextLine();
						switch(operation)
						{
							case 1:
								System.out.print("\nEnter Student previou Id : ");
								int prevId = sc.nextInt();
								if(manager.searchById(prevId))
								{
									int newId;
									while(true)
									{
										System.out.print("\nEnter Student new Id : ");
										newId = sc.nextInt();
										if(newId < 200000 || newId > 202000)
										{
											System.out.println("\nInvalid Id(provide id in between 200000 and 202000)");
											continue;
										}
										if(manager.searchById(newId))
										{
											System.out.println("\nDuplicate Id!!!...\nEnter again a new Id.");
											continue;
										}
										break;
									}
									manager.updateId(prevId,newId);
								}
								else
								{
									System.out.println("\nThere is no Student with id "+prevId+"\nEnter valid Student id to update.");
								}
								break;
							case 2:
								System.out.print("\nEnter Student previous name : ");
								String prevName = sc.nextLine();
								String newName;
								if(manager.searchByName(prevName))
								{
									while(true)
									{
										System.out.print("\nEnter Student new name : ");
										newName = sc.nextLine();
										if(!newName.trim().isEmpty())
											break;
										System.out.println("\nInvalid Name (only spaces are not accepted).");
									}
									manager.updateName(prevName,newName);
								}
								else
									System.out.println("\nThere is no Student with name "+prevName+"\nEnter valid Student name to update.");
								break;
							case 3:
								System.out.print("\nEnter Student Id(for who you want to update age): ");
								int sId = sc.nextInt();
								if(manager.searchById(sId))
								{
									int newAge=0;
									while(true)
									{
										System.out.print("\nEnter Student new Age : ");
										newAge = sc.nextInt();
										if(newAge >= 6 && newAge <= 25)
											break;
										System.out.println("Enter a valid age between 6 and 25.");
									}
									manager.updateAge(sId,newAge);
								}
								else
								{
									System.out.println("\nThere is no Student with id "+sId+"\nEnter valid Student id to update.");
								}
								break;
							case 4:
								System.out.print("\nEnter Student Id(for who you want to update Course): ");
								int stuId = sc.nextInt();
								sc.nextLine();
								String newCourse; 
								if(manager.searchById(stuId))
								{
									while(true)
									{
										System.out.print("\nEnter Student new Course : ");
										newCourse = sc.nextLine();
										if(!newCourse.trim().isEmpty())
											break;
										System.out.println("\nInvalid Course (only spaces are not accepted).");
									}
									manager.updateCourse(stuId,newCourse);
								}
								else
								{
									System.out.println("\nThere is no Student with id "+stuId+"\nEnter valid Student id to update.");
								}
								break;
							case 5:
								System.out.print("\nEnter Student Id(for who you want to update Marks): ");
								int studentId = sc.nextInt();
								if(manager.searchById(studentId))
								{
									double newMarks = 0.0;
									while(true)
									{
										System.out.print("\nEnter Student new marks: ");
										newMarks = sc.nextDouble();
										if(newMarks >= 1.0 && newMarks <= 10.0)
											break;
										System.out.println("Enter valid marks between 0.0 to 10.0 ");
									}
									manager.updateMarks(studentId,newMarks);
								}
								else
								{
									System.out.println("\nThere is no Student with id "+studentId+"\nEnter valid Student id to update.");
								}
								break;
							default :
								System.out.println("\nEnter a valid operation.");
								break;
						}
						break;
					case 5:
						System.out.println("---Sorting Students---");
						System.out.print("1.By Id \n2.By Name \n3.By Course \n4.By Age \n5.By Marks \nChoose one option by which you want to sort : ");
						int select = sc.nextInt();
						switch(select)
						{
							case 1:
								manager.sortById();
								break;
							case 2:
								manager.sortByName();
								break;
							case 3:
								manager.sortByCourse();
								break;
							case 4:
								manager.sortByAge();
								break;
							case 5:
								manager.sortByMarks();
								break;
							default:
								System.out.println("\nEnter a valid number.");
								break;
						}
						break;
					case 6:
						System.out.print("\n1.By Id \n2.By Name \n3.By Age \n4.By Course \n5.By Marks \nChoose by which you want to view student details : ");
						int view = sc.nextInt();
						sc.nextLine();
						switch(view)
						{
							case 1:
								System.out.print("\nEnter Student Id to view Details : ");
								int Id = sc.nextInt();
								manager.viewById(Id);
								break;
							case 2:
								System.out.print("\nEnter Student Name to view Details : ");
								String Name = sc.nextLine();
								manager.viewByName(Name);
								break;
							case 3:
								System.out.print("\nEnter Student Age to view Details : ");
								int Age = sc.nextInt();
								manager.viewByAge(Age);
								break;
							case 4:
								System.out.print("\nEnter Student Course to view Details : ");
								String Course = sc.nextLine();
								manager.viewByCourse(Course);
								break;
							case 5:
								System.out.print("\nEnter Student Marks to view Details : ");
								double mark = sc.nextDouble();
								manager.viewByMarks(mark);
								break;
							default:
								System.out.println("Enter a valid Number.");
								break;
						}
						break;
					case 7:
						manager.printDetails();
						break;
					default:
						System.out.println("Enter a valid Number.");
						break;
				}
				if(choice == 8)
					break;
			}
			catch(InputMismatchException e)
			{
				System.out.println("Enter a valid input!!..");
				sc.nextLine();
			}
		}
	}
}
