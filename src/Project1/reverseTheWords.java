package Project1;

import java.util.Scanner;

public class reverseTheWords {
	public static void main(String[] args)
	{

        System.out.println("Enter a sentence:");
        Scanner sc = new Scanner(System.in);
        
        String sentence = sc.nextLine();

        String[] words = sentence.trim().split("\\s+");

        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i]);

            if (i != 0) {
                System.out.print(" ");
            }
        }

        sc.close();
    }
}
