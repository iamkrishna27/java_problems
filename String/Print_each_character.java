package String;

import java.util.Scanner;

public class Print_each_character {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        System.out.println(name);
        for (int i =0; i<name.length();i++){
            System.out.println(name.charAt(i));
        }
    }
}
