package usingList;

import java.util.*;

public class CountNonRepeatedElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = Arrays.asList(5,2,3,5,2,3,6,9,4,9,5,1,7);
		int n = list.size();
		for(int i = 0;i<n;i++) {
			int count = 0;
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
			if(count==0) {
				System.out.println(list.get(i) + " is non-repeated value");
			}
		}
	}

}
