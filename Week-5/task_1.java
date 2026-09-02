import studentManagement.students;
class Main
{
	public static void main(String[] args)
	{
		students st = new students(201,"Ramya","DAA");
		System.out.println("---Details 0f Student-1---");
		System.out.println("Student Id : "+st.studentId);
		System.out.println("Student Name : "+st.studentName);
		System.out.println("Course Opted: "+st.Course);
		
		students st1 = new students(1097,"Manoj","VLSI");
		System.out.println("---Details 0f Student-2---");
		System.out.println("Student Id : "+st1.studentId);
		System.out.println("Student Name : "+st1.studentName);
		System.out.println("Course Opted: "+st1.Course);
	}
}
		
