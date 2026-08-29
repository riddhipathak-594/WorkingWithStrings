package Project1;

import java.util.Scanner;

public class firstRepeatingCharacter {
	static Character firstRepeating(String input) {

        input = input.toLowerCase();

        for (int i = 0; i < input.length(); i++) {

            char str = input.charAt(i);

            if (str == ' ') {
                continue;
            }

            for (int j = 0; j < i; j++) {

                if (input.charAt(j) == str) {
                    return str;
                }
            }
        }

        return null;
    }

    public static void main(String[] args) {

    	System.out.println("Enter string: ");
    	Scanner sc = new Scanner(System.in);
    	String str = sc.nextLine();
    	
    	System.out.println(firstRepeating(str));
    	sc.close();
    }
}
