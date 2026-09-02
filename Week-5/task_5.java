import java.util.*;
class PrintNumbers implements Runnable
{
	@Override
	public void run()
	{
		System.out.println("Executing PrintNumbers Thread");
		for(int i=0;i<10;i++)
			System.out.print(i+1+" ");
		System.out.println();
		try
		{	Thread.sleep(3000); }
		catch(InterruptedException e)
		{
			System.out.println("Thread got interrupted");
			e.printStackTrace();
		}
	}
}
class PrintMsg implements Runnable
{
	@Override
	public void run()
	{
		System.out.println("Executing PrintMessage Thread");
		for(int i=0;i<5;i++)
			System.out.println("Learning Java MultiThreading");
		try
		{	Thread.sleep(2000); }
		catch(InterruptedException e)
		{
			System.out.println("Thread got interrupted");
			e.printStackTrace();
		}
	}
}
class Main
{
	public static void main(String[] args)
	{
		PrintNumbers taskOne = new PrintNumbers();
		PrintMsg taskTwo = new PrintMsg();
		
		Thread t1 = new Thread(taskOne);
		Thread t2 = new Thread(taskTwo);
		
		t1.start();
		t2.start();
	}
}		
