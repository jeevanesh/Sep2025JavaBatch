package ClassAndObject;

public class CallByValueExample {

	public static void modifyValue(int x) {
		x = x + 10;
		System.out.println("Inside method: x = " + x);
	}

	public static void main(String[] args) {
		int num = 20;
		modifyValue(num);
		System.out.println("After method call: num = " + num);
	}

}
