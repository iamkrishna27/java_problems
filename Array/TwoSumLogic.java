package Array;

public class TwoSumLogic {
    public static void main(String [] args){
        int [] arr ={3,5,8,2};
        int traget =10;
        for(int i=0;i<arr.length;i++){
            for (int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j] == traget){
                    System.out.print(i+" "+j);
                    break;
                }
            }
        }
    }
}
