package Project1;

import java.util.Scanner;

public class palindromeSentence {
	public static void main(String[] args)
	{
		System.out.println("Enter a sentence: ");
		
		Scanner sc = new Scanner(System.in);
		
		String str = sc.nextLine();
		
		String temp="";
		
		for(int k=0;k<str.length();k++)
		{
			if((str.charAt(k)>='a' && str.charAt(k)<='z') || (str.charAt(k)>='A' && str.charAt(k)<='Z') )
			{
				if(str.charAt(k)>='A' && str.charAt(k)<='Z')
					temp+= (char) (str.charAt(k)+32);
				else
				temp+= str.charAt(k);
			}
		}
		
		int i=0,j=temp.length()-1;
		int flag=0;
		
		while(i<j)
		{
			if(temp.charAt(i) != temp.charAt(j))
			{
				flag=1;
				break;
			}
			i++;
			j--;
		}
		
		if(flag==1)
			System.out.println("False");
		else
			System.out.println("True");
		
		sc.close();
	}
}
