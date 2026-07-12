package String;

import java.util.Scanner;

public class Pangram {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine().toLowerCase(); // convert to lowercase
        boolean isPangram = true;

        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (str.indexOf(ch) == -1) { // check if letter is missing
                isPangram = false;
                break;


            }
        }

        if (isPangram) {
            System.out.println("The string is a pangram.");
        } else {
            System.out.println("The string is NOT a pangram.");
        }
    }
}
