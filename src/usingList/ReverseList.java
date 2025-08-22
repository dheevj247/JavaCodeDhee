package usingList;

import java.util.*;

public class ReverseList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Character> list = Arrays.asList('D','H','E','E','L','L','O');
		for(int i=0, j=list.size()-1;i<list.size()/2;i++,j--) {
			char temp = list.get(i);
			list.set(i, list.get(j));
			list.set(j, temp);
		}
		System.out.println("Reversed list: " + list);
		
		Collections.reverse(list);
		System.out.println("Reversed list using Collections.reverse(): " + list);

	}

}
