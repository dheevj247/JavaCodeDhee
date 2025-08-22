package usingList;

import java.util.*;

public class SortInAscendingOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = Arrays.asList(20, 51, 63, 54, 45, 12, 20, 51, 63, 54, 45, 12);
		for(int i = 0; i < list.size(); i++) {
			for (int j = i + 1; j < list.size(); j++) {
				if (list.get(i) > list.get(j)) {
					int temp = list.get(i);
					list.set(i, list.get(j));
					list.set(j, temp);
				}
			}
		}
		System.out.println("Sorted list in ascending order: " + list);

		List<Integer> descList = Arrays.asList(20, 51, 63, 54, 45, 12, 20, 51, 63, 54, 45, 12);
		Collections.sort(descList, Collections.reverseOrder());
		System.out.println("Sorted list in descending order: " + descList);
	}

}
