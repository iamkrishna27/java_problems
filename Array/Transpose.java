package Array;

public class Transpose {
    public static void main(String[] args){
    int [][] mata ={{1,2,3},{4,5,6},{7,8,9}};
    int [][] resut=new int[mata[0].length][mata.length];
    for (int i =0;i<mata.length;i++){
        for (int j =0; j<mata[0].length;j++){
            resut[j][i]=mata[i][j];
        }
    }
        for (int i = 0;i<resut.length;i++){
            for (int j =0; j< resut[0].length ;j++){
                System.out.print(resut[i][j]+" ");
            }
            System.out.println();
        }
    }
}
