package Array;

public class Maximum_Minimum {
    public static void main(String [] args){
        int[] arr = {18, 2, 9, 31, 15};
        int max=Integer.MIN_VALUE;
        int min=arr[0];
        for(int i =1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if (arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println(max);
        System.out.println(min);

    }
}
