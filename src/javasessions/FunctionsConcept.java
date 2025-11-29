package javasessions;

public class FunctionsConcept {

	// addition method
	public static void sum() {
		int a = 10;
		int b = 65;
		
		System.out.println(a+b);
	}
	
	// substraction method
	public static void sub(int x, int y) {
		System.out.println(x-y);
	}
	
	// multiplication method
	public static int mult(int p, int m) {
		return p*m;
	}
	
	public static double mult(double p, int m) {
		return p*m;
	}
	
	public static void main(String[] args) {
		
		sum();
		
		sub(30, 10);
		
		int result = mult(80, 2);
		System.out.println(result);
		
		sub(56, 20);
		sub(80, 50);
		sub(30, 60);
		sub(80, 78);
		
		System.out.println(mult(10.5, 2));
		
	}

}
