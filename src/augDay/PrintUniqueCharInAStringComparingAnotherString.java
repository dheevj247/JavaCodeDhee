package augDay;

public class PrintUniqueCharInAStringComparingAnotherString {

	public static void main(String[] args) {
		String str1 = "Dheeraj";
		String str2 = "Suraj";
		
		char[] arr1 = str1.toCharArray();
		char[] arr2 = str2.toCharArray();
		
		String output = "";
		
		for(int i=0;i<arr1.length;i++) {
			int count = 0;
			for(int j=0; j<arr2.length;j++) {
				if(arr1[i] == arr2[j]) {
					count++;
				}
			}
			if(count == 0) {
				output = output + arr1[i];
			}
		}
		System.out.println(output);
	}

}
