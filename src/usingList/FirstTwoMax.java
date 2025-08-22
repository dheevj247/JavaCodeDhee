package usingList;

import java.util.*;

public class FirstTwoMax {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(20, 51, 63, 54, 415, 12, 20, 51, 63, 54, 452, 12);
		int firstMax = list.get(0);
		int secondMax = list.get(1);
		for (int i : list) {
			if (i > firstMax) {
				secondMax = firstMax;
				firstMax = i;
			} else if (i > secondMax && i != firstMax) {
				secondMax = i;
			}
		}
		System.out.println("First maximum element in the list: " + firstMax);
		System.out.println("Second maximum element in the list: " + secondMax);
	}
}
