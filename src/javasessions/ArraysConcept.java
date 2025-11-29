package javasessions;

public class ArraysConcept {

	public static void main(String[] args) {

//		int a = 10;
//		int b = 20;
//		int c = 30;

		// Array
		int arr[] = { 10, 20, 30, 40, 50, 60, 70, 67, 58, 20, 30, 75, 56 };
		System.out.println("Array size is: " + arr.length);

		for (int j = 0; j < arr.length; j++) {
			System.out.println(arr[j]);
		}

		System.out.println("==================");

		int[] numbers = new int[5]; // fixed-size array
		numbers[0] = 10;
		numbers[1] = 20;
		numbers[2] = 30;
		numbers[3] = 40;
		numbers[4] = 50;
//		numbers[5] = 60;

		System.out.println("array size: " + numbers.length); // 5
//		System.out.println(numbers[5]);  // ArrayIndexOutOfBoundsException
//		System.out.println(numbers[2]);

		// iterate array
		for (int i = 0; i < numbers.length; i++) {
			System.out.println(numbers[i]); // 0 1 2 3 4
		}

		System.out.println("==================");

		// for each loop

		int emp_id[] = { 101, 508, 306, 970, 110 };

//		for(int k=0; k < emp_id.length; k++) {
//			System.out.println(emp_id[k]);
//		}

		for (int e : emp_id) {
			System.out.println("empid: " + e);
		}
		
		System.out.println("==================");

		String[] fruits = { "Apple", "Banana", "Cherry", "kiwi" };
		for (String fruit : fruits) {
			System.out.println("Fruit: " + fruit);
		}

	}

}
