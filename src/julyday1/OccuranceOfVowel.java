package julyday1;

import java.util.*;

public class OccuranceOfVowel {

	public static void main(String[] args) {
		String inputBuiltIn = "dheeraj";
		countVowels(inputBuiltIn);

		String input = "dheeraj".toLowerCase();

		// Array to hold counts of vowels in order: a, e, i, o, u
		int[] vowelCount = new int[5];

		for (char ch : input.toCharArray()) {
			switch (ch) {
			case 'a':
				vowelCount[0]++;
				break;
			case 'e':
				vowelCount[1]++;
				break;
			case 'i':
				vowelCount[2]++;
				break;
			case 'o':
				vowelCount[3]++;
				break;
			case 'u':
				vowelCount[4]++;
				break;
			}
		}

		// Display the results
		char[] vowels = {'a', 'e', 'i', 'o', 'u'};
		for (int i = 0; i < vowelCount.length; i++) {
			if (vowelCount[i] > 0) {
				System.out.println(vowels[i] + " occurred " + vowelCount[i] + " time(s)");
			}
		}
		
		List<String> arrayList = new ArrayList<>();
		arrayList.add("A");
		arrayList.add("B");
		arrayList.add(1, "C"); 
		System.out.println(arrayList.get(1)); // Fast access

		List<String> linkedList = new LinkedList<>();
		linkedList.add("A");
		linkedList.add("B");
		linkedList.add(1, "C"); // Fast insert in middle
		System.out.println(linkedList); // Fast acces
		System.out.println(arrayList); // Fast access
		
		int[] arr = new int[5];
		for(int a : arr) {
			System.out.println(a); 
		}
		System.out.println(arr.length); // Length of the array
	}

	public static void countVowels(String input) {
		// Convert to lowercase for uniformity
		input = input.toLowerCase();

		// Map to store count of vowels
		Map<Character, Integer> vowelMap = new HashMap<>();

		// Loop through characters and count vowels
		for (char ch : input.toCharArray()) {
			if ("aeiou".indexOf(ch) != -1) {
				vowelMap.put(ch, vowelMap.getOrDefault(ch, 0) + 1);
			}
		}

		// Print the result
		for (Map.Entry<Character, Integer> entry : vowelMap.entrySet()) {
			System.out.println(entry.getKey() + " occurred " + entry.getValue() + " time(s)");
		}
	}

}
