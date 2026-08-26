import java.util.*;
class stringBuilder
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		StringBuilder str = new StringBuilder("Welcome to Internship program");
		System.out.println("Initial String : "+str);
		System.out.println("Appending Text to String");
		System.out.print("Enter text to append : ");
		String extra = sc.nextLine();
		str.append(" "+extra);
		System.out.println("\nString after appending text : "+str+"\n");
		System.out.println("Insert text at specified position");
		System.out.print("Enter index where you want to insert : ");
		int index = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter text you want to insert : ");
		String insert = sc.nextLine();
		str.insert(index,insert);
		System.out.println("\nString after inserting text : "+str+"\n");
		System.out.println("Replacing a part of String");
		str.replace(21,32," Intern ");
		System.out.println("\nString after replacing text : "+str+"\n");
		System.out.println("Reversing the updated String");
		str.reverse();
		System.out.println("String after reversing : "+str);
	}
}
