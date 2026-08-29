package Project1;

import java.util.Scanner;

public class anagramDetector {
	 static boolean isAnagram(String first, String second) {

	        first = first.toLowerCase();
	        second = second.toLowerCase();

	        int[] arr = new int[256];

	        for (int i = 0; i < first.length(); i++) {

	            char str = first.charAt(i);

	            if (Character.isLetterOrDigit(str)) {
	                arr[str]++;
	            }
	        }

	        for (int i = 0; i < second.length(); i++) {

	            char str = second.charAt(i);

	            if (Character.isLetterOrDigit(str)) {
	                arr[str]--;
	            }
	        }

	        for (int i = 0; i < arr.length; i++) {

	            if (arr[i] != 0) {
	                return false;
	            }
	        }

	        return true;
	    }

	    public static void main(String[] args) {

	    	System.out.println("Enter string1: ");
	    	Scanner sc = new Scanner(System.in);
	    	String str1 = sc.nextLine();
	    	
	    	System.out.println("Enter string2: ");
	    	Scanner sc2 = new Scanner(System.in);
	    	String str2 = sc2.nextLine();
	    	
	    	System.out.println(isAnagram(str1 , str2));
	    	
	        sc.close();
	        sc2.close();
	    }
}
