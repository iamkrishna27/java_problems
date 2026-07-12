package Array;

public class SplitArrayIntoThreeEquals {

    public static void main(String[] args) {

        int[] arr = {1,2,3,0,3};

        int sum = 0;

        for(int num : arr){

            sum += num;

        }

        if(sum % 3 != 0){

            System.out.println("Not Possible");
            return;

        }

        int target = sum / 3;

        int currentSum = 0;

        int count = 0;

        for(int i = 0; i < arr.length; i++){

            currentSum += arr[i];

            if(currentSum == target){

                count++;

                currentSum = 0;

            }

        }

        if(count >= 3){

            System.out.println("Possible");

        }else{

            System.out.println("Not Possible");

        }

    }

}