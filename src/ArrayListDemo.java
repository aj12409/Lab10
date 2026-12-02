import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListDemo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> dogNames = new ArrayList<>();
        boolean done = false;

        System.out.println("Welcome to the Dog Name Listmaker!");
        System.out.println("Enter your favorite dog names one at a time. Type \"Quit\" when finished.");

        while (!done) {
            String name = SafeInput.getNonZeroLenString(in, "Enter a dog name (or \"Quit\" to finish)");

            if (name.equalsIgnoreCase("Quit")) {
                done = true;
            } else {
                dogNames.add(name);
            }
        }

        System.out.println("\n--- Favorite Dog Names ---");
        System.out.println("Total dog names entered: " + dogNames.size());

        if (dogNames.isEmpty()) {
            System.out.println("No dog names were entered.");
        } else {
            for (int i = 0; i < dogNames.size(); i++) {
                System.out.println((i + 1) + ". " + dogNames.get(i));
            }
        }

        in.close();
    }
}
