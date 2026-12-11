public class q672DArray {
    public static void main(String[] args) {
        // 3 rows (students) x 3 columns (subjects)
        int[][] marks = {
            {85, 90, 78}, // Student 1 (Row 0)
            {92, 88, 95}, // Student 2 (Row 1)
            {76, 84, 80}  // Student 3 (Row 2)
        };

        // Outer loop goes through each row (student)
        for (int i = 0; i < marks.length; i++) {
            int rowSum = 0;
            System.out.print("Student " + (i + 1) + ": ");

            // Inner loop goes through each column (subject)
            for (int j = 0; j < marks[i].length; j++) {
                System.out.print(marks[i][j] + " ");
                rowSum += marks[i][j];
            }

            System.out.println("| Total: " + rowSum);
            
        }
    }
}

/*
Student 1: 85 90 78 | Total: 253
Student 2: 92 88 95 | Total: 275
Student 3: 76 84 80 | Total: 240

 */
