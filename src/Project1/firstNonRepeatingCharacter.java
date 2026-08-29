package Project1;

import java.util.Scanner;

public class firstNonRepeatingCharacter {

	    static Character firstNonRepeating(String input) {

	        input = input.toLowerCase();

	        for (int i = 0; i < input.length(); i++) {

	            char str = input.charAt(i);

	            if (str == ' ') {
	                continue;
	            }

	            int num = 0;

	            for (int j = 0; j < input.length(); j++) {

	                if (input.charAt(j) == str) {
	                    num++;
	                }
	            }

	            if (num == 1) {
	                return str;
	            }
	        }

	        return null;
	    }

	    public static void main(String[] args) {

	    	System.out.println("Enter string: ");
	    	Scanner sc = new Scanner(System.in);
	    	String str = sc.nextLine();
	    	System.out.println(firstNonRepeating(str));
	    	
	        sc.close();
	    }
}
