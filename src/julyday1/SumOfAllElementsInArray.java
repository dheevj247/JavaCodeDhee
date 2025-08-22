package julyday1;

public class SumOfAllElementsInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {10,20,25,35};
		int sum = 0;
		for(int a : arr) {
			sum = sum + a;
		}
		System.out.println(sum);
	}
}
