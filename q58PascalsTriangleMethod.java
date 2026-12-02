public class q58PascalsTriangleMethod {
    public static void main(String[] args) {
        printPascalsTriangle(5);
    }

    public static void printPascalsTriangle(int rows) {
        for (int n = 0; n < rows; n++) {
            // Print leading spaces for alignment
            for (int s = 0; s < rows - n - 1; s++) {
                System.out.print(" ");
            }
            for (int r = 0; r <= n; r++) {
                System.out.print(nCr(n, r) + " ");
            }
            System.out.println();
        }
    }

    // Iterative nCr avoids factorial overflow for larger numbers
    public static long nCr(int n, int r) {
        if (r > n - r) r = n - r;
        long result = 1;
        for (int i = 0; i < r; i++) {
            result = result * (n - i) / (i + 1);
        }
        return result;
    }
}


//     1 
//    1 1 
//   1 2 1 
//  1 3 3 1 
// 1 4 6 4 1