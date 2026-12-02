public class q60VarargsRangeMethod {
    public static void main(String[] args) {
        System.out.println("Range of (15, 42): " + findRange(15, 42));
        System.out.println("Range of (88, 12, 95, 40, 67): " + findRange(88, 12, 95, 40, 67));
        System.out.println("Range of single value (50): " + findRange(50));
    }

    public static int findRange(int... nums) {
        if (nums.length == 0) return 0; // Guard clause

        int min = nums[0];
        int max = nums[0];

        for (int n : nums) {
            if (n < min) min = n;
            if (n > max) max = n;
        }
        return max - min;
    }
}


// Range of (15, 42): 27
// Range of (88, 12, 95, 40, 67): 83
// Range of single value (50): 0