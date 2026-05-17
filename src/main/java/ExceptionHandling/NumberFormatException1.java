package ExceptionHandling;

public class NumberFormatException1 {
	
	public static void main(String[] args) {
		
		String str1 = "ankit";
		
		
		int a;
		try 
		{
			a= Integer.parseInt(str1);
			System.out.println(a);
		}
		catch(NumberFormatException n)  //NumberFormatException NumberFormatException
		{
			System.out.println("String "+str1+" can't be converted to Integer");
		}
		
		System.out.println("main method ended");
	}

}
