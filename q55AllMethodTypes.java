public class q55AllMethodTypes {
    public static void main(String[] args) {
        // 1. Calling a void method (performs an action)
        printBanner("JAVA METHOD TYPES");

        // 2. Calling a value-returning method (stores result)
        int res = power(2, 5);
        System.out.println("2^5 = " + res);

        // 3. Calling a boolean predicate inside an if-condition
        int candidate = 19;
        if (isPrime(candidate)) {
            System.out.println(candidate + " is Prime");
        }

        // 4. Calling overloaded methods (same name, different parameters)
        System.out.println("Square Area (side=4): " + area(4));
        System.out.println("Rectangle Area (4x6): " + area(4, 6));

        // 5. Calling a varargs method with different argument counts
        System.out.println("Sum of 2 args: " + sumAll(10, 20));
        System.out.println("Sum of 4 args: " + sumAll(5, 10, 15, 20));

        // 6. Calling built-in Math methods
        System.out.println("Hypotenuse of 3 & 4: " + Math.hypot(3, 4));

        // 7. Calling a recursive method
        System.out.println("Sum of digits of 472 (recursive): " + sumDigitsRecursive(472));
    }

    // Type 1: void method (no return value)
    public static void printBanner(String title) {
        System.out.println("=== " + title + " ===");
    }

    // Type 2: Value-returning method
    public static int power(int base, int exp) {
        if (exp == 0) return 1; // Guard clause
        int result = 1;
        for (int i = 0; i < exp; i++) {
            result *= base;
        }
        return result;
    }

    // Type 3: Boolean predicate method
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Type 4a: Overloaded method (1 parameter)
    public static int area(int side) {
        return side * side;
    }

    // Type 4b: Overloaded method (2 parameters)
    public static int area(int length, int width) {
        return length * width;
    }

    // Type 5: Varargs method (0 or more ints)
    public static int sumAll(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    // Type 7: Recursive method
    public static int sumDigitsRecursive(int n) {
        if (n == 0) return 0; // Base case
        return (n % 10) + sumDigitsRecursive(n / 10);
    }
}


// === JAVA METHOD TYPES ===
// 2^5 = 32
// 19 is Prime
// Square Area (side=4): 16
// Rectangle Area (4x6): 24
// Sum of 2 args: 30
// Sum of 4 args: 50
// Hypotenuse of 3 & 4: 5.0
// Sum of digits of 472 (recursive): 13