package julyday1;

public class PrintElementsPresentInOddIndex {

	public static void main(String[] args) {
		int[] arr = {26,51,32,25,24,15};
		for(int i=0;i<arr.length;i++) {
			if(i%2!=0) {
				System.out.print(arr[i] + " ");
			}
		}
	}
}
