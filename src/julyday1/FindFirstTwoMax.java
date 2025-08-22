package julyday1;

public class FindFirstTwoMax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {26,35,36,92,55,89};
		int maxOne = arr[0], maxTwo = arr[1];
		for(int i=0;i<arr.length;i++) {
			if(maxOne < arr[i]) {
				maxTwo = maxOne;
				maxOne = arr[i];
			} else if(maxTwo < arr[i]){
				maxTwo = arr[i];
			}
		}
		System.out.println("Max 1 : "+ maxOne);
		System.out.println("Max 2 : "+ maxTwo);
	}

}
