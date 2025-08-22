package augDay2;

public class CountNonRepeatedElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "aaaabbbbcdddjjhkhhehy";
		char[] arr = str.toCharArray();
		int n = arr.length;
		for(int i=0;i<n;i++) {
			int count = 0;
			for(int j=i+1;j<n;j++) {
				if(arr[i]==arr[j]) {
					count++;
					for(int k =j;k<n-1;k++) {
						arr[k] = arr[k+1];
					}
					n--;
					j--;
				}
			}
			if(count==0) {
				System.out.print(arr[i]);
			}
			
		}
		
	}

}
