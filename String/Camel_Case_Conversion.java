package String;

import java.util.Scanner;

public class Camel_Case_Conversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        boolean makeUpper = true;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == ' ') {
                makeUpper = true;
                continue;
            }

            if (makeUpper) {
                System.out.print(Character.toUpperCase(ch));
                makeUpper = false;
            } else {
                System.out.print(ch);
            }
        }
    }
}