package Array;
public class MoveAllZerostotheEnd {
    public static void main(String[] args){
        int [] nums ={0,1,2,3,0,4,5,0,6,0};
        int pointer =0;
        for (int i=0;i<nums.length;i++){
            if(nums[i] != 0){
                int temp = nums[pointer];
                nums[pointer]=nums[i];
                nums[i]=temp;
                pointer++;
            }
        }

        for (int i =0;i<nums.length;i++){
            System.out.print(nums[i]);
        }
    }
}
