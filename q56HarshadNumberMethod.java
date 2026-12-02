public class q56HarshadNumberMethod {
    public static void main(String[] args) {
        int[] testNums = {18, 21, 19, 156};

        for (int num : testNums) {
            if (isHarshad(num)) {
                System.out.println(num + " is a Harshad Number.");
            } else {
                System.out.println(num + " is NOT a Harshad Number.");
            }
        }
    }

    public static boolean isHarshad(int n) {
        if (n <= 0) return false; // Guard clause

        int temp = n;
        int digitSum = 0;

        while (temp > 0) {
            digitSum += temp % 10;
            temp /= 10;
        }
        return (n % digitSum) == 0;
    }
}


// 18 is a Harshad Number.
// 21 is a Harshad Number.
// 19 is NOT a Harshad Number.
// 156 is a Harshad Number.