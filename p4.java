import java.util.Scanner;

public class LowerCaseComparison {

    // Method to convert string to lowercase using ASCII logic
    public static String convertToLower(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            // Check if uppercase (A-Z)
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char)(ch + 32);  // Convert to lowercase
            }

            result = result + ch;
        }

        return result;
    }

    // Method to compare two strings using charAt()
    public static boolean compareStrings(String str1, String str2) {

        if (str1.length() != str2.length()) {
            return false;
        }

        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking full line input
        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        // Manual conversion
        String manualLower = convertToLower(input);

        // Built-in conversion
        String builtInLower = input.toLowerCase();

        // Compare both results
        boolean result = compareStrings(manualLower, builtInLower);

        // Output
        System.out.println("\nManual Lowercase: " + manualLower);
        System.out.println("Built-in Lowercase: " + builtInLower);
        System.out.println("Are both results same? " + result);

        sc.close();
    }
}