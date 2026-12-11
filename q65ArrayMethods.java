public class q65ArrayMethods {
    public static void main(String[] args) {
        int[] marks = {90, 85, 78, 92, 81};

        // Call methods by passing the array 'marks'
        int total = calculateSum(marks);
        int highest = findMax(marks);

        System.out.println("Total Marks: " + total);
        System.out.println("Highest Mark: " + highest);
    }

    // Method 1: Takes an int array and returns the sum
    static int calculateSum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num; // Adds each element to sum
        }
        return sum;
    }

    // Method 2: Takes an int array and returns the largest value
    static int findMax(int[] arr) {
        int max = arr[0]; // Start by assuming the first element is largest
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; // Update max if a bigger number is found
            }
        }
        return max;
        
    }
}

/*Total Marks: 426
Highest Mark: 92
*/
