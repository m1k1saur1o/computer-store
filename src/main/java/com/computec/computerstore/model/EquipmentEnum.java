package com.computec.computerstore.model;

/**
 * Represents the available types of equipment in the store.
 */
public enum EquipmentEnum {
    /** Desktop computer equipment type. */
    DESKTOP("Desktop"),
    /** Laptop computer equipment type. */
    LAPTOP("Laptop");

    private final String displayName;
    
    /**
     * Constructs an {@code EquipmentEnum} with a human-readable display name.
     *
     * @param displayName the display name of the equipment type
     */
    EquipmentEnum(String displayName) {
        this.displayName = displayName;
    }
    
    /**
     * Returns the display name of the equipment type.
     *
     * @return the display name as a string
     */
    @Override
    public String toString() {
        return displayName;
    }
}
