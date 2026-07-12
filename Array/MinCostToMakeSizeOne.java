package Array;

public class MinCostToMakeSizeOne {

    public static void main(String[] args) {

        int[] arr = {4, 3, 2};

        int min = arr[0];

        // Find minimum element
        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < min) {
                min = arr[i];
            }

        }

        int cost = min * (arr.length - 1);

        System.out.println(cost);

    }
}