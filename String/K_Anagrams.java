package String;

import java.util.Scanner;

public class K_Anagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str1 = sc.nextLine();
        String str2 = sc.nextLine();

        int k = sc.nextInt();

        if (str1.length() != str2.length()) {
            System.out.println("Not K-Anagram");
            return;
        }

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for (int i = 0; i < str1.length(); i++) {
            freq1[str1.charAt(i) - 'a']++;
            freq2[str2.charAt(i) - 'a']++;
        }

        int changes = 0;

        for (int i = 0; i < 26; i++) {

            if (freq1[i] > freq2[i]) {
                changes += freq1[i] - freq2[i];
            }

        }

        if (changes <= k)
            System.out.println("K-Anagram");
        else
            System.out.println("Not K-Anagram");
    }
}
