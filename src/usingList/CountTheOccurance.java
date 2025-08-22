package usingList;

import java.util.*;

public class CountTheOccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = Arrays.asList(1,2,5,3,5,5,6,1,2,2,3,4);
		int n = list.size();
		for(int i=0;i<n;i++) {
			int count = 1;
			for(int j=i+1;j<n;j++) {
				if(list.get(i).equals(list.get(j))) {
					count++;
					for(int k=j;k<n-1;k++) {
						list.set(k, list.get(k+1));
					}
					n--;
					j--;
				}
			}
			System.out.println("Element: " + list.get(i) + " occured: " + count);
		}
	}

}
