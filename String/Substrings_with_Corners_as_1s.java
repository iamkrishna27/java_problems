package String;

import java.util.Scanner;

public class Substrings_with_Corners_as_1s {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);

        String str=sc.nextLine();

        int ones=0;

        for(int i=0;i<str.length();i++){

            if(str.charAt(i)=='1')
                ones++;

        }

        int answer=ones*(ones+1)/2;

        System.out.println(answer);
    }
}
