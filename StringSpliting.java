import java.util.Scanner;

public class StringSpliting {
    public static void main(String[] args) {

        System.out.println();

        String testString="the quick Brown Fox Jumped over the lazy dog";//Example string.
        String[] words=testString.split(" ");//Seperating the words via spaces.
        int length=0;

        for (String word:words) {//Caculating array length.
            System.out.println(word);
            length++;
        }
        System.out.println("There are " + length + " words in the string.");

        Scanner inputScanner= new Scanner(System.in);//Reading user input.
        System.out.println();

        System.out.println("Please enter a sentence with the words separated by spaces.");
        String UserString=inputScanner.nextLine();//Same method as above.
        String[] Words=UserString.split(" ");
        int Length=0;

        for (String word:Words) {
            System.out.println(word);
            Length++;
        }
        System.out.println("There are " + Length + " words in the user's string.");

        inputScanner.close();
        System.out.println();
    }
}