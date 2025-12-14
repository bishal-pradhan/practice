package pratice.nareshit.array;

import java.util.Scanner;

public class StepAverageCounter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double average=0;
		double Final;
		Scanner sc= new Scanner(System.in);
		int[] a= new int[10];
		System.out.println("Enter a step per days one by one");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		
		for(int i=0;i<a.length;i++) {
			average+=a[i];
			
		}
		 Final=average/10;
		System.out.println("Average Steps is "+Final);
	}

}
