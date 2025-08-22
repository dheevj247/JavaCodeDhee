package julyday1;

public class DeleteElementFromSpecificPosition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {12, 5, 41, 2, 36, 75};
		int position = 2; // Position to delete the element
		int[] newArr = new int[arr.length - 1];
		
		// Copy elements from the old array to the new array before the position
		for(int i = 0; i < position; i++) {
			newArr[i] = arr[i];
		}
		
		// Copy elements from the old array to the new array after the position
		for(int i = position; i < newArr.length; i++) {
			newArr[i] = arr[i + 1]; // Shift elements to the left
		}
		
		// After deletion
		System.out.print("\nArray after deletion: ");
		for(int i = 0; i < newArr.length; i++) {
			System.out.print(newArr[i] + " ");
		}
	}
}
