package javasessions;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		
		// two dimensional array
		
//		int arr[][] = new int[1][3];
//		
//		arr[0][0] = 10;
//		arr[0][1] = 20;
//		arr[0][2] = 30;
		
//		System.out.println(arr[0][1]);  //20
		
		int num[][] = {{10, 20, 30}, {85, 63, 72}, {56, 40, 73}};
		
		System.out.println(num.length);
		
		for(int x=0; x<num.length; x++) {
			for(int y=0; y<num.length; y++) {
				System.out.println(num[x][y]);
			}
			System.out.println();
		}
		
		
		int[][] arr1 = { { 1, 2 }, { 3, 4 } };
		System.out.println(arr1.length);
     	// Printing the Array
       for (int i = 0; i < arr1.length; i++){
           for (int j = 0; j < arr1.length; j++)
               System.out.print(arr1[i][j]+" ");
         	System.out.println();
   	}
		
	}

}
