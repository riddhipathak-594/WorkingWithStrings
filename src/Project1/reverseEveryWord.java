package Project1;

import java.util.Scanner;

public class reverseEveryWord {
	public static void main(String[] args)
	{		
		System.out.println("Enter a sentence: ");
		
		Scanner sc = new Scanner(System.in);
		
		String str = sc.nextLine();
		
		String[] words= str.trim().split("\\s+");
		for(int i=0;i<words.length;i++)
		{
			String temp = new StringBuilder(words[i]).reverse().toString();
			System.out.print(temp);
			if(i<words.length-1)
			System.out.print(" ");
		}
		
		sc.close();
	}
}
