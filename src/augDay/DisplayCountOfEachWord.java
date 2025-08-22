package augDay;

public class DisplayCountOfEachWord {
	public static void main(String[] args) {
		String str = "Java is a programming language";
		String[] words = str.split(" ");
		String newSentence = "";
		for (String word : words) {
			newSentence = newSentence + word + word.length() + " ";
		}
		System.out.println(newSentence);
	}

}
