package julyday1;

public class CountOccuranceInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String strValue = "abcabcdeabc";
		char[] arr = strValue.toCharArray();
		int n = arr.length;
		
		for(int i=0;i<n;i++) {
			int count = 1;
			for(int j=i+1;j<n;j++) {
				if(arr[i] == arr[j]) {
					count++;
					for(int k=j;k<n-1;k++) {
						arr[k] = arr[k+1]; // Shift elements to the left
					}
					n--; // Reduce the size of the array
					j--; // Adjust index after shifting
				}
			}
			System.out.println("Character '" + arr[i] + "' occurs " + count + " times.");
		}
	}
}
