package augDay;

public class CountOfVowelsInAWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Eeduuuuucaaaatiooon";
		str = str.toLowerCase(); // Convert to lowercase for uniform comparison

		int aCount = 0, eCount = 0, iCount = 0, oCount = 0, uCount = 0;

		for (char ch : str.toCharArray()) {
			switch (ch) {
			case 'a':
				aCount++;
				break;
			case 'e':
				eCount++;
				break;
			case 'i':
				iCount++;
				break;
			case 'o':
				oCount++;
				break;
			case 'u':
				uCount++;
				break;
			}
		}

		System.out.println("a count: " + aCount);
		System.out.println("e count: " + eCount);
		System.out.println("i count: " + iCount);
		System.out.println("o count: " + oCount);
		System.out.println("u count: " + uCount);
	}

}
