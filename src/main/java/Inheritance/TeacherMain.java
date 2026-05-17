package Inheritance;

public class TeacherMain extends Student {

	public void display()
	{
		System.out.println("This is Teacher class: ");
	}
	
	public static void main(String[] args) {
		
		TeacherMain ts = new TeacherMain();
		ts.show();
		ts.display();
	}
}
