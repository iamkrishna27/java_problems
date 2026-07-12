package Array;

public class DuplicateDetection {
    public static void main(String[] args){
        int [] arr = {1,2,3,4,5,6,7};
        int result = Integer.MIN_VALUE;
        for (int i =0;i<arr.length;i++){
            for (int j=i+1;j<arr.length;j++){
                if (arr[i] == arr[j]){
                    result =1;
                    break ;
                }
            }
            if(result==1){
                break;
            }
        }
        if (result==1){
            System.out.println("Df");
        }
        else{
            System.out.println("DNF");
        }
    }
}
