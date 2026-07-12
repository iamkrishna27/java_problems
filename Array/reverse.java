package Array;

public class reverse {
    public static void main(String[] args){
        int [] arr = { 10,80,20,60,30,100};
      int left = 0;
      int right = arr.length-1;
      int temp =0;
      while(left<right){
          temp= arr[left];
          arr[left]=arr[right];
          arr[right]=temp;
          left++;
          right--;
      }
      for (int i=0;i<arr.length;i++){
          System.out.print(arr[i]+" ");
      }
    }
}
