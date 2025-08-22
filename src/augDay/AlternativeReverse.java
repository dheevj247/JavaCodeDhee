package augDay;

public class AlternativeReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "my name is dheeraj", output = "";
		char[] arr = str.toCharArray();
		int count = 0;
		for(int i=0; i<arr.length; i++) {
			String word = "";
			while(i<arr.length && arr[i]!=' ') {
				if(count%2==0) {
					word = word + arr[i];
				} else {
					word = arr[i] + word;
				}
				i++;
			}
			output = output + word + " ";
			count++;
		}
		System.out.println(output);
	}

}
