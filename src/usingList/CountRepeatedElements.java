package usingList;

import java.util.Arrays;
import java.util.List;

public class CountRepeatedElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = Arrays.asList(2,5,2,8,9,4,5,4,5,8,5,9,9);
		int n = list.size();
		for(int i=0;i<n;i++) {
			int count = 0;
			for(int j=i+1;j<n;j++) {
				if(list.get(i).equals(list.get(j))){
					count++;
					for(int k=j;k<n-1;k++) {
						list.set(k, list.get(k+1));
					}
					n--;
					j--;
				}
			}
			System.out.println(list.get(i)+" has repeated "+count+" times!");
		}
		
	}

}
