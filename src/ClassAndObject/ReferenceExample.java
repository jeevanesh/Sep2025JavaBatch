package ClassAndObject;

class Person {
	String name;
}

public class ReferenceExample {
	
	public static void modifyObject(Person p) {
		p.name = "Anvi";
		System.out.println("Inside method: name = " + p.name);  // Anvi
	}

	public static void main(String[] args) {
		Person person = new Person();
		person.name = "Jeevanesh";
		modifyObject(person);  //Anvi
		System.out.println("After method call: name = " + person.name);  // Anvi
	}
}
