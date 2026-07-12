package String;

import java.util.Scanner;
import java.util.Arrays;

public class Anagram {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        String str1= sc.nextLine();
        String str2 =sc.nextLine();
        //str1={hellow}
        //str2={wolleh}
        char[] a = str1.toCharArray();
        char[] b = str2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        if(str1.length() == str2.length()){
           if(Arrays.equals(a, b)){
               System.out.println("it is anagram");
           }
           else {
               System.out.println("Not Anagram");
           }
        }
        else{
            System.out.println("not Anagram");
        }

    }
}
