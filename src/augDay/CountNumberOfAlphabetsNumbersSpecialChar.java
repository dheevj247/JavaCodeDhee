package augDay;

public class CountNumberOfAlphabetsNumbersSpecialChar {
	public static void main(String[] args) {
		String str = "K@rN4t__**KA2+62134";
		
		char[] arr = str.toCharArray();
		int apl = 0;
		int num = 0;
		int spl = 0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>='A' && arr[i]<='Z' || arr[i]>='a' && arr[i]<='z') {
				apl++;
			} else if(arr[i]>='0' && arr[i]<='9') {
				num++;
			} else {
				spl++;
			}
		}
		System.out.println("Total alphabets : "+apl);
		System.out.println("Total numbers : "+num);
		System.out.println("Total special characters : "+spl);
	}
}
