package String;

import java.util.Scanner;

public class Remove_a_Character {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str= sc.nextLine();
        char[] arr= str.toCharArray();
        char[] result = new char[str.length()-1];
        int position = sc.nextInt();
        for (int i =0;i<position;i++){
            result[i]=arr[i];
        }
        for(int i =position;i<arr.length-1;i++){
            result[i] = arr[i + 1];
        }
            System.out.print(result);
    }
}
