import java.util.*;
class Main
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		HashMap<Integer,String> map = new HashMap<>();
		map.put(201,"Ramya");
		map.put(215,"Gnapika");
		map.put(1097,"Manoj");
		map.put(110,"Mallika");
		map.put(120,"Muni Prasad");
		while(true)
		{
			System.out.print("\n1.Add Student \n2.Remove Student by key \n3.Remove Student by value \n4.Search Student by key \n5.Search Student by value \n6.Display Students \n7.Exit \nselect which operation to perform : ");
			int choice = sc.nextInt();
			switch(choice)
			{
				case 1:
					System.out.print("\nEnter Student ID : ");
					int No = sc.nextInt();
					sc.nextLine();
					System.out.print("\nEnter Student Name : ");
					String name = sc.nextLine();
					map.put(No,name);
					System.out.println("Added ("+No+","+name+") successfully into the map\n");
					break;
				case 2:
					System.out.print("\nEnter Student ID to remove : ");
					int id = sc.nextInt();
					map.remove(id);
					System.out.println("Successfully removed student with id "+id+"\n");
					break;
				case 3:
					sc.nextLine();
					System.out.print("\nEnter Student Name to remove : ");
					String sName = sc.nextLine();
					map.entrySet().removeIf(entry -> entry.getValue().equals(sName));
					System.out.println("Successfully removed student with name "+sName+"\n");
					break;
				case 4:
					System.out.print("\nEnter Student ID to search : ");
					int rollNo = sc.nextInt();
					if(map.containsKey(rollNo))
						System.out.print("\n"+rollNo+" is present inside map \n");
					else
						System.out.print("\n"+rollNo+"is not present inside map \n");
					break;
				case 5:
					sc.nextLine();
					System.out.print("\nEnter Student Name to search : ");
					String studentName = sc.nextLine();
					boolean present = false;
					int key = -1;
					for(Map.Entry<Integer,String> entry : map.entrySet())
					{
						if(entry.getValue().equals(studentName))
						{
							present=true;
							key = entry.getKey();
							break;
						}	
					}
					if(present){	
						System.out.print("\n"+studentName+" is present inside map with key "+key+"\n");
					}
					else
						System.out.print("\n"+studentName+" is not present inside map\n");
					break;
				case 6:
					System.out.println("ID\t\tName");
					for(Map.Entry<Integer,String> entry : map.entrySet())
					{
						System.out.println(entry.getKey()+"\t\t"+entry.getValue());
					}
					break;
			}
			if(choice == 7)	break;
		}
	}
}
