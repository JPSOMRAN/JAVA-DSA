import java.util.*;

/*
 * QUESTION:
 * Given a string `s`, find the length of the longest substring without repeating characters.
 *
 * EXPLANATION (WHAT TO AUDIT IN AI-GENERATED CODE):
 * 1. Maintain a sliding window `[left, right]` and store each char's LAST SEEN index in a Map.
 * 2. CRITICAL BUG TO CHECK: `left = Math.max(left, lastSeen.get(ch) + 1);`
 *    Without `Math.max`, encountering an old duplicate BEFORE `left` (like the second 'a' in "abba")
 *    moves `left` BACKWARD and counts the duplicate 'b' twice!
 *
 * TIME COMPLEXITY: O(N)
 * SPACE COMPLEXITY: O(min(N, charset))
 *
 * 3 EDGE CASES THAT BREAK NAIVE SOLUTIONS:
 * 1. "abba" (tests whether `left` erroneously jumps backward).
 * 2. Empty string `""` (must return 0, not 1).
 * 3. All identical characters `"bbbb"` (must return 1).
 *
 * OUTPUT:
 * "abcabcbb" -> 3
 * "abba" -> 2
 * "bbbb" -> 1
 */
public class q3LongestUniqueSubstring {
    public static void main(String[] args) {
        System.out.println("\"abcabcbb\" -> " + lengthOfLongestSubstring("abcabcbb"));
        System.out.println("\"abba\" -> " + lengthOfLongestSubstring("abba"));
        System.out.println("\"bbbb\" -> " + lengthOfLongestSubstring("bbbb"));
    }

    public static int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) return 0;

        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (lastSeen.containsKey(ch)) {
                left = Math.max(left, lastSeen.get(ch) + 1);
            }
            lastSeen.put(ch, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
