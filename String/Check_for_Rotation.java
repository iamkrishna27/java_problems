package String;

import java.util.Scanner;

public class Check_for_Rotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        String temp = str1 + str1;

        if (str1.length() == str2.length()) {
            if (temp.contains(str2)) {
                System.out.println("rotaion found");
            } else {
                System.out.println("rotation not found");
            }
        } else {
            System.out.println("rotation not found");
        }
    }
}
