package augDay;

public class NumericalPrograms {
	public static boolean isPrime(int num) {
		if(num==1) {
			return false;
		}
		for(int i=2;i<=num/2;i++) {
			if(num%2==0) {
				return false;
			}
		}
		return true;
	}
	
	public static void getFact(int num) {
		int fact = 1;
		for(int i=num;i>1;i--) {
			fact = fact * i;
		}
		System.out.println(fact);
	}
	
	public static void main(String[] args) {
		System.out.println(isPrime(5) + " is a prime number");
		getFact(5);
	}
	
}
