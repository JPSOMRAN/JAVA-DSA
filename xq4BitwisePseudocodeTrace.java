/*
 * QUESTION:
 * Given an array where every element appears exactly twice except one element,
 * find that unique element in O(N) time and O(1) space. Also check if it is a power of 2.
 *
 * EXPLANATION (CAPGEMINI PSEUDOCODE TRACE):
 * 1. XOR properties: `a ^ a = 0` and `a ^ 0 = a` (order doesn't matter).
 * 2. All duplicate pairs cancel out to 0, leaving only the single unique value.
 * 3. Power-of-2 check: A power of 2 has exactly ONE set bit in binary (e.g., 8 = 1000, 7 = 0111).
 *    So `n > 0 && (n & (n - 1)) == 0` is true ONLY for powers of 2.
 *
 * TIME COMPLEXITY: O(N)
 * SPACE COMPLEXITY: O(1)
 *
 * 3 EDGE CASES THAT BREAK NAIVE SOLUTIONS:
 * 1. Single-element array `[42]` -> must return 42.
 * 2. Unique element is `0` -> `(0 & -1) == 0` would falsely say power of 2 without `n > 0`.
 * 3. Negative numbers -> `n > 0` guards against negative bit patterns.
 *
 * OUTPUT:
 * Unique element: 8
 * Is 8 a power of 2? true
 * Is 0 a power of 2? false
 */
public class q4BitwisePseudocodeTrace {
    public static void main(String[] args) {
        int[] nums = {4, 1, 2, 1, 2, 4, 8};
        int unique = findUnique(nums);

        System.out.println("Unique element: " + unique);
        System.out.println("Is " + unique + " a power of 2? " + isPowerOfTwo(unique));
        System.out.println("Is 0 a power of 2? " + isPowerOfTwo(0));
    }

    public static int findUnique(int[] nums) {
        int xor = 0;
        for (int n : nums) {
            xor ^= n;
        }
        return xor;
    }

    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
}
