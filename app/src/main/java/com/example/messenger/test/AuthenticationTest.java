package com.example.messenger.test;

public class AuthenticationTest {
    
    public static void testValidation() {
        System.out.println("Testing ValidationUtils...");
        
        // Test email validation
        boolean validEmail1 = isValidEmail("test@example.com");
        boolean validEmail2 = isValidEmail("invalid-email");
        
        System.out.println("Valid email test: " + validEmail1); // Should be true
        System.out.println("Invalid email test: " + validEmail2); // Should be false
        
        // Test password validation
        boolean validPassword1 = isValidPassword("password123");
        boolean validPassword2 = isValidPassword("123");
        
        System.out.println("Valid password test: " + validPassword1); // Should be true
        System.out.println("Invalid password test: " + validPassword2); // Should be false
        
        // Test name validation
        boolean validName1 = isValidName("John Doe");
        boolean validName2 = isValidName("A");
        
        System.out.println("Valid name test: " + validName1); // Should be true
        System.out.println("Invalid name test: " + validName2); // Should be false
    }
    
    private static boolean isValidEmail(String email) {
        return email != null && !email.trim().isEmpty() && email.contains("@") && email.contains(".");
    }
    
    private static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }
    
    private static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty() && name.trim().length() >= 2;
    }
}
