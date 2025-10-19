package com.computec.computerstore.model;

import java.math.BigDecimal;

/**
 * Represents an abstract piece of equipment.
 * Contains common attributes shared by different types of equipment,
 * such as brand, model, CPU, storage, RAM, price, and stock quantity.
 * 
 * <p>This class is abstract and should be extended by specific equipment types
 * (e.g., Desktop, Laptop, etc.).</p>
 */
public abstract class Equipment {

    private int equipId;
    private String brand;
    private String model;
    private String description;
    private String cpu;
    private int storageMb;
    private int ramGb;
    private BigDecimal price;
    private int stockQuantity;
    
    /**
     * Returns the equipment ID.
     * 
     * @return the equipment ID
     */
    public int getEquipId() {
        return equipId;
    }
    
    /**
     * Sets the equipment ID.
     * 
     * @param equipId the new equipment ID
     */
    public void setEquipId(int equipId) {
        this.equipId = equipId;
    }
    
    /**
     * Returns the brand of the equipment.
     * 
     * @return the brand of the equipment
     */
    public String getBrand() {
        return brand;
    }
    
    /**
     * Sets the brand of the equipment.
     * 
     * @param brand the new brand
     */
    public void setBrand(String brand) {
        this.brand = brand;
    }
    
    /**
     * Returns the model of the equipment.
     * 
     * @return the model of the equipment
     */
    public String getModel() {
        return model;
    }
    
    /**
     * Sets the model of the equipment.
     * 
     * @param model the new model
     */
    public void setModel(String model) {
        this.model = model;
    }
    
    /**
     * Returns the description of the equipment.
     * 
     * @return the description of the equipment
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Sets the description of the equipment.
     * 
     * @param description the new description
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Returns the CPU model or type used in the equipment.
     * 
     * @return the CPU description
     */
    public String getCpu() {
        return cpu;
    }
    
    /**
     * Sets the CPU model or type used in the equipment.
     * 
     * @param cpu the new CPU description
     */
    public void setCpu(String cpu) {
        this.cpu = cpu;
    }
    
    /**
     * Returns the storage capacity of the equipment in megabytes (MB).
     * 
     * @return the storage capacity in MB
     */
    public int getStorageMb() {
        return storageMb;
    }
    
    /**
     * Sets the storage capacity of the equipment in megabytes (MB).
     * 
     * @param storageMb the new storage capacity in MB
     */
    public void setStorageMb(int storageMb) {
        this.storageMb = storageMb;
    }
    
    /**
     * Returns the amount of RAM in gigabytes (GB).
     * 
     * @return the amount of RAM in GB
     */
    public int getRamGb() {
        return ramGb;
    }
    
    /**
     * Sets the amount of RAM in gigabytes (GB).
     * 
     * @param ramGb the new RAM amount in GB
     */
    public void setRamGb(int ramGb) {
        this.ramGb = ramGb;
    }
    
    /**
     * Returns the price of the equipment.
     * 
     * @return the price as a BigDecimal
     */
    public BigDecimal getPrice() {
        return price;
    }
    
    /**
     * Sets the price of the equipment.
     * 
     * @param price the new price as a BigDecimal
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    
    /**
     * Returns the number of units in stock.
     * 
     * @return the stock quantity
     */
    public int getStockQuantity() {
        return stockQuantity;
    }
    
    /**
     * Sets the number of units in stock.
     * 
     * @param stockQuantity the new stock quantity
     */
    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
    
    /**
     * Returns a string representation of the equipment in the format:
     * <pre>
     * [ID] | [Brand] [Model]
     * </pre>
     * 
     * @return a formatted string containing the equipment ID, brand, and model
     */
    @Override
    public String toString() {
        return String.format("%03d | %s %s",
                equipId,
                brand != null ? brand : "",
                model != null ? model : "").trim();
    }
}
