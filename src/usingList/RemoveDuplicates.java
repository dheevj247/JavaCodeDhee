package usingList;

import java.util.*;
import java.util.stream.Collectors;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Dheeeeeraj";
		List<Character> list = str.chars()
				.mapToObj(c -> (char) c)
				.collect(Collectors.toList());
		System.out.println("Original list: " + list);
		int n = list.size();
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(list.get(i) == list.get(j)) {
					for(int k=j;k<n-1;k++) {
						list.set(k, list.get(k+1));
					}
					n--;
					j--;
				}	
			}
		}
		for(int i=0;i<n;i++) {
			System.out.print(list.get(i) + " ");
		}
	}

}
