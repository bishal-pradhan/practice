package pratice.nareshit.array;

import java.util.Arrays;

public class Copyarray {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50,60,40};
		int[] copy=new int[arr.length];
		for(int i=0;i<copy.length;i++) {
			copy[i]=arr[i];
		}
		System.out.println("output is"+Arrays.toString(copy));

	}

}
