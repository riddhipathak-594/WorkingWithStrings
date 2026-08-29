package Project1;

import java.util.Scanner;

public class longestWord {
	static String longestWordCount(String sentence) {

        String[] words = sentence.split("\\s+");

        String var = "";

        for (int i = 0; i < words.length; i++) {

            String temp = words[i];

            temp = temp.replaceAll("^[^a-zA-Z]+|[^a-zA-Z]+$", "");

            if (temp.length() > var.length()) {
                var = temp;
            }
        }

        return var;
    }

    public static void main(String[] args) {

    	System.out.println("Enter a sentence: ");
    	Scanner sc = new Scanner(System.in);
    	String str = sc.nextLine();
    	System.out.println(longestWordCount(str));
    	
    	sc.close();
    }
}
