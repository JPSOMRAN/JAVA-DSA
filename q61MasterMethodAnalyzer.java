public class q61MasterMethodAnalyzer {

    public static void main(String[] args) {
        // 1. VOID METHOD: Used for actions/printing where no return value is needed
        printHeader("MASTER METHODS REVISION");

        // 2. BOOLEAN PREDICATE: Used inside 'if' conditions for clean validation
        int rawScore = 84;
        if (isValidScore(rawScore)) {
            System.out.println("Score " + rawScore + " is valid.");
        }

        // 3. PASS-BY-VALUE PROOF: Local copy inside method changes, 'rawScore' stays 84
        tryResetScore(rawScore);
        System.out.println("After tryResetScore(), rawScore in main is still: " + rawScore);

        // 4. METHOD OVERLOADING: Same name 'applyBonus', different parameter types
        int scoreWithFlatBonus = applyBonus(rawScore, 6);           // Calls (int, int)
        double scoreWithPercent = applyBonus(rawScore, 0.10);      // Calls (int, double)
        System.out.println("With +6 flat bonus: " + scoreWithFlatBonus);
        System.out.printf("With +10%% bonus: %.1f\n", scoreWithPercent);

        // 5. VARARGS (...): Accepts 2, 4, or any count of integer arguments
        System.out.printf("Average of 3 exams: %.2f\n", calculateAverage(80, 90, 85));
        System.out.printf("Average of 5 exams: %.2f\n", calculateAverage(70, 75, 80, 85, 95));

        // 6. METHOD COMPOSITION (Helper calling Helper): Palindrome Roll Number Check
        int rollNo = 12321;
        System.out.println("Is Roll No " + rollNo + " a Palindrome? " + isPalindrome(rollNo));
    }

    // [TYPE 1: void Method] -> Use when performing a side-effect (printing/formatting)
    public static void printHeader(String title) {
        System.out.println("=================================");
        System.out.println("     " + title);
        System.out.println("=================================");
    }

    // [TYPE 2: Boolean Predicate] -> Always name with 'is...' or 'has...' for readability
    public static boolean isValidScore(int score) {
        return score >= 0 && score <= 100;
    }

    // [TYPE 3: Pass-by-Value Demo] -> 's' is a separate Stack copy; original is untouched
    public static void tryResetScore(int s) {
        s = 0; // Destroyed as soon as this method's stack frame pops
    }

    // [TYPE 4A: Overloaded Method #1] -> Signature: applyBonus(int, int)
    public static int applyBonus(int score, int flatPoints) {
        return Math.min(100, score + flatPoints); // Uses built-in Math.min()
    }

    // [TYPE 4B: Overloaded Method #2] -> Signature: applyBonus(int, double)
    public static double applyBonus(int score, double percentage) {
        return Math.min(100.0, score + (score * percentage));
    }

    // [TYPE 5: Varargs Method] -> 'scores' acts like an int[] inside the method
    public static double calculateAverage(int... scores) {
        if (scores.length == 0) return 0.0; // Guard clause prevents division by zero

        int sum = 0; // Block/Method-scoped variable
        for (int val : scores) {
            sum += val;
        }
        return (double) sum / scores.length; // Explicit cast avoids integer division
    }

    // [TYPE 6A: Private Value-Returning Helper] -> Internal building block
    private static int reverseNumber(int n) {
        int rev = 0;
        while (n > 0) {
            rev = (rev * 10) + (n % 10);
            n /= 10;
        }
        return rev;
    }

    // [TYPE 6B: Method Composition] -> Calls reverseNumber() to keep logic clean
    public static boolean isPalindrome(int n) {
        if (n < 0) return false; // Guard clause
        return n == reverseNumber(n);
    
    }
    
}


// =================================
//      MASTER METHODS REVISION
// =================================
// Score 84 is valid.
// After tryResetScore(), rawScore in main is still: 84
// With +6 flat bonus: 90
// With +10% bonus: 92.4
// Average of 3 exams: 85.00
// Average of 5 exams: 81.00
// Is Roll No 12321 a Palindrome? true