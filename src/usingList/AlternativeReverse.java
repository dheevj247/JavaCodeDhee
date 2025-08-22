package usingList;

public class AlternativeReverse {
	public static void main(String[] args) {
		String str = "Java is programming language";
		char[] arr = str.toCharArray();
		String output = "";
		int count = 0;
		for(int i=0;i<arr.length;i++) {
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
		
		 
		String[] words = str.split(" ");
		StringBuilder outputTwo= new StringBuilder();
		for (int i = 0; i < words.length; i++) {
			if (i % 2 == 0) {
				outputTwo.append(words[i]);
			} else {
				outputTwo.append(new StringBuilder(words[i]).reverse());
			}
			outputTwo.append(" ");
		}
		System.out.println(outputTwo.toString().trim());
	}
}
