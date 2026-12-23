/*
 * QUESTION:
 * Given a lowercase English string `s`, return the index of the first non-repeating
 * character in it. If it does not exist, return -1.
 *
 * EXPLANATION:
 * 1. Use a fixed `int[26]` array instead of HashMap for O(1) space and faster ASCII indexing (`c - 'a'`).
 * 2. Pass 1: Count frequency of every character.
 * 3. Pass 2: Scan the original string left-to-right and return the first index with frequency == 1.
 * 4. Avoid `s.indexOf(c) == s.lastIndexOf(c)` inside a loop (that is O(N^2)).
 *
 * TIME COMPLEXITY: O(N)
 * SPACE COMPLEXITY: O(1) (fixed 26-length array)
 *
 * 3 EDGE CASES THAT BREAK NAIVE SOLUTIONS:
 * 1. Empty string `""` or single char `"a"` (must return -1 and 0 respectively).
 * 2. All characters repeat (e.g., `"aabb"`) -> must return -1.
 * 3. Mixed uppercase/lowercase if not normalized (throws ArrayIndexOutOfBoundsException on `c - 'a'`).
 *
 * OUTPUT:
 * "leetcode" -> 0
 * "loveleetcode" -> 2
 * "aabb" -> -1
 */
public class q2FirstUniqueChar {
    public static void main(String[] args) {
        System.out.println("\"leetcode\" -> " + firstUniqChar("leetcode"));
        System.out.println("\"loveleetcode\" -> " + firstUniqChar("loveleetcode"));
        System.out.println("\"aabb\" -> " + firstUniqChar("aabb"));
    }

    public static int firstUniqChar(String s) {
        if (s == null || s.isEmpty()) return -1;

        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }
}
