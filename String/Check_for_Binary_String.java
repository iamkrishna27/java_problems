package String;

import java.util.Scanner;

public class Check_for_Binary_String {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        boolean found = true;
        for (int i =0;i<str.length();i++){
            char c = str.charAt(i);
            if(c !='1' && c!='0'){
            found= false;
            break;
            }
        }
        if (found) {
            System.out.println("Binary String");
        } else {
            System.out.println("Not a Binary String");
        }
    }
}
