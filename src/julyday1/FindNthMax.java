package julyday1;

public class FindNthMax {

	public static void main(String[] args) {
		
		int[] arr = {2500,45,1600,990,100};
		int n = 2;
		System.out.println(n + " max value is : "+findGivenMaxValue(arr, n));
	}

	public static int findGivenMaxValue(int[] arr, int n) {
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i] > arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		return arr[n+1];
	}
		
	
}
