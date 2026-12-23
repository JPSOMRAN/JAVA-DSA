import java.util.*;

/*
 * QUESTION:
 * Given an integer array `nums` (can contain negative numbers) and an integer `k`,
 * return the total number of contiguous subarrays whose sum equals `k`.
 *
 * EXPLANATION / BUGS TO WATCH IN DEBUGGING ROUNDS:
 * 1. Naive nested loops take O(N^2) and TLE for N = 10^5.
 * 2. Sliding window FAILS when negative numbers exist (shrinking doesn't guarantee smaller sum).
 * 3. Use Prefix Sum + HashMap: if (currSum - k) was seen X times earlier, there are X valid subarrays ending here.
 * 4. Always seed map.put(0L, 1) to count subarrays starting from index 0.
 * 5. Use `long` for `currSum` to prevent integer overflow when values hit 10^9.
 *
 * TIME COMPLEXITY: O(N)
 * SPACE COMPLEXITY: O(N)
 *
 * 3 EDGE CASES THAT BREAK NAIVE SOLUTIONS:
 * 1. Negative numbers (e.g., [1, -1, 0], k = 0 -> 3 subarrays).
 * 2. Subarray starting at index 0 (breaks if map.put(0L, 1) is forgotten).
 * 3. Large values near Integer.MAX_VALUE (overflows int sum; requires long).
 *
 * OUTPUT:
 * Case 1 ([1, 2, 3], k=3): 2
 * Case 2 ([1, -1, 0], k=0): 3
 * Case 3 ([1000000000, 1000000000], k=2000000000): 1
 */
public class q1SubarraySumEqualsK {
    public static void main(String[] args) {
        System.out.println("Case 1 ([1, 2, 3], k=3): " + countSubarrays(new int[]{1, 2, 3}, 3L));
        System.out.println("Case 2 ([1, -1, 0], k=0): " + countSubarrays(new int[]{1, -1, 0}, 0L));
        System.out.println("Case 3 ([1000000000, 1000000000], k=2000000000): "
                + countSubarrays(new int[]{1_000_000_000, 1_000_000_000}, 2_000_000_000L));
    }

    public static int countSubarrays(int[] nums, long k) {
        if (nums == null || nums.length == 0) return 0; // Guard clause

        Map<Long, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0L, 1); // Base case: empty prefix sum is 0

        long currSum = 0L;
        int count = 0;

        for (int num : nums) {
            currSum += num;
            count += prefixCount.getOrDefault(currSum - k, 0);
            prefixCount.put(currSum, prefixCount.getOrDefault(currSum, 0) + 1);
        }
        return count;
    }
}
