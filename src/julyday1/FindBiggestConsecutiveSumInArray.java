package julyday1;

public class FindBiggestConsecutiveSumInArray {

	public static void main(String[] args) {
		int[] arr = {12,5,41,2,36,75};
		int consecutiveSum = arr[0] + arr[1];
		for(int i = 0; i < arr.length - 1; i++) {
			if(arr[i] + arr[i + 1] > consecutiveSum) {
				consecutiveSum = arr[i] + arr[i + 1];
			}
		}
		System.out.println("The biggest consecutive sum in the array is: " + consecutiveSum);
	}

}
