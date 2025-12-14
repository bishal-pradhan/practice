package pratice.nareshit.array;

import java.util.Arrays;
import java.util.Scanner;

public class RemoveFirstOccur {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter asize");
		int size=sc.nextInt();
		int[] arr= new int[size];
		System.out.println("Enter a Array");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("before : "+Arrays.toString(arr));
		System.out.println("Enter a Element");
		int ele=sc.nextInt();
		
		  int index = -1;//2
		   for(int i = 0;i<arr.length;i++) {
		       if(ele == arr[i]) {
		           index = i;
		           break;
		       }
		   }
		   
		   if(index!=-1) {
		       int[] res = new int[arr.length-1];
		       int rIndex = 0;
		       for(int i = 0;i<arr.length;i++) {
		           if(i!=index) {
		               res[rIndex++] = arr[i];
		           }
		       }
		       System.out.println(Arrays.toString(arr));
		       System.out.println(Arrays.toString(res));
		       
		   }else {
		       System.out.println("Element not found..");
		   }  

	}

}
