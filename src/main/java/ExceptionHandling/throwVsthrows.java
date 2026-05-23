package ExceptionHandling;

public class throwVsthrows    {

	void div(int a, int b)  throws ArithmeticException
	{
		if(b==0)
		{
			throw new ArithmeticException();
		}
		else
		{
			int c=a/b;
			System.out.println(c);
		}
	}
	public static void main(String[] args)  {
		
		throwVsthrows t = new throwVsthrows();
		
		try {
		t.div(20, 2);
		}
		catch(Exception e)
		{
			System.out.println("The value of b is Zero");
		}
		

	}
}
