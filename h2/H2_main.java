package h2;

public class H2_main {
	
	private static long[] cache = new long[1000];
	
	public static long fibonacci(int n) {
		if (n == 1 || n == 2) {
			return 1;
		}
		
		return fibonacci(n - 1) + fibonacci(n - 2);
	}
	
	public static long fibonacciCached(int n) {
		if (n == 1 || n == 2) {
			return 1;
		}
		
		if (cache[n] != 0) {
			return cache[n];
		}
		cache[n] = fibonacciCached(n - 1) + fibonacciCached(n - 2); 
		return cache[n];
	}
	
	public static long fibonacciIterative(int n) {
		if (n == 1 || n == 2) {
			return 1; 
		}
		
		long prev2 = 1;
		long prev1 = 1;
		long current = 0; 
		
		for (int i = 3; i <= n; i++) {
			current = prev1 + prev2; 
			prev2 = prev1;
			prev1 = current;
		}
		
		return current;
	}
	
	public static void benchmark(int n) {
		long result;
		long startTime, endTime, elapsed; 
		
		if (n <= 40) {
			startTime = System.nanoTime();
			result = fibonacci(n); 
			endTime = System.nanoTime(); 
			elapsed = endTime - startTime; 
			System.out.println("Rekursiv - Ergebnis: "+ result);
			System.out.println("Elapsed nanoseconds (fibonacci): " + elapsed);
			System.out.println(); 
		} else {
			System.out.println("Rekursive Methode übersprungen (n zu groß)");
			System.out.println(); 
		}
		
		cache = new long[1000];
		
		startTime = System.nanoTime(); 
		result = fibonacciCached(n); 
		endTime = System.nanoTime(); 
		elapsed = endTime - startTime; 
		System.out.println("Rekursiv mit Cache - Ergebnis: " + result); 
		System.out.println("Elapsed nanoseconds (fibonacciIterative): " + elapsed); 
		System.out.println(); 
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("=== Benchmark für n = 10 ==="); 
		benchmark(10); 
		
		System.out.println("=== Benchmark für n = 20 ==="); 
		benchmark(20); 
		
		System.out.println("=== Benchmark für n = 35 ===");
		benchmark(35); 
		
		System.out.println("=== Benchmark für n = 45 (rekursiv übersprungen) ===");
		benchmark(45); 
	}

}
