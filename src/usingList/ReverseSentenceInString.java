package usingList;

public class ReverseSentenceInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String sentence = "Java is a programming language";
		String revSentence = "";
		for(char c : sentence.toCharArray()) {
			revSentence =  c + "" + revSentence;
		}
		System.out.println(revSentence);
		
		String[] splitSentence = sentence.split(" ");
		String revSenTwo = "";
		for(String s : splitSentence) {
			revSenTwo = s + " " + revSenTwo;
		}
		System.out.println(revSenTwo);
	}

}
