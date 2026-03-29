public class Main {

    public static void main(String[] args) {

        System.out.println("Factorial: " + factorial(5));
        System.out.println("Fibonacci: " + fibonacci(6));
        System.out.println("Power: " + power(2, 5));
        System.out.println("Reverse: " + reverse("hello"));

    }

    // 1. Factorial using recursion
    // Time Complexity: O(n)
    // Explanation: function calls itself n times
    public static int factorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }

    // 2. Fibonacci using recursion
    // Time Complexity: O(2^n)
    // Explanation: each call creates 2 more calls (exponential growth)
    public static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // 3. Power (a^b) using recursion
    // Time Complexity: O(n)
    // Explanation: recursive call decreases exponent by 1 each time
    public static int power(int a, int b) {
        if (b == 0) return 1;
        return a * power(a, b - 1);
    }

    // 4. Reverse string using recursion
    // Time Complexity: O(n)
    // Explanation: function processes each character once
    public static String reverse(String str) {
        if (str.isEmpty()) return str;
        return reverse(str.substring(1)) + str.charAt(0);
    }
}