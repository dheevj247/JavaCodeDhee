package usingList;

import java.util.*;

public class DeleteAnElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = List.of(10, 20, 30, 40, 50);
		int index = 3; // Element to be deleted
		
		List<Integer> newList = new ArrayList<>();
		
		System.out.println("List before deletion: " + list);
		for(int i=0;i<index;i++) {
			newList.add(list.get(i));
		}
		for(int i=index+1;i<list.size();i++) {
			newList.add(list.get(i));
		}
		System.out.println("List after deletion: " + newList);
		
		// Alternatively, using remove method
		List<Integer> anotherList = new ArrayList<>(list);
		anotherList.remove(index);
		System.out.println("List after deletion using remove method: " + anotherList);
	}

}
