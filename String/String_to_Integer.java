package String;

import java.util.Scanner;

public class String_to_Integer {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int number = 0;
        for(int i =0;i<str.length();i++){
            int value=str.charAt(i)-'0';
            number = number * 10 + value;
        }
        System.out.println(number);
    }

}
