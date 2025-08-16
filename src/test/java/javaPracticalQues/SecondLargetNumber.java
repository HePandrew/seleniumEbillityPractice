package javaPracticalQues;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SecondLargetNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//when numbers without duplicate
		int input[] = {3,6,8,4,6,11,7,9};
		Arrays.sort(input);
		System.out.println(input[input.length-2]);
		
		//when have duplicate numbers
		//1.using set
		int inp [] = {4,2,3,8,8,1,6,7,5};
		Set<Integer> intSet = new TreeSet<Integer>();//treeset will auto sort
		for(int num : inp) {
			intSet.add(num);
		}
		List<Integer> numList = new ArrayList<>(intSet);
		int count  = numList.size()-2;
		System.out.println(numList.get(count));
		
		//2.algo method
	
		

	}

}
