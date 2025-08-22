package augDay;

public class WordsSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Dheeraj is a software engineer at Infogain and Infogain offers software",
				str2 = "software",str3 = "Infogain",output = "";
		for(String word:str.split(" ")) {
			if(word.contains(str2)) {
				output = output + str3 + " ";
			} else if(word.contains(str3)) {
				output = output + str2 + " ";
			} else {
				output = output + word + " "; 
			}
		}
		System.out.println(output);
	}

}
