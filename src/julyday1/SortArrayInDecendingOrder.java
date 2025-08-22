package julyday1;

public class SortArrayInDecendingOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {14,2,53,65,42};
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i] < arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		for(int a : arr) {
			System.out.print(a + " ");
		}
	}

}
