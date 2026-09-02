import java.io.*;
import java.util.*;
class Main
{
	public static void main(String[] args)
	{
		String file = "sample.txt";
		try
		{
			File myFile = new File(file);
			if(myFile.createNewFile())
			{
				System.out.println("Created file Successfully");
			}
			else
			{
				System.out.println("The file you create already exists");
			}
		}
		catch(IOException e)
		{
			System.out.println("There was an error in creating the file");
			e.printStackTrace();
		}
		
		try
		{
			FileWriter writer = new FileWriter(file);
			writer.write("Student Id    : 201\n");
			writer.write("Student Name  : Ramya\n");
			writer.write("Student CGPA  : 9.2\n");
			writer.write("Courses Opted : JAVA,HTML,CSS,JAVA SCRIPT");
			writer.close();
			System.out.println("Successfully write data to the file");
		}
		catch(IOException e)
		{
			System.out.println("There was an error in writing data to the file");
			e.printStackTrace();
		}
		try
		{
			File myFile = new File(file);
			Scanner read = new Scanner(myFile);
			System.out.println("-----Contents of the file-----");
			while(read.hasNextLine())
			{
				String data = read.nextLine();
				System.out.println(data);
			}
			read.close();
		}
		catch(IOException e)
		{
			System.out.println("There was an error in reading file contents");
			e.printStackTrace();
		}
	}
}
