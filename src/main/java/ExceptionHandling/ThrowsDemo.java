package ExceptionHandling;

public class ThrowsDemo {

	
	public static void main(String[] args)  // throws InterruptedException - user to 1st way //InterruptedException checked Exception
		{	
	/*	for(int i = 1; i<=10; i++)   //1st Way
		{
			System.out.print(i);
			Thread.sleep(1000);
		}
		
	*/	
	for (int k = 1; k <= 10; k++) // 2nd way using TryCatch block
	{
		try {
			System.out.println(k);
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			System.out.println(k);
		}
	}
}
}
