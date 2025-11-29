package ClassAndObject;

public class Employee {

	String name;
	int age;
	boolean isPermanent;
	double salary;
	char gender;

	public static void main(String[] args) {
		
		Employee emp = new Employee();
		
		System.out.println(emp.name);
		System.out.println(emp.age);
		System.out.println(emp.isPermanent);
		System.out.println(emp.salary);
		System.out.println(emp.gender);
		
		emp.name = "John";
		emp.age = 30;
		emp.isPermanent = true;
		emp.salary = 50000.00;
		emp.gender = 'm';
		
		System.out.println(emp.name);
		System.out.println(emp.age);
		System.out.println(emp.isPermanent);
		System.out.println(emp.salary);
		System.out.println(emp.gender);
		
		Employee emp2 = new Employee();
		emp2.name = "Desy";
		emp2.age = 25;
		emp2.isPermanent = false;
		emp2.salary = 20000;
		emp2.gender = 'f';
		
		System.out.println("********************************");
		
		System.out.println(emp2.name);
		System.out.println(emp2.age);
		System.out.println(emp2.isPermanent);
		System.out.println(emp2.salary);
		System.out.println(emp2.gender);
		
	}

}
