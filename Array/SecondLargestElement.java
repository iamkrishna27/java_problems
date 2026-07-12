package Array;

public class SecondLargestElement {
    public static void main(String[] args){
        int [] arr = {12, 5, 18, 9, 30, 7};
        int max = arr[0];
        int smax = arr[0];
        for(int i = 1;i<arr.length;i++){
            if(arr[i]>max) {
                smax=max;
                max = arr[i];

            }
            else if (arr[i]>smax){
                    smax=arr[i];
                }

        }
        System.out.println(smax);
        System.out.println(max);
    }
}
