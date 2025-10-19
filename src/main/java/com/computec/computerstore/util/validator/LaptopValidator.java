package com.computec.computerstore.util.validator;

import java.math.BigDecimal;

/**
 * Provides validation methods for laptop equipment fields.
 */
public class LaptopValidator {
    
    /**
     * Validates that a string is not null or empty.
     * @param value the string to validate
     * @return true if the string is not null and not blank
     */
    public static boolean validateNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
    
    /**
     * Validates that an integer is positive (greater than 0).
     * @param value the integer to validate
     * @return true if the integer is positive
     */
    public static boolean validatePositiveInt(int value) {
        return value > 0;
    }
    
    /**
     * Validates that a BigDecimal is positive (greater than 0).
     * @param value the BigDecimal to validate
     * @return true if the value is not null and greater than 0
     */
    public static boolean validatePositiveBigDecimal(BigDecimal value) {
        return value != null && value.compareTo(BigDecimal.ZERO) > 0;
    }
    
    /**
     * Validates that a BigDecimal has the specified precision and scale.
     * @param value the BigDecimal to validate
     * @param precision total number of digits allowed
     * @param scale number of digits allowed after the decimal point
     * @return true if the value is null or conforms to the specified precision and scale
     */
    public static boolean validateDecimal(BigDecimal value, int precision, int scale) {
        if (value == null) {
            return true; 
        }
        BigDecimal absValue = value.abs();

        if (absValue.scale() > scale) {
            return false;
        }

        int integerDigits = absValue.precision() - absValue.scale();
        if (integerDigits > (precision - scale)) {
            return false;
        }

        return true;
    }
}
