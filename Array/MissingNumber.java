package Array;

public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 6, 7, 8, 9};
        int n = arr.length+1;
        int Expected_Sum = (n * (n + 1)) / 2;
        int Actual_Sum=0;
        for (int i=0;i<arr.length;i++){
            Actual_Sum +=arr[i];
        }
        int Missing_Number = Expected_Sum-Actual_Sum;
        System.out.println(Missing_Number);
    }
}
