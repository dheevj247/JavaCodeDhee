package usingList;

import java.util.*;

public class FindBiggestConsecutiveSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = Arrays.asList(10, 2, 3, 400, 5, 6, 7, 8, 90);
		int conSum = list.get(0) + list.get(1);
		for (int i = 0; i < list.size() - 1; i++) {
			int tempSum = list.get(i) + list.get(i + 1);
			if (tempSum > conSum) {
				conSum = tempSum;
			}
		}
		System.out.println("Biggest consecutive sum: " + conSum);
	}

}
