package day1;

public class FindFirstTwoMax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {5,21,65,96,220,56};
		int maxOne = arr[0];
		int maxTwo = arr[1];
		for(int i=1;i<arr.length;i++) {
			if(maxOne<arr[i]) {
				maxTwo = maxOne;
				maxOne = arr[i];
			} else {
				maxTwo = arr[i];
			}
		}
		System.out.println("Max one : "+maxOne);
		System.out.println("Max two : "+maxTwo);
	}

}
