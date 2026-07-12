package Array;

import java.util.Scanner;

public class AddElementsinanArray {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = {1,2,3,4,5,6,7};
        int [] narr = new int[arr.length+1];
        for (int i = 0; i<arr.length;i++){
            narr[i]=arr[i];
        }
        narr[arr.length]=n;
        for (int i =0;i<narr.length;i++){
            System.out.print(narr[i]+" ");
        }
    }
}
