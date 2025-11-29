package javasessions;

public class ArithMeticOperations {

	public static void main(String[] args) {
		
		// Arthmetic operators: +, -, *, /, %, ++, --
		
		int a = 7;
		int b = 2;
		System.out.println(a+b);  //9
		System.out.println(a-b);  //5
		System.out.println(a/b);  //3
		System.out.println(a%b); //1
		
		System.out.println("a = " + a++); //post increment  //7
		System.out.println("After post increment: a = " + a); // 8
		
		
		float m = 1.2f;
		float n = 3.5f;
		System.out.println(m+n);
		
		char ch = 'a';
		System.out.println(ch);  // a
		
		char th = 99;
		System.out.println(th); // c
		
		char ph = 'b';
		System.out.println(ch + ph);  //195
		
		
//		System.out.println(10/0);  // java.lang.ArithmeticException: / by zero
		System.out.println(0/10);  // 0
		
		System.out.println(2.5/0);  // Infinity
		System.out.println(0/2.5);  //0.0
		System.out.println(2.5/0.0);  // Infinity
		System.out.println(0.0/2.5);  // 0.0
		System.out.println(0.0/0.0);  // Nan --> Not a number
		System.out.println(0/0);  // java.lang.ArithmeticException: / by zero
		
		
		
		
		
		
		
		
		
		// Relational operators: ==, !=,  <, >, <=, >=
		
		int x = 6;
		int y = 6;
		
		System.out.println(x == y);  // False
		System.out.println(x != y); // True
		
//		if(x == y) {
//			System.out.println("Equal");
//		}
//		else {
//			System.out.println("Not Equal");
//		}
		
//		if(x != y) {
//			System.out.println("Not Equal");
//		}
//		else {
//			System.out.println("Equal");
//		}
		
	System.out.println(x < y); // False
	System.out.println(x > y);  //True
	
	System.out.println(x <= y);  // true  6 <= 6
	System.out.println(x >= y); // true  6 >= 6
	
	
	
	
	
	
		
		
		
		
		
	}

}
