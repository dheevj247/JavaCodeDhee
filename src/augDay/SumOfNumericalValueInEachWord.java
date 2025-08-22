package augDay;

public class SumOfNumericalValueInEachWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "J2a6v2a i5s E8a3s8y";
		
		char[] arr = str.toCharArray();
		String output = "";
		
		for(int i=0; i<arr.length; i++) {
			String word = "";
			int number = 0;
			while(i<arr.length && arr[i]!= ' ') {
				if(arr[i] >= 'A' && arr[i]<='Z' || arr[i] >= 'a' && arr[i]<='z') {
					word = word + arr[i];
				} else if(arr[i] >= '0' && arr[i]<='9') {
					number = number + (arr[i] - 48);
				}
				i++;
			}
			output = output + word + number + " ";
		}
		System.out.println(output);
	}

}
