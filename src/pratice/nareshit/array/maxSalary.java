//Write a Java program to store salaries of 10 employees in an array and print the maximum salary.
//[Use for each loop]
//
//Input:
//[25000, 48000, 31000, 82000, 42000, 90000, 55000, 61000, 47000, 75000]
//
//Output:
//Maximum Salary = 90000

package pratice.nareshit.array;
import java.util.Scanner;

public class maxSalary {

	public static void main(String[] args) {
		long sum = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a size of Array you need");
		int size= sc.nextInt();
		long[] arr=new long[size];
		for(int i=0;i<=size-1;i++) {
			
			System.out.println("Enter a Element you add");
			arr[i]=sc.nextInt();
			sum=arr[i]+sum;
		}
		
		System.out.println("total= "+sum);
		
		
		sc.close();
		
		

	}

}
