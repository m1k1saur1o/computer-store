package com.computec.computerstore.dto;

import java.math.BigDecimal;

public class SoldLaptop {
    
    private String clientFullName;
    private String phone;
    private String email;

    private String equipmentModel;
    private BigDecimal equipmentPrice;
    
    /**
     * Returns the client's full name.
     * @return the client's full name
     */
    public String getClientFullName() {
        return clientFullName;
    }
    
    /**
     * Sets the client's full name.
     * @param clientFullName the client's full name
     */
    public void setClientFullName(String clientFullName) {
        this.clientFullName = clientFullName;
    }
    
    /**
     * Returns the client's phone number.
     * @return the client's phone number
     */
    public String getPhone() {
        return phone;
    }
    
    /**
     * Sets the client's phone number.
     * @param phone the client's phone number
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    /**
     * Returns the client's email address.
     * @return the client's email
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Sets the client's email address.
     * @param email the client's email
     */
    public void setEmail(String email) {
        this.email = email;
    }
    
    /**
     * Returns the model of the sold laptop.
     * @return the laptop model
     */
    public String getEquipmentModel() {
        return equipmentModel;
    }
    
    /**
     * Sets the model of the sold laptop.
     * @param equipmentModel the laptop model
     */
    public void setEquipmentModel(String equipmentModel) {
        this.equipmentModel = equipmentModel;
    }
    
    /**
     * Returns the price of the sold laptop.
     * @return the laptop price
     */
    public BigDecimal getEquipmentPrice() {
        return equipmentPrice;
    }
    
    /**
     * Sets the price of the sold laptop.
     * @param equipmentPrice the laptop price
     */
    public void setEquipmentPrice(BigDecimal equipmentPrice) {
        this.equipmentPrice = equipmentPrice;
    }
}
