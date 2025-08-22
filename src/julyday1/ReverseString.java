package julyday1;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String oldValue = "Dheeraj";
		String newValue = "";
		
		for(char ch : oldValue.toCharArray()) {
			newValue = ch +""+ newValue;
		}
		System.out.println(newValue);
		checkPalindrome("Malayalam");
		checkPalindrome("Rain");
		checkPalindrome("Dad");
	}
	
	public static boolean checkPalindrome(String expectedValue){
		try {
			String reversedValue = "";
			for(char ch : expectedValue.toCharArray()) {
				reversedValue = ch +""+ reversedValue;
			}
			if(expectedValue.equalsIgnoreCase(reversedValue)) {
				System.out.println("The given string is a palindrome."
						+"expected : "+expectedValue+ "; Actual value : "+reversedValue);
				return true;
			} else {
				System.out.println("The given string is not a palindrome."
						+"expected : "+expectedValue+ "; Actual value : "+reversedValue);
				return false;
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return false;
	}

}
