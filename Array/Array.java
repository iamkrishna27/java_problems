package Array;

import java.util.*;
public class Array {
    public static void main(String[] args){
        System.out.println("hellow");
        int [] mark = new int[50];
        mark[1]=20;
        mark[0]=10;
        mark[4]=50;
        int [] cop = mark.clone();
        int [][] mat=new int[3][3];
        mat[0][1] = 20;
        mat[1][2]=45;
        mat[0][0]=65;
        int []  roll = {10,20,30,40,50};

        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
        for(int i =0;i<roll.length;i++){
//            System.out.println(mark[i]);
            System.out.println(roll[i]);
        }
//        System.out.println(mark.length);
    }
}