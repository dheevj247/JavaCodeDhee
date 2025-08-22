package julyday1;

public class FindMissingElement {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {14,18,25,30};
		for(int i=0;i<arr.length-1;i++) {
			System.out.print(arr[i] + " ");
			for(int j=arr[i]+1;j<arr[i+1];j++) {
				System.out.print(j + " ");
			}
		}
		System.out.print(arr[arr.length-1]);
	}
}
