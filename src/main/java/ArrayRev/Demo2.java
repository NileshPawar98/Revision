package ArrayRev;

public class Demo2 {

	public static void main(String[] args) {

	//	int[] arr;  //  declaration
	//	arr = new int[3]; //creation
		
/*		int[] arr = new int[3];  // declaration & creation
 
		
		//initlize
		arr[0] = 101;
		arr[1] = 102;
		arr[2] = 103;
	*/
		
		// declaration, creation & initlization in single line
		int[] arr = {101, 102, 103};
		
		for(int i=0; i<arr.length; i++)
		{
			System.out.println(arr[i]);
		}
		System.out.println();
		for(int no : arr)
		{
			System.out.println(no);
		}
		
		
		
	}

}
