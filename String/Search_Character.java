package String;

import java.util.Scanner;

public class Search_Character {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char target = sc.next().charAt(0);
        char [] arr =str.toCharArray();
        for(int i =0 ;i<str.length();i++){
            if(arr[i]==target){
                System.out.println(i);
            }
        }
    }
}
