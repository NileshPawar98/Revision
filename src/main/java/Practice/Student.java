package Practice;

public class Student {

	String name;
	int rollno;
	
	Student(String name, int rollno)
	{
		
		this.name=name;
		this.rollno=rollno;
		
	}
	
	void dis()
	{
		System.out.println(name +" "+rollno);
		
	}
	
	public static void main(String[] args) {
		
		Student st1 = new Student("Nakul", 24);
		Student st2 = new Student("Bipul", 25);
		
		st1.dis();
		st2.dis();
				
	}
	
}
