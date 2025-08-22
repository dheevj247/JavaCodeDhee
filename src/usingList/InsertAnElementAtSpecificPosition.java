package usingList;

import java.util.*;

public class InsertAnElementAtSpecificPosition {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));
        int index = 2; // Position to insert the new element
        int newElement = 25; // Element to be inserted
        List<Integer> newList = new ArrayList<>();

        // Copy elements before the index
        for (int i = 0; i < index; i++) {
            newList.add(list.get(i));
        }

        // Insert the new element
        newList.add(newElement);

        // Copy the rest of the elements
        for (int i = index; i < list.size(); i++) {
            newList.add(list.get(i));
        }

        System.out.println("List before insertion: " + list);
        System.out.println("List after insertion: " + newList);
        
        // Alternatively, using add method
        List<Integer> anotherList = new ArrayList<>(list);
        anotherList.add(index, newElement);
        System.out.println("List after insertion using add method: " + anotherList);
    }
}
