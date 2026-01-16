package h2;

public class H2_main {

	private static long[] cache = new long[1000];

	public static void main(String[] args) {

		benchmark(15);
		
		System.out.println("Ergebnis: " + fibonacci(15));

		System.out.println("Ergebnis: " + fibonacciCached(15));

		System.out.println("Ergebnis: " + fibonacciIterative(15));

		benchmark(15);
	}

	public static long fibonacci(int n) {
		if (n < 1) {
			return -1;
		}

		if (n == 1 || n == 2) {
			return 1;
		}

		return fibonacci(n - 1) + fibonacci(n - 2);

	}

	public static long fibonacciCached(int n) {

		if (cache == null) {
			cache = new long[1000];
		}

		if (n < 1)
			return -1;
		if (n == 1 || n == 2)
			return 1;

		if (cache[n] != 0) {
			return cache[n];
		}

		cache[n] = fibonacciCached(n - 1) + fibonacciCached(n - 2);
		return cache[n];
	}

	public static long fibonacciIterative(int n) {

		if (n <= 0) {
			return -1;
		}

		if (n == 1 || n == 2) {
			return 1;
		}

		long prev = 1;
		long curr = 1;
		long next = 0;

		for (int i = 3; i <= n; i++) {
			next = prev + curr;
			prev = curr;
			curr = next;
		}

		return curr;
	}

	public static void benchmark(int n) {

		long start, end;

		start = System.nanoTime();
		fibonacci(n);
		end = System.nanoTime();
		System.out.println("Elapsed nanoseconds (fibonacci): " + (end - start));

		start = System.nanoTime();
		fibonacciCached(n);
		end = System.nanoTime();
		System.out.println("Elapsed nanoseconds (fibonacciCached): " + (end - start));

		start = System.nanoTime();
		fibonacciIterative(n);
		end = System.nanoTime();
		System.out.println("Elapsed nanoseconds (fibonacciIterative): " + (end - start));
	}
}
