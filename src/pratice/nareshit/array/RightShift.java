//Ques - 6 
//--------------
//Daily Task Rotation in a Team
//
//Team tasks are assigned in the order:
//[1,2,3,4,5]
//Every 2 days, Lina needs to rotate tasks left by k = 2 so everyone gets a new task.
//Expected Output:
//[3,4,5,1,2]

package pratice.nareshit.array;

import java.util.Arrays;

public class RightShift {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {20,40,60,10,50,22};
		 System.out.println("Before shifting : " + Arrays.toString(a));
		int n=3;
		n=n%a.length;
		while(n!=0) {
			int temp=a[a.length-1];
			for(int i=a.length-1;i>0;i--) {
				a[i]=a[i-1];
			}
			a[0]=temp;
			n--;
			
		}
		
		 System.out.println("After shifting : " + Arrays.toString(a));
	}

}
