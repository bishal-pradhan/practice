package pratice.nareshit.array;

import java.util.Arrays;
import java.util.Scanner;

public class EnterSpecificIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Sizeof Arrays");
		int size=sc.nextInt();
		int[] arr= new int[size];
		System.out.println("Enter a Element of Arrays");
		for(int i=0;i<arr.length;i++) {
			
			arr[i]=sc.nextInt();
		}
		System.out.println("Before : "+Arrays.toString(arr));
		System.out.println("Enter a  Add Element of Arrays");
		int ele=sc.nextInt();
		System.out.println("Enter a  Index Element of Arrays");
		int index=sc.nextInt();
		if(index<0 || index>arr.length) {
			System.out.println("Invalid Index.......");
		}else {
			int[] res= new int[arr.length+1];
			for(int i=0;i<arr.length;i++) {
				res[i]=arr[i];
			}
			System.out.println("Before : "+Arrays.toString(res));
			
			for(int i=res.length-1;i>index;i--) {
				res[i]=res[i-1];
				
			}
			res[index]=ele;
			System.out.println("After : "+Arrays.toString(res));
		}
		
		
		
		
		
	}

}
