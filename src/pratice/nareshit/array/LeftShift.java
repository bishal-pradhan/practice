/*//Rotating Playlist – Next Song Feature
//
//A music app stores the playlist as:
//[10,20,30,40,50]
//When the user presses Next, the playlist rotates left by 1:
//Output:
//[20,30,40,50,10]*/

package pratice.nareshit.array;

import java.util.Arrays;

public class LeftShift {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {10,20,30,40,50};
		System.out.println("Before :"+Arrays.toString(arr));
		int temp=arr[0];
		for(int i=0;i<arr.length-1;i++) {
			arr[i]=arr[i+1];
			
		}
		arr[arr.length-1]=temp;
		System.out.println("After shifting : " + Arrays.toString(arr));

	}

}
