package usingList;

import java.util.*;

public class FindTheGivenMaxElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = Arrays.asList(20020, 51, 63, 54, 45, 12, 20, 51, 63, 1514, 45, 121);
		int givenMax = 2; // For example, to find the 2nd maximum element
		int maxElement = findMaxElement(list, givenMax);
		System.out.println("The " + givenMax + "th maximum element in the list is: " + maxElement);
	}

	public static int findMaxElement(List<Integer> list, int givenMax) {
		for(int i=0; i < list.size(); i++) {
			for(int j=i+1; j < list.size(); j++) {
				if(list.get(i) < list.get(j)) {
					int temp = list.get(i);
					list.set(i, list.get(j));
					list.set(j, temp);
				}
			}
		}
		System.out.println("List after sorting in descending order: " + list);
		return list.get(givenMax-1);
	}
}
