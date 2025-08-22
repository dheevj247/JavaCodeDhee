package julyday1;

public class ReverseAnArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char[] arr = {'D','h','e','e'};
		for(int i=0, j=arr.length-1;i<arr.length/2;i++,j--) {
			char temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
		}
		for(char a : arr) {
			System.out.print(a + " ");
		}
		
	}

}
