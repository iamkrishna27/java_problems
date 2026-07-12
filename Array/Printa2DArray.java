package Array;

import java.util.Scanner;

public class Printa2DArray {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int [][] mat = new int[4][5];
        for (int i =0;i< mat.length;i++){
            for (int j=0;j<mat[0].length;j++){
                mat[i][j]= sc.nextInt();
            }
        }
        for (int i =0 ;i< mat.length;i++){
            for (int j=0;j<mat[0].length;j++){
                System.out.print(mat[i][j]);
            }
            System.out.println();
        }
    }
}
