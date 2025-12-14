//ues - 4
//--------------
// Display Order History from Newest to Oldest
//
//An app stores user order amounts in chronological order:
//int[] orders = {5,10,15,20};
//When the user views their order history, Bob must show it in reverse order (newest first):
//Expected Output:
//{20,15,10,5}
package pratice.nareshit.array;

import java.util.Arrays;

public class ReverseOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {5,10,15,20,25,30};
		int[] brr=new int[arr.length];
		System.out.println("Before "+Arrays.toString(arr) ) ;
		for (int i = 0; i < arr.length; i++) {
            brr[i] = arr[arr.length - 1 - i];
           
        }

		System.out.println("after "+Arrays.toString(brr)) ;
		

	}

}
