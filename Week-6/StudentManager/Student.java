package StudentManager;
public class Student
{
	private String studentName;
	private int studentId;
	private int studentAge;
	private String course;
	private double marks;
	
	public Student(String name,int id,int age,String branch,double marks)
	{
		setName(name);
		setId(id);
		setAge(age);
		setCourse(branch);
		setMarks(marks);
	}
	
	public void setId(int id)
	{
		if(id > 200000 && id < 202000)
			this.studentId = id;
	}
	public void setName(String name)
	{
		if(name != null && !name.trim().isEmpty()) {
        	this.studentName = name;
    	}
	}
	public void setAge(int age)
	{
		if(age >= 6 && age <= 25) {
        	this.studentAge = age;
    	}
	}
	public void setCourse(String branch)
	{
		if(branch != null && !branch.trim().isEmpty()) {
        	this.course = branch;
    	}
	}
	public void setMarks(double marks)
	{
		if(marks >= 1.0 && marks <= 10.0) {
        	this.marks = marks;
    	}
	}
	public String getName()
	{
		return this.studentName;
	}
	public int getId()
	{
		return this.studentId;
	}
	public int getAge()
	{
		return this.studentAge;
	}
	public String getCourse()
	{
		return this.course;
	}
	public double getMarks()
	{
		return this.marks;
	}
	public void displayDetails()
	{
		System.out.println("Name : " + studentName);
		System.out.println("ID : " + studentId);
		System.out.println("Age : " + studentAge);
		System.out.println("Course : " + course);
		System.out.println("Marks : " + marks);
	}
}
