package augDay;

public class CountNumberOfWords {
	public static void main(String[] args) {
		String str = "Java is easy";
		int countWord = 0;
		for(String word : str.split(" ")) {
			countWord++;
		}
		System.out.println(countWord);
	}
}
