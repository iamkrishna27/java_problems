package String;

import java.util.Scanner;

public class Check_Subsequence {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2=sc.nextLine();
        int j =0;
        for (int i =0;i<str1.length()&&j<str2.length();i++){
            if(str1.charAt(i)==str2.charAt(j)){
                j++;
            }
        }
        if (j == str2.length()){
            System.out.println("Subsequence");
        }
        else {
            System.out.println("Not_Subsequence");
        }
    }
}
