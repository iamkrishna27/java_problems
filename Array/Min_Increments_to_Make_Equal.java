package Array;

public class Min_Increments_to_Make_Equal {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3};

        int max = arr[0];

        // Find maximum element
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        int increments = 0;

        // Count required increments
        for (int i = 0; i < arr.length; i++) {
            increments += (max - arr[i]);
        }

        System.out.println(increments);
    }
}