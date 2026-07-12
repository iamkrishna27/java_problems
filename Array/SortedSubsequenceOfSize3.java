package Array;

public class SortedSubsequenceOfSize3 {

    public static void main(String[] args) {

        int[] arr = {12,11,10,5,6,2,30};

        boolean found = false;

        for(int i=0;i<arr.length-2;i++){

            for(int j=i+1;j<arr.length-1;j++){

                for(int k=j+1;k<arr.length;k++){

                    if(arr[i] < arr[j] && arr[j] < arr[k]){

                        System.out.println(arr[i]+" "+arr[j]+" "+arr[k]);

                        found = true;

                        break;

                    }

                }

                if(found) break;

            }

            if(found) break;

        }

        if(!found){

            System.out.println("No such subsequence");

        }

    }

}