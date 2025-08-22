package julyday1;

public class InsertAnElementAtSpecificPositionInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {12, 5, 41, 2, 36, 75};
		int position = 2; // Position to insert the new element
		int newElement = 99; // Element to be inserted
		int[] newArr = new int[arr.length + 1];
		newArr[position] = newElement;
		
		//Insert elements from the old array to the new array before the position
		for(int i = 0; i < position; i++) {
			newArr[i] = arr[i];
		}
		
		//Insert elements from the old array to the new array after the position
		for(int i = position + 1; i < newArr.length; i++) {
			newArr[i] = arr[i - 1]; // Shift elements to the right
		}
		
		// After inserting
		System.out.print("\nArray after insertion: ");
		for(int i = 0; i < newArr.length; i++) {
			System.out.print(newArr[i] + " ");
		}

	}

}
