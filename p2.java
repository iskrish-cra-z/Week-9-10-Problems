import java.util.Scanner;

public class StringExceptionDemo {

    // Method to GENERATE exception (no handling)
    public static void generateException(String str) {
        System.out.println("\nGenerating Exception...");
        
        // Accessing index beyond string length
        // This will crash the program
        char ch = str.charAt(str.length());  // ❌ invalid index
        
        System.out.println("Character: " + ch); // won't execute
    }

    // Method to HANDLE exception using try-catch
    public static void handleException(String str) {
        System.out.println("\nHandling Exception...");

        try {
            // Again accessing invalid index
            char ch = str.charAt(str.length());  // ❌ invalid index
            System.out.println("Character: " + ch);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Exception caught: " + e);
            System.out.println("You tried to access an index outside the string length!");
        }

        System.out.println("Program continues after handling exception.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.next();

        // 1️⃣ This will crash the program
        // Uncomment to see the exception (program will stop here)
        // generateException(str);

        // 2️⃣ This will handle the exception properly
        handleException(str);

        sc.close();
    }
}