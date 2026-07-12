package String;

import java.util.Scanner;

public class First_NonRepeating_Character {
    public static void main(String [] args){
        Scanner sc =new Scanner(System.in);
        String str = sc.nextLine();
        //str ={aapple};
        char[] a=str.toCharArray();
        boolean isFound = false;
        for (int i = 0;i<str.length();i++){
            boolean found = false;
            for (int j=0;j<i;j++){
                if (a[i]==a[j]){
                 found=true;
                 break;
                }
            }
            if(found){
                continue;
            }
            int count=0;
            for (int j=0;j<str.length();j++){
                if (a[i]==a[j]){
                    count++;
                }
            }
            if(count == 1){
                System.out.println(a[i]);
                isFound = true;
                break;
            }
        }
        if (!isFound) {
            System.out.println("All are repeating character");
        }

    }
}
