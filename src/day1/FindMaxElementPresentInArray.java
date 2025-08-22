package day1;

public class FindMaxElementPresentInArray {

	public static void main(String[] args) {
		int[] arr = {105,5,42,96,3};
		int max = arr[0];
		for(int i=0;i<arr.length;i++) {
			if(max < arr[i]) {
				max = arr[i];
			}
		}
		System.out.println("Max : "+max);
	}

}
