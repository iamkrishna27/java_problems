package Array;

import java.util.Arrays;
import java.util.Scanner;

public class inputarray {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int[][] mark = new int[3][4];
        for(int i = 0; i<mark.length;i++) {
            for (int j = 0; j < mark[0].length; j++) {
                mark[i][j] = sc.nextInt();
            }
        }
        for (int i =0; i<mark.length;i++) {
            for (int j = 0; j < mark[0].length; j++) {
                System.out.print(mark[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println(Arrays.toString(mark));
//        int [] age= new int[5];
//        age[0]=27;
//        age[1]=10;
//        for(int num: age){
//            System.out.println(num);
//        }
    }
}
