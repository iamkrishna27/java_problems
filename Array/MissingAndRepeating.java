package Array;

public class MissingAndRepeating {

    public static void main(String[] args) {

        int[] arr = {1,2,2,4,5};

        int n = arr.length;

        // Find repeating number
        for(int i=0;i<n;i++){

            for(int j=i+1;j<n;j++){

                if(arr[i]==arr[j]){

                    System.out.println("Repeating = "+arr[i]);

                }

            }

        }

        // Find missing number
        for(int num=1;num<=n;num++){

            boolean found=false;

            for(int i=0;i<n;i++){

                if(arr[i]==num){

                    found=true;

                    break;

                }

            }

            if(!found){

                System.out.println("Missing = "+num);

            }

        }

    }

}