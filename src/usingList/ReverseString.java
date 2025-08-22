package usingList;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(reverseString("Dheeraj"));
		String str = "malayalam";
		if(str.equals(reverseString("malayalam")))  System.out.println("It is a palendrome"); else System.out.println("not a palendrome");
	}
	
	public static String reverseString(String str) {
		String newString = "";
		for(char ch : str.toCharArray()) {
			newString = ch + newString;
		}
		return newString;
	}

}
