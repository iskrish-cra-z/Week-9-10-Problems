import java.util.Scanner;

public class NumberFormatDemo {

    // Method to GENERATE exception (no handling)
    public static void generateException(String text) {
        System.out.println("\nGenerating Exception...");

        // This will throw NumberFormatException if text is not a valid number
        int num = Integer.parseInt(text);  // ❌ crash point

        System.out.println("Converted number: " + num); // won't execute if exception occurs
    }

    // Method to HANDLE exception using try-catch
    public static void handleException(String text) {
        System.out.println("\nHandling Exception...");

        try {
            int num = Integer.parseInt(text);  // ❌ may throw exception
            System.out.println("Converted number: " + num);
        } 
        catch (NumberFormatException e) {
            System.out.println("NumberFormatException caught: " + e);
            System.out.println("Input is not a valid integer!");
        } 
        catch (RuntimeException e) {
            // Generic runtime exception (extra safety)
            System.out.println("RuntimeException caught: " + e);
        }

        System.out.println("Program continues after handling exception.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a value (text or number): ");
        String input = sc.next();

        // 1️⃣ This will crash the program if input is not a number
        // Uncomment to see the exception
        // generateException(input);

        // 2️⃣ This safely handles the exception
        handleException(input);

        sc.close();
    }
}