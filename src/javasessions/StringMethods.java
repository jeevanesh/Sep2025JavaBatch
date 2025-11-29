package javasessions;

public class StringMethods {

	public static void main(String[] args) {
		
		String str = "Hello-Selenium";
		System.out.println(str);
		System.out.println(str.length());
		
		// charAt
		System.out.println(str.charAt(0));
//		System.out.println(str.charAt(13));
		System.out.println(str.charAt(str.length()-1));
		
		// indexOf
		System.out.println(str.indexOf('o'));
		System.out.println(str.charAt(4));
		
		// split
		String[] word = str.split("-");
		System.out.println(word[0]); // Hello
		System.out.println(word[1]);  // Selenium
		
		// replace
		String dob = "20/01/1990";
		// 20-01-1990
		String newDob = dob.replace('/', '-');
		System.out.println(newDob);
		
		// trim
		String emp = "    Jeevanesh     ";
		System.out.println(emp);
		
		System.out.println(emp.trim());
		
		String city = "MuMBai";
		String modCity = city.toLowerCase();      // toLowerCase
//		System.out.println(city.toLowerCase());
		System.out.println(city.toUpperCase());   // toUpperCase
		
		// equals
		if(modCity.equals("mumbai")) {
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
		
		// equalsIgnoreCase
		String t1 = "hello selenium";
		String t2 = "hello Selenium";
		System.out.println(t1.equals(t2));// false
		System.out.println(t1.equalsIgnoreCase(t2));// true
		
		//contains
		String messg = "welcome admin";
		if (messg.contains("admin")) {
			System.out.println("PASS");
		} else {
			System.out.println("FAIL");
		}

		// substring
		String orderMesg = "my order id is 12345";
		System.out.println("length: " +orderMesg.length());  // 20
		System.out.println(orderMesg.substring(6));
		System.out.println(orderMesg.substring(0, 11));
		System.out.println(orderMesg.substring(orderMesg.length()-5, orderMesg.length()));
		
		
		
		
		
	}

}
