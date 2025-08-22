package augDay;

public class FibonacciSeries {
	public static void main(String[] args) {
		int n = 10; // number of terms to print

		int first = 0;
		int second = 1;

		System.out.println("Fibonacci Series up to " + n + " terms:");

		for (int i = 1; i <= n; i++) {
			System.out.print(first + " ");

			// Calculate next number
			int next = first + second;
			first = second;
			second = next;
		}
	}
}
