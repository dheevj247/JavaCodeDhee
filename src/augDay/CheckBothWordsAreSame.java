package augDay;

public class CheckBothWordsAreSame {

	public static void main(String[] args) {
		String strOne = "Cat";
		String strTwo = "Act";
		strOne = strOne.toLowerCase();
		System.out.println(strOne);
		strTwo = strTwo.toLowerCase();
		System.out.println(strTwo);
		strOne = sort(strOne);
		System.out.println(strOne);
		strTwo = sort(strTwo);
		System.out.println(strTwo);
		
		if(strOne.equals(strTwo)) {
			System.out.println("both string are Anagram");
		}
	}
	
	public static String sort(String str) {
		char[] arr = str.toCharArray();
		for(int i=0; i<arr.length; i++) {
			for(int j=i+1; j<arr.length-1; j++) {
				if(arr[i] > arr[j] ) {
					char temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		return new String(arr);
	}

}
