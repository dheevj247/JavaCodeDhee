package julyday1;

public class SumOfNonRepeatedElementsInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {10,10,1,9,2,3,51,51,5,6,4,4,8,8,9,9};
		int n = arr.length;
		int sum = 0;
		for(int i=0;i<n;i++) {
			int count = 0;
			for(int j=i+1;j<n;j++) {
				if(arr[i] == arr[j]) {
					count++;
					for(int k=j;k<n-1;k++) {
						arr[k] = arr[k+1];
					}
					n--;
					j--;
				}
			}
			if(count == 0) {
				sum += arr[i];
			}
		}
		System.out.println(sum);
	}

}
