package augDay;

import java.util.*;

public class LongestCommonSubstring {

	public static void main(String[] args) {
//		String str1 = "java is a programming language";
//		String str2 = "java programming language daily makes you logic better";
//
//		// Convert to lowercase and split by whitespace
//		String[] words1 = str1.split("\\s+");
//		String[] words2 = str2.split("\\s+");
//
//		Set<String> set1 = new HashSet<>(Arrays.asList(words1));
//		Set<String> set2 = new HashSet<>(Arrays.asList(words2));
//
//		// Find intersection
//		set1.retainAll(set2); // This keeps only common words
//		System.out.println(set1);
//		System.out.println(set2);
//
//		String longest = "";
//		for (String word : set1) {
//			if (word.length() > longest.length()) {
//				longest = word;
//			}
//		}
//
//		System.out.println("Longest Common Substring (word): " + longest);
		
		String str1 = "Java is a programming language";
        String str2 = "java programming language daily makes you logic better";

        // Convert both strings to lowercase and split into words
        String[] words1 = str1.toLowerCase().split("\\s+");
        String[] words2 = str2.toLowerCase().split("\\s+");

        String longestCommonWord = "";

        for (String word1 : words1) {
            for (String word2 : words2) {
                if (word1.equals(word2)) {
                    if (word1.length() > longestCommonWord.length()) {
                        longestCommonWord = word1;
                    }
                }
            }
        }

        System.out.println("Longest Common Substring (word): " + longestCommonWord);
	}

}
