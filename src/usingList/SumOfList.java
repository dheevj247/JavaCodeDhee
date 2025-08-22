package usingList;

import java.util.*;

public class SumOfList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = Arrays.asList(20,51,63,54,45,12,20,51,63,54,45,12);
		int sum = 0;
		for(int i : list) {
			sum = sum + i;
		}
		System.out.println("Sum of elements in the list: " + sum);	
	}
}
