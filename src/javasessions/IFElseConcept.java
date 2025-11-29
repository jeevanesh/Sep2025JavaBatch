package javasessions;

public class IFElseConcept {

	public static void main(String[] args) {
		
		int a = 10;
		int b = 20;
		
//		if(a == b) { //false
//			System.out.println("Pass");
//		}
//		else{
//			System.out.println("Fail");
//		}
//		
//		if(a < b) {
//			System.out.println("Pass");
//		}
//		else {
//			System.out.println("Fail");
//		}
		
//		if(true) {
//			System.out.println("hi");
//		}
//		else {  // dead code
//			System.out.println("Bye");
//		}
		
		if(false) { // dead code
			System.out.println("Hello");
		}
		
		System.out.println("-----------------------");
		
		
		// nested if-if-if else
		int number = 94;
		if (number <= 100) {// true
			if (number >= 95) {// false
				System.out.println("Grade A");
				if (number == 100) {
					System.out.println("Grade A++");
					System.out.println("eligible for MBA");
				}
			} else {
				if (number >= 75) {// false
					System.out.println("Grade B");
				} else {
					System.out.println("Grade C");
				}
			}
		} else {
			System.out.println("...invalid marks...");
		}
		
		
	}

}
