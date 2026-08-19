package interview;

import java.util.Arrays;

public class sum {
//	2. Find out sum of the given int array 
//	  input : [ 3, 4,2,55,71]
//	  output : 135
//	using stream API
	public static void main(String args[]) {
		int [] n= { 3, 4,2,55,71};
		System.out.println(Arrays.stream(n).sum());
		System.out.println(Arrays.stream(n).average().orElseThrow());
		System.out.println(Arrays.stream(n).sorted().limit(1).skip(1));
	}

}
