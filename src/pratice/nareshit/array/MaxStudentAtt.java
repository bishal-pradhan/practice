//Q3)An online course platform tracks the number of students attending
//live classes each day. The instructor wants to know the day with the
//highest attendance to evaluate the most engaging session.
//Requirement:
//Write a Java program that stores the attendance for each day in an array
//and finds the maximum attendance recorded.

package pratice.nareshit.array;

import java.util.Arrays;
import java.util.Scanner;


public class MaxStudentAtt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("How Many days wants to Store");
		int size=sc.nextInt();
		int[] a=new int[size];
		System.out.println("Enter "+size+" days wants to Find max attendents");
		
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
			
		}
		int index=0;
		int max=a[0];
		for(int n: a) {
			index++;
			if(max<n) {
				max=n;
				
			}
			
		}
		System.out.println("The 7 days List :"+Arrays.toString(a));
		System.out.println("max attendents is :"+max+" at days of "+index);
	}




	}


