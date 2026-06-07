package Week3;

import java.util.Scanner;

//==========================================
//1. CUSTOM EXCEPTION CLASS (Checked Exception)
//==========================================
class InvalidAgeException extends Exception {
 
 // Default constructor
 public InvalidAgeException() {
     super("Access Denied: You must be at least 18 years old.");
 }

 // Constructor that accepts a custom error message
 public InvalidAgeException(String message) {
     super(message);
 }
}

//==========================================
//2. MAIN APP AND LOGIC
//==========================================
public class CustomExceptionClass {

 // Method declares 'throws InvalidAgeException' since it's a checked exception
 public static void validateAge(int age) throws InvalidAgeException {
     if (age < 18) {
         // Explicitly triggering our custom exception instance
         throw new InvalidAgeException("Registration Failed: Provided age (" + age + ") is under 18.");
     }
     System.out.println("Access Granted! Age validation successful.");
 }

 public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     System.out.print("Please enter your age: ");
     
     try {
         // Validating input token type first
         if (scanner.hasNextInt()) {
             int inputAge = scanner.nextInt();
             
             // Testing our custom checking gate
             validateAge(inputAge);
         } else {
             System.err.println("Error: Please input a valid numeric integer value.");
         }
         
     } catch (InvalidAgeException e) {
         // Safely handling our specialized user-defined exception condition
         System.err.println("\n[CUSTOM ERROR DECAUGHT]");
         System.err.println("Message: " + e.getMessage());
         
     } finally {
         // Clean resource stream closure
         scanner.close();
         System.out.println("Validation session closed.");
     }
 }
}