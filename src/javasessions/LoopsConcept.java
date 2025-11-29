package javasessions;

public class LoopsConcept {

	public static void main(String[] args) {

		// for loop
		// while loop
		// do-while loop
		
		
		
		// for loop
		
//		for (initialization; termination; increment) {
//		    // statement(s) to be executed
//		}
		
//		System.out.println("1");
//		System.out.println("2");
//		System.out.println("3");
//		System.out.println("4");
//		System.out.println("5");
		
		
//		for(int i=1; i<=5; i++) {
//			System.out.println(i);
//		}
//	
//		System.out.println("----------------");
//		
//		for(int j=5; j>=1; j--) {
//			System.out.println(j);  // 5  4  3  2  1  
//		}
		
		
		
		// while loop
		
//		int count = 1;
//		while(count <=5) {
//			System.out.println(count);
//			count++;
//		}
//		System.out.println("loop exit");
//		
//		int x = 5;
//		while(x >=1) {
//			System.out.println(x);
//			x--;
//		}
//		System.out.println("loop exit");
		
		
		
		// do-while loop
		int y = 1;
		
		do {
			System.out.println("hi");
			y++;
		} while (y <= 5);
		
		System.out.println("----------");
		
		int p = 1;
		while (p <= 10) {
			System.out.println(p);// 12345
			if (p == 5) {// t
				System.out.println("hello selenium");
				break;
			}
			p++;// 5
		}
		System.out.println("----------");
		
		
		
		
	}

}
