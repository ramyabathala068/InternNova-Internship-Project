import java.util.*;
abstract class Shape
{
	Scanner sc = new Scanner(System.in);
	abstract void calculateArea();
	void showMessage()
	{
		System.out.println("Calculate area of shapes");
	}
}
class Circle extends Shape
{
	@Override
	void calculateArea()
	{
		System.out.print("Enter radius of circle : ");
		int r = sc.nextInt();
		System.out.println("\nArea of the Circle : "+(3.14 * r * r));
	}
}
class Rectangle extends Shape
{
	@Override
	void calculateArea()
	{
		System.out.print("Enter length of rectangle : ");
		int l = sc.nextInt();
		System.out.print("\nEnter breadth of rectangle : ");
		int b = sc.nextInt();
		System.out.println("\nArea of the Rectangle : "+(l * b));
	}
}
class Main
{
	public static void main(String[] args)
	{
		Circle c = new Circle();
		c.showMessage();
		c.calculateArea();
		System.out.println();
		Rectangle r = new Rectangle();
		r.showMessage();
		r.calculateArea();
	}
}
