package String;

import java.util.Scanner;

public class ConcatenatingTwoStrings {
    public static void main(String [] args){
        Scanner sc =new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2= sc.nextLine();
        String str3=str1.concat(str2);
        System.out.println(str1+str2);
        System.out.println(str3);
    }
}
