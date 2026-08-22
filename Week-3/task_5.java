import java.util.*;
class OverLoading
{
	public int calculateMax(int a,int b)
	{
		if(a > b)	return a;
		else
			return b;
	}
	public double calculateMax(double a,double b)
	{
		if(a > b)	return a;
		else
			return b;
	}
	public int calculateMax(int a,int b,int c)
	{
		if(a > b && a > c)	return a;
		else if(b > a && b > c)	return b;
		else
			return c;
	}
}
class Vehicle
{
	public void start()
	{
		System.out.println("Vehicle is starting....");
	}
}
class Car extends Vehicle
{
	@Override
	public void start()
	{
		System.out.println("Car is starting....");
	}
}
class Bike extends Vehicle
{
	@Override
	public void start()
	{
		System.out.println("Bike is starting.....");
	}
}
class Main
{
	public static void main(String[] args)
	{
		OverLoading obj1 = new OverLoading();
		System.out.println("---Method Overloading(CalculateMax method with different parameters)---");
		System.out.println("with 2 integer parameters");
		System.out.println("Max(20,56) : "+obj1.calculateMax(20,56));
		System.out.println("with 2 double parameters");
		System.out.println("Max(50.234,50.237) : "+obj1.calculateMax(50.234,50.237));
		System.out.println("with 3 integer parameters");
		System.out.println("Max(20,56,94) : "+obj1.calculateMax(20,56,94));
		
		System.out.println("\n-----METHOD OVERRIDING-----");
		Car c = new Car();
		c.start();
		Bike b = new Bike();
		b.start();
	}
}
