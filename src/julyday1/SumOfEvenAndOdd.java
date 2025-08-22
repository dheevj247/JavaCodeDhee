package julyday1;

public class SumOfEvenAndOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {2,3,4,5,6,7,8,9,10};
		int evenSum = 0, oddSum = 0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i] % 2 == 0) {
				evenSum = evenSum + arr[i];
			} else {
				oddSum = oddSum + arr[i];
			}
		}
		System.out.println("Even Sum : "+evenSum);
		System.out.println("Odd Sum : "+oddSum);
	}
}
