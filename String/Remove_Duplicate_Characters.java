package String;

import java.util.Scanner;

public class Remove_Duplicate_Characters {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char [] arr=str.toCharArray();
        for(int i=0;i<str.length();i++){
            boolean found = false;
            for (int j =0;j<i;j++){
                if (arr[i]==arr[j]){
                    found=true;
                    break;
                }
            }
            if(found){
                continue;
            }
            System.out.print(arr[i]);
        }

    }
}
