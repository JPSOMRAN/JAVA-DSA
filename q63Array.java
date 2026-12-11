public class q63Array {
    public static void main(String[] args) {
        // 1. Arrays with different elements
        int[] a = {90, 85, 78, 92, 81, 91};
        int[] b = {99, 54, 98, 24, 44, 64};

        // First execution: print original array 'a'
        for (int i : a) {
            System.out.println(i);
        }

        System.out.println("---");

        // 2. Modify one element after first execution
        a[4] = 55; // Changes 81 (index 4) to 55
        b[3] = 11;
        // Second execution: print updated array 'a'
        for (int i : a) {
            System.out.println(i);
        }

        System.out.println("---");

        for (int j : b) {
            System.out.println(j);
        }

        System.out.println("---");

        // 3. Separate empty array named 'c' (since 'b' is already used above)
        int[] c = new int[5];
        c[4] = 55;
        for (int i : c) {
            System.out.println(i);
        }
    }
}


/*An array in Java is a fixed-size container object that 
stores multiple values of the exact same data type in 
contiguous memory locations.
 */
/*
90
85
78
92
81
91
---
90
85
78
92
55
91
---
99
54
98
11
44
64
---
0
0
0
0
55 */