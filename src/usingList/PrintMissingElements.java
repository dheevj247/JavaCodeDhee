package usingList;

import java.util.*;

public class PrintMissingElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = Arrays.asList(5, 8, 15, 23);
		System.out.print(list.get(0) + " ");
		for (int i = 0; i < list.size() - 1; i++) {
		    for (int j = list.get(i) + 1; j < list.get(i + 1); j++) {
		        System.out.print(j + " ");
		    }
		}
		System.out.print(list.get(list.size()-1));
	}

}
