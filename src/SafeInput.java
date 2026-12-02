import java.util.Scanner;

public class SafeInput {
    /**
     * Prompts the user until a non-empty string (at least one non-whitespace character) is entered.
     *
     * @param pipe   Scanner opened to read input (e.g., System.in)
     * @param prompt Prompt message displayed to the user
     * @return a non-empty String entered by the user
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.trim().isEmpty());

        return retString;
    }
}
