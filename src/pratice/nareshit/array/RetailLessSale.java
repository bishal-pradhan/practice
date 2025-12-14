//A retail store records the number of items sold per day over a week.
//Management wants to analyze on which day the least number of items were sold.
//Requirement:
//Write a Java program that takes the number of items sold each day for 7
//days in an array and finds the minimum value among them, representing the
//day with the least sales.

package pratice.nareshit.array;

import java.util.Scanner;
import java.util.Arrays;



public class RetailLessSale {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("How Many days wants to Store");
		int size=sc.nextInt();
		int[] a=new int[size];
		System.out.println("Enter "+size+" days wants to Find least sale");
		
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
			
		}
		int min=a[0];
		for(int n: a) {
			if(min>n) {
				min=n;
			}
			
		}
		System.out.println("The 7 days List :"+Arrays.toString(a));
		System.out.println("min sale is :"+min);
	}

}
