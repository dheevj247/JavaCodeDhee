package augDay;

public class RemoveVowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Education";
		str = str.toLowerCase();
		char[] arr = str.toCharArray();
		String output = "";
		for(int i=0; i<arr.length; i++) {
			if(arr[i]!='a' && arr[i]!='e' && arr[i]!='i' && arr[i]!='o' && arr[i]!='u') {
				output = output + arr[i];
			}
		}
		System.out.println(output);
	}
}
