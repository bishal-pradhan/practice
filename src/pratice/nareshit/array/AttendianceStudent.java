//Find the Student With Minimum Attendance
//[Use for each loop]
//
//Question:
//A class has attendance records of students stored in an integer array (out of 100 days).
//Write a Java program to find the minimum attendance and the student index.
//
//Input:
//[87, 65, 92, 45, 76, 58, 90]
//
//Output:
//Minimum Attendance = 45 (Student Index = 3)


package pratice.nareshit.array;

import java.util.Scanner;

public class AttendianceStudent {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a array size u need");
		int size=sc.nextInt();
		
		int[] arr=new int[size];
		for(int i=0;i<=size-1;i++) {
			arr[i]=sc.nextInt();
		}
//		for(int i=0;i<arr.length;i++) {
//			System.out.println(arr[i]);
//		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<=45) {
				System.out.println("Minimum Attendance = "+arr[i]+" (Student Index = "+arr[i].ofindex+")");
			}
		}
	}

}
