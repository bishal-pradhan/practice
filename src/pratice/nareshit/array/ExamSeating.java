package pratice.nareshit.array;

import java.util.Arrays;

public class ExamSeating {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {10,20,30};
		int[] brr= {40,50,60};
		int[] res=new int[arr.length+brr.length];
		int aindex=0;
		int bindex=0;
		for(int i=0;i<res.length;i++) {
			if(i%2==0 && aindex<arr.length ) {
				res[i]=arr[aindex++];
			}else if (bindex < brr.length) {
                res[i] = brr[bindex++];
            }

		}
		System.out.println("output is"+Arrays.toString(res));

	}

}
