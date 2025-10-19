package com.computec.computerstore.model;

/**
 * Represents the types of discounts that can be applied to a sale.
 */
public enum DiscountEnum {
    /** No discount applied. */
    NONE("None"),
    /** A fixed amount discount. */
    FLAT("Flat"),
    /** A percentage-based discount. */
    PERCENTAGE("Percentage");

    private final String displayName;
    
    /**
     * Constructs a {@code DiscountEnum} with a human-readable display name.
     *
     * @param displayName the display name of the discount type
     */
    DiscountEnum(String displayName) {
        this.displayName = displayName;
    }
    
    /**
     * Returns the display name of the discount type.
     *
     * @return the display name
     */
    public String getDisplayName() {
        return displayName;
    }
    
    /**
     * Returns the display name of the discount type.
     *
     * @return the display name as a string
     */
    @Override
    public String toString() {
        return displayName;
    }
}
