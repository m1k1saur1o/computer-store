package com.computec.computerstore.model;

/**
 * Represents a desktop computer, extending the base {@link Equipment} class.
 * Includes specific attributes such as power supply capacity and motherboard form factor.
 */
public class Desktop extends Equipment {

    private int psuWatts;
    private String motherboardForm;
    
    /**
     * Returns the power supply capacity in watts.
     * 
     * @return the PSU wattage
     */
    public int getPsuWatts() {
        return psuWatts;
    }
    
    /**
     * Sets the power supply capacity in watts.
     * 
     * @param psuWatts the new PSU wattage
     */
    public void setPsuWatts(int psuWatts) {
        this.psuWatts = psuWatts;
    }
    
    /**
     * Returns the motherboard form factor (e.g., ATX, Micro-ATX, Mini-ITX).
     * 
     * @return the motherboard form factor
     */
    public String getMotherboardForm() {
        return motherboardForm;
    }
    
    /**
     * Sets the motherboard form factor.
     * 
     * @param motherboardForm the new motherboard form factor
     */
    public void setMotherboardForm(String motherboardForm) {
        this.motherboardForm = motherboardForm;
    }
}
