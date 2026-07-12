package Array;

import java.text.Format;

public class AddTwoMatrices {
    public static void main(String [] args){
        int [][] mata= { {1,2,3}, {4,3,2} };
        int [][] matb= {{1,2,3},{4,5,6}};
        int [][] matr=new int[mata.length][mata[0].length];
        for (int i = 0;i<matr.length;i++) {
            for (int j = 0; j < matr[0].length; j++) {
                matr[i][j]=mata[i][j]+matb[i][j];
            }
        }
        for (int i = 0;i<matr.length;i++){
            for (int j =0; j< matr[0].length ;j++){
                System.out.print(matr[i][j]);
            }
            System.out.println();
        }
    }
}
