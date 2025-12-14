//Ques-1
//-----------
// Merging Two Branch Sales Lists
//
//A retail company stores the number of sales from two branches as separate arrays:
//int[] branch1 = {10,20,30};
//int[] branch2 = {40,50};
//
//Management asks Amar to prepare a single combined report containing the sales from both branches.
//Output expected:
//{10,20,30,40,50}

package pratice.nareshit.array;

import java.util.Arrays;

public class Marging {

	public static void main(String[] args) {
		int[] arr= {10,20,30};
		int[] brr= {30,40};
		int[] res= new int[arr.length+brr.length];
		int i=0;
		
		
		for (int x : arr) {
	           res[i] = x;
	           i++;
	       }
		for(int x: brr) {
			res[i]=x;
			i++;
		}
		System.out.println("output is"+Arrays.toString(res));
		

	}

}
