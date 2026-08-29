package Project1;

import java.util.Scanner;

public class longestPalindromicWord {
    static String longestPalindrome(String sentence) {

        String[] words = sentence.split("\\s+");

        String var = "";

        for (int i = 0; i < words.length; i++) {

            String temp = words[i];

            temp = temp.replaceAll("^[^a-zA-Z]+|[^a-zA-Z]+$", "");

            temp = temp.toLowerCase();

            boolean flag = true;

            int num = 0;
            int j = temp.length() - 1;

            while (num < j) {

                if (temp.charAt(num) != temp.charAt(j)) {
                    flag = false;
                    break;
                }

                num++;
                j--;
            }

            if (flag && temp.length() > var.length()) {
                var = temp;
            }
        }

        if (var.length() == 0) {
            return null;
        }

        return var;
    }

    public static void main(String[] args) {

    	System.out.println("Enter a sentence: ");
    	Scanner sc = new Scanner(System.in);
    	String str = sc.nextLine();
    	 System.out.println(longestPalindrome(str));
    	 
    	 sc.close();
    }
}
