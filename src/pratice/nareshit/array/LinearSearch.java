//1. Linear Search – Find User By ID
//
//Question:
//Your system stores a list of user IDs. Given a target ID, find the index where the user is stored. If not present, return -1.
//
//Input:
//
//User IDs: [101, 203, 305, 450, 500]
//Target ID: 305
//
//
//Output:
//
//User found at index: 2
package pratice.nareshit.array;

import java.util.Arrays;
import java.util.Scanner;

public class LinearSearch {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a size");
		int size= sc.nextInt();
		int[] arr= new int[size];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("User id:"+Arrays.toString(arr));
		System.out.println("Enter a Search Element");
		int sec=sc.nextInt();
		int index=0;
			if(arr[index]==sec) {
				System.out.println("match found at Index"+i);
			}else {
				System.out.println("Match Not Found!");
			}
			
		

	}

}
