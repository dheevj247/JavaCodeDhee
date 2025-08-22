package augDay;

public class UpperAndLowerCase {
	public static void main(String[] args) {
		String str = "dheeraj";
		System.out.println(upperCase(str));
		System.out.println(lower("KingDoM"));
	}
	 
	public static String upperCase(String str) {
		char[] arr = str.toCharArray();
		for(int i=0; i<arr.length; i++) {
			if(arr[i]>='a' && arr[i]<='z') {
				arr[i] = (char)(arr[i] - 32);
			}
		}
		return new String(arr);
	}

	public static String lower(String str) {
		char[] arr = str.toCharArray();
		for(int i=0; i<arr.length; i++) {
			if(arr[i]>='A' && arr[i]<='Z') {
				arr[i] = (char)(arr[i] + 32);
			}
		}
		return new String(arr);
	}
}
