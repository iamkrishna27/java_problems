package Array;

public class DuplicateWithinKDistance {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 1};

        int k = 3;

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {

                    if (j - i <= k) {

                        found = true;
                        break;

                    }

                }

            }

            if (found) {
                break;
            }

        }

        if (found)
            System.out.println("Duplicate Found");
        else
            System.out.println("Duplicate Not Found");

    }

}