public class q66ArrayMethod {
    public static void main(String[] args) {

        int[] marks = {90, 85, 78, 92, 81};

        int total = calculateSum(marks);
        int highest = findMax(marks);
        int lowest = findMin(marks);
        double average = calculateAverage(marks);

        System.out.println("Total Marks: " + total);
        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);
        System.out.println("Average Mark: " + average);
    }

    
    // 1. Sum of all elements
    static int calculateSum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    
    // 2. Largest element
    static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // 3. Smallest element
    static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) { // Flipped '>' to '<'
                min = arr[i];
            }
        }
        return min;
    }

    // 4. Average (reuses calculateSum and casts to double for decimals)
    static double calculateAverage(int[] arr) {
        int sum = calculateSum(arr);
        return (double) sum / arr.length; // Typecasting avoids integer division!
    }
}

/*Total Marks: 426
Highest Mark: 92
Lowest Mark: 78
Average Mark: 85.2
 */