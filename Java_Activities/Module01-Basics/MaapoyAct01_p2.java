public class MaapoyAct01_p2 {
    public static void main(String[] args) {

        int[] numbers = { 3, 9, 4, 12 };

        // Holds the smallest value found so far.
        // Start with the first element as the initial smallest.
        int smallest = numbers[0];

        // Check every element in the array.
        for (int i = 1; i < numbers.length; i++) {

            // Update smallest if a lower value is found.
            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }

        // Display the smallest number.
        System.out.println("Smallest number: " + smallest);
    }
}
