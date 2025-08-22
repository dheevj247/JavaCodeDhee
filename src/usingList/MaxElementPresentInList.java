package usingList;

import java.util.*;

public class MaxElementPresentInList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = Arrays.asList(200,51,63,54,45,12,20,51,63,54,45,122);
		int max = list.get(0);
		for(int i : list) {
			if(i > max) {
				max = i;
			}
		}
		System.out.println("Maximum element in the list: " + max);
	}

}
