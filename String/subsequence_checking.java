package String;

import java.util.Scanner;

public class subsequence_checking {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String big = sc.nextLine();   // larger string
        String small = sc.nextLine(); // smaller string

        int j = 0; // pointer for small string

        // go through big string
        for (int i = 0; i < big.length() && j < small.length(); i++) {
            if (big.charAt(i) == small.charAt(j)) {
                j++; // move in small string if match found
            }
        }

        if (j == small.length()) {
            System.out.println("subsequence");
        } else {
            System.out.println("not subsequence");
        }
    }
}
