package Array;

public class Stock_Buy_and_Sell {
    public static void main(String[] args){
        int[] arr={1,  5,  3,  8,  12,  4};
        int profit = 0;
        for (int i=0;i<arr.length-1;i++){
            if(arr[i+1]>arr[i]){
                profit += arr[i + 1] - arr[i];
            }
        }
        System.out.println(profit);
    }
}
