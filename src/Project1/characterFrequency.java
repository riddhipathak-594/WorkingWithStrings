package Project1;

import java.util.Scanner;

public class characterFrequency {

    static void solve(String input) {

        int[] arr = new int[256];

        input = input.toLowerCase();

        for (int i = 0; i < input.length(); i++) {

            char str = input.charAt(i);

            if (str != ' ') {
                arr[str]++;
            }
        }

        for (int i = 0; i < input.length(); i++) {

            char str = input.charAt(i);

            if (str != ' ' && arr[str] != 0) {

                System.out.println(str + " = " + arr[str]);
                arr[str] = 0;
            }
        }
    }

    public static void main(String[] args) {

    	System.out.println("Enter a sentence: ");
    	Scanner sc = new Scanner(System.in);
    	String str = sc.nextLine();
    	solve(str);
    	
    	sc.close();
    }
}
