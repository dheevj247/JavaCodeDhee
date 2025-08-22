package julyday1;

public class DeleteDuplicateElementsInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String strValue = "abcabcdeabc";
		char[] arr = strValue.toCharArray();
		int n = arr.length;
		
		for(int i = 0; i < n; i++) {
			for(int j = i + 1; j < n; j++) {
				if(arr[i] == arr[j]) {
					// Shift elements to the left
					for(int k = j; k < n - 1; k++) {
						arr[k] = arr[k + 1];
					}
					n--; // Reduce the size of the array
					j--; // Adjust index after shifting
				}
			}
		}
		
		// Print the array after removing duplicates
		System.out.print("Array after removing duplicates: ");
		for(int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}
	}
}
