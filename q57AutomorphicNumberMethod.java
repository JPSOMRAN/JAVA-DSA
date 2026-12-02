public class q57AutomorphicNumberMethod {
    public static void main(String[] args) {
        System.out.println("5 is Automorphic?  " + isAutomorphic(5));
        System.out.println("25 is Automorphic? " + isAutomorphic(25));
        System.out.println("76 is Automorphic? " + isAutomorphic(76));
        System.out.println("12 is Automorphic? " + isAutomorphic(12));
    }

    public static int countDigits(int n) {
        if (n == 0) return 1;
        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    public static boolean isAutomorphic(int n) {
        if (n < 0) return false;
        long square = (long) n * n;
        int digits = countDigits(n);
        long divisor = (long) Math.pow(10, digits);

        return (square % divisor) == n;
    }
}


// 5 is Automorphic?  true
// 25 is Automorphic? true
// 76 is Automorphic? true
// 12 is Automorphic? false