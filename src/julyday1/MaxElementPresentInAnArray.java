package julyday1;

public class MaxElementPresentInAnArray {

	public static void main(String[] args) {
		int[] arr = {25,36,92,42,62};
		int max = arr[0];
		for(int i=1;i<arr.length;i++) {
			if(max < arr[i]) {
				max = arr[i];
			}
		}
		System.out.println(max);
	}
}
