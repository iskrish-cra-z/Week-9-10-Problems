import java.util.Scanner;

public class CharacterFrequency {

    // Method to find unique characters using charAt() and nested loops
    public static char[] uniqueCharacters(String text) {
        String unique = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            boolean isUnique = true;

            // Check if already present in 'unique'
            for (int j = 0; j < unique.length(); j++) {
                if (ch == unique.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                unique = unique + ch;
            }
        }

        // Convert String to char array
        char[] result = new char[unique.length()];
        for (int i = 0; i < unique.length(); i++) {
            result[i] = unique.charAt(i);
        }

        return result;
    }

    // Method to find frequency and return 2D array
    public static String[][] frequencyOfCharacters(String text) {

        int[] freq = new int[256];  // ASCII size

        // Count frequency
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            freq[ch]++;
        }

        // Get unique characters
        char[] unique = uniqueCharacters(text);

        // Create 2D array [char, frequency]
        String[][] result = new String[unique.length][2];

        for (int i = 0; i < unique.length; i++) {
            result[i][0] = String.valueOf(unique[i]);
            result[i][1] = String.valueOf(freq[unique[i]]);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String[][] output = frequencyOfCharacters(text);

        // Display result
        System.out.println("\nCharacter Frequencies:");
        for (int i = 0; i < output.length; i++) {
            System.out.println(output[i][0] + " : " + output[i][1]);
        }

        sc.close();
    }
}