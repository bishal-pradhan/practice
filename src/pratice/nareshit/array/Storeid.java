//Q1) A college has a new online registration system for events. Each student
//registering for an event is given a unique registration ID. The college
//wants to dynamically store these registration IDs as students register
//one by one.
//Requirement:
//Write a Java program that allows dynamic insertion of registration IDs
//into an array using Scanner. After all registrations are complete, display
//all stored registration IDs.

package pratice.nareshit.array;

import java.util.Arrays;
import java.util.Scanner;

public class Storeid {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("How Many Students wants to register");
		int size=sc.nextInt();
		int[] a=new int[size];
		System.out.println("Enter "+size+" Students IDs wants to register");
		
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
			
		}
		System.out.println("After a Registration: "+Arrays.toString(a));
		

	}

}
