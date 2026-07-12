package String;

import java.util.Scanner;

public class Palindrome_String {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name  = sc.nextLine();
        String original = name;
        String reverse = "";
        for (int i = name.length()-1;i>=0;i--) reverse += name.charAt(i);
        System.out.println(reverse);
        if(reverse.equals(original)){
            System.out.println("It Is Palindrom");
        }
        else {
            System.out.println("It is Not palindrom");
        }
    }
}
