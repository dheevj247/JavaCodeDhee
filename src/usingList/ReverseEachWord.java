package usingList;

public class ReverseEachWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Java is a programming language";
		String newStr = "";
		String[] arr = str.split(" ");
		for(String s : arr) {
			String revWord = "";
			for(int i=0;i<s.length();i++) {
				revWord = s.charAt(i) + revWord;
			}
			newStr = newStr + revWord + " "; 
		}
		System.out.println(newStr);
	}

}
