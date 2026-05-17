package StringRev;

public class FirstCode {


	public static void main(String[] args) {
		
		String name = "rahul";
		
		String res = name.concat(" pawar");  // Concat method
		System.out.println(name);  // String is immutable in java because we can not change Original object in java
		System.out.println(res);
		
		
		String k = " welcome ";
		System.out.println(k.trim());   // .trim() - it removes spaces form left and right from string
		
		System.out.println(k.charAt(2));   //.charat() - it pick character based on index and index start from 0
		
		System.out.println(k.contains("come"));  //.contains() - it check whether sub string is part of main string and it return boolean value
		
		String j = "Welcome";
		System.out.println(k.equals(j));  //.equals() - It will check whether both string are equal
		String m = "welcome";
		
		System.out.println(j.equalsIgnoreCase(m));  // .equalsIgnoreCas() - It will ignore the case upper case or lower case and it will return boolean value
		
		String s = "";
		System.out.println(s.isEmpty()); // .isEmpty() - It will return the whether the string is empty or not
		
		System.out.println(s.isBlank());  // .isBlank() -  It will return the whether the string is blank or not
		
		String a = "Hello Payal";
		System.out.println(a.replace("Payal", "Sayali"));  // it replace the string
		System.out.println(a.toUpperCase());  // It converts string to uppercase
		System.out.println(a.toLowerCase()); // converts string to lowercase
		
		String b = "Ganupawar98@gmail.com";  // It split into 2 string
		String c[] = b.split("@");
		System.out.println(c[0]);
		System.out.println(c[1]);
		
		
		
	}
}
