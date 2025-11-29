package ClassAndObject;

public class Employee2 {
	
	// constructor
	public Employee2() {
		System.out.println("constructor with 0 parameter");
	}
	
	public Employee2(String name) {
		System.out.println("constructor with 1 parameter: " + name);
	}
	
	public Employee2(int age, double salary) {
		System.out.println("constructor with 2 parameters: "+ age + "  " + salary);
	}
	
	public static void main(String[] args) {

		Employee2 emp = new Employee2();
		Employee2 emp2 = new Employee2("Ravi");
		Employee2 emp3 = new Employee2(30, 50000.00);

	}
}

