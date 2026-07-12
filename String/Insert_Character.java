package String;

import java.util.Scanner;

public class Insert_Character {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char [] arr =str.toCharArray();
        char input =sc.next().charAt(0);
        char [] result =new char[arr.length+1];
        int position =4;
        for (int i = 0; i < position; i++) {
            result[i] = arr[i];
        }
        result[position] = input;
        for (int i = position; i < arr.length; i++) {
            result[i + 1] = arr[i];
        }
        System.out.print(result);
    }
}
