package String;

import java.util.Scanner;

public class PalindromepointerMethod {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int left=0;
        int right=name.length()-1;
        boolean ret =false;
        for(int i =name.length()-1;i>=0;i--){
            if (name.charAt(left) == name.charAt(right)){
                ret =true;
            }
            else {
                ret=false;
            }
            left++;
            right--;
        }
        if (ret){
            System.out.println("it is palindrom");
        }
        else{
            System.out.println("it is not palindrom");
        }

    }
}
