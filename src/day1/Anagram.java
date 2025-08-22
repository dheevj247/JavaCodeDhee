package day1;

public class Anagram {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1 = "listen";
		String str2 = "silent";
		str1 = sortString(str1);
		str2 = sortString(str2);
		
		if (str1.length() != str2.length()) {
			System.out.println("The strings are not anagrams.");
			return;
		}
		if (str1.equals(str2)) {
			System.out.println("The strings are anagrams.");
		} else {
			System.out.println("The strings are not anagrams.");
		}
	}
	public static String sortString(String str) {
		for (int i = 0; i < str.length() - 1; i++) {
			for (int j = i + 1; j < str.length(); j++) {
				if (str.charAt(i) > str.charAt(j)) {
					char temp = str.charAt(i);
					str = str.substring(0, i) + str.charAt(j) + str.substring(i + 1);
					str = str.substring(0, j) + temp + str.substring(j + 1);
				}
			}
		}
		return str;
	}
}
