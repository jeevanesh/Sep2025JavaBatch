package javasessions;

public class StringConcatenation {

	public static void main(String[] args) {
		
		String a = "Java";
		String b = "Training";
		
		int x = 1;
		int y = 2;
		
		System.out.println(a+b); // JavaTraining
		System.out.println(a + " " + b); // Java Training
		
		System.out.println(a+10); // Java10
		
		System.out.println(10+5); // 15
		System.out.println(x+y); // 3
		
		System.out.println(a+x); //Java1
		System.out.println(x+a+b); //1JavaTraining
		System.out.println(a+x+y);  // Java12
		System.out.println(x+y+a); // 3Java
		
		System.out.println(a+(x+y));  //Java3
		
	}

}
