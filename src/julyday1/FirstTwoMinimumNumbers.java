package julyday1;

public class FirstTwoMinimumNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {52,35,26,12,2,10};
		int minOne = arr[0], minTwo = arr[1];
		for(int i=1;i<arr.length;i++) {
			if(minOne > arr[i]) {
				minTwo = minOne;
				minOne = arr[i];
			} else if(minTwo > arr[i]) {
				minTwo = arr[i];
			}
		}
		System.out.println("Minimal value 1 : "+minOne);
		System.out.println("Minimal value 2 : "+minTwo);
	}

}
