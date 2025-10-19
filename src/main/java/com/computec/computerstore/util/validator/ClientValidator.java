package com.computec.computerstore.util.validator;

import java.util.regex.Pattern;

/**
 * Provides validation methods for client data such as RUT, email, and phone number.
 */
public class ClientValidator {
    
    /** Pattern for validating Chilean RUT (7-8 digits followed by a check digit) */
    private static final Pattern RUT_PATTERN = Pattern.compile("^\\d{7,8}-[\\dkK]$");
    
    /** Pattern for validating email addresses (case-insensitive) */
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{1,}$",
            Pattern.CASE_INSENSITIVE
    );
    
    /** Pattern for validating phone numbers (starts with + followed by digits) */
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+\\d+$");
    
    /**
     * Validates a Chilean RUT.
     * @param rut the RUT string
     * @return true if the RUT matches the expected pattern, false otherwise
     */
    public static boolean validateRut(String rut) {
        if (rut == null || rut.isEmpty()) {
            return false;
        }
        return RUT_PATTERN.matcher(rut).matches();
    }
    
    /**
     * Validates that a string is not null or empty.
     * @param value the string to validate
     * @return true if the string is not null and not blank
     */
    public static boolean validateNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
    
    /**
     * Validates an email address.
     * @param email the email string
     * @return true if the email matches the pattern, false otherwise
     */
    public static boolean validateEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }
    
    /**
     * Validates a phone number.
     * @param phone the phone string
     * @return true if the phone matches the pattern, false otherwise
     */
    public static boolean validatePhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone.trim()).matches();
    }
}
