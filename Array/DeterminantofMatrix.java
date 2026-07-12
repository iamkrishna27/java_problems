package Array;

public class DeterminantofMatrix {
    public static void main (String [] args){
        int [][] mat = {{1,2},{4,5}};
        int deter = (mat[0][0])*(mat[1][1]) - (mat[0][1])*(mat[1][0]);
        System.out.println(deter);
    }
}
