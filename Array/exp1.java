package Array;

import java.util.Scanner;

public class exp1 {
    public static void main(String [] args ){
        Scanner sc = new Scanner(System.in);
        int [] arr = {12, 5, 18, 9, 30, 7};
        int tot=0;
        int max = 0;
        for(int i =0;i<arr.length;i++){
//            System.out.println(arr[i]);
            tot += arr[i];
        if (arr[i]==9){
            System.out.println(i);
        }
            if(arr[i]>max){
                max=arr[i];

            }

        }
        System.out.println("TOTAL="+tot);
        System.out.println("Max Element :"+max);
    }
}
