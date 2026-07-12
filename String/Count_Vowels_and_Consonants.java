package String;

import java.util.Scanner;

public class Count_Vowels_and_Consonants {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int vowels = 0;
        int consonants = 0;
        for (int i =0 ;i<name.length();i++){
            char ch=name.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                vowels++;
            }
            else {
                consonants++;
            }
        }
        System.out.println("vowels =>"+vowels);
        System.out.println("consonants=>"+consonants);
    }
}
