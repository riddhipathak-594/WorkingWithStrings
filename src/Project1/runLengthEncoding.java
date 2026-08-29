package Project1;
import java.util.Scanner;
public class runLengthEncoding {
	static String compress(String input) {

        String var = "";

        for (int i = 0; i < input.length(); i++) {

            char str = input.charAt(i);

            int num = 1;

            while (i + 1 < input.length()
                    && input.charAt(i) == input.charAt(i + 1)) {

                num++;
                i++;
            }

            var = var + str + num;
        }

        return var;
    }

    public static void main(String[] args) {

    	System.out.println("Enter string: ");
    	Scanner sc = new Scanner(System.in);
    	String str = sc.nextLine();
    	System.out.println(compress(str));
    	
        sc.close();
    }

}
