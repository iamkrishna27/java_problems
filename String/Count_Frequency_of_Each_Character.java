package String;

import java.util.Scanner;

public class Count_Frequency_of_Each_Character {
    public static void main(String[] args){
        String name = "krishnaa";

        for (int i =0;i<name.length();i++){
            boolean exit = false;
            for (int j = 0; j < i; j++){
                if (name.charAt(i)==name.charAt(j)){
                    exit=true;
                    break;
                }
                }

            if(exit){
                continue;
            }
            int count =0;
            for (int j =0;j<name.length();j++){
                if (name.charAt(i)==name.charAt(j)){
                    count++;
                }
            }
            System.out.println(name.charAt(i)+"=>"+count);
        }
    }
}
