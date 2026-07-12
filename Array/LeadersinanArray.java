package Array;

public class LeadersinanArray {
    public static void main(String[] args) {
        int[] arr = {1, 4, 3, 5, 6, 2, 7, 4, 2, 8, 1};
        int right = 0;
        for (int i = 0; i < arr.length; i++) {
            boolean isLeader=false;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]<arr[j]){
                    isLeader=true;
                    break;
                }
            }
            if(isLeader){
                continue;
            }
            System.out.println(arr[i]+"isLeader");
        }
    }
}
