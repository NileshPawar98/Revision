package ExceptionHandling;

public class TryCatch {

	public static void main(String[] args) {
		
		System.out.println("Main method started");
		
		int a=10,b=0,c;
		
		
		try {
			c=a/b;   //c=10/0
			System.out.println(c);
		} catch (ArithmeticException e) {
			
			System.out.println("Can't Devide by zero");
			}
		
		
		
		System.out.println("main method ended");
		
	}
}
