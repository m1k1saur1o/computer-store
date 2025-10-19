package com.computec.computerstore.model;

/**
 * Represents a client with personal and contact information.
 * Each client has an ID, RUT (Chilean ID), name, last name, email, phone, city, and address.
 */
public class Client {

    private int id;
    private String rut;
    private String name;
    private String lastName;
    private String email;
    private String phone;
    private String city;
    private String address;
    
    /** 
     * Default constructor that creates an empty client.
     */
    public Client() {
    }
    
    /**
     * Creates a new Client with all the given details.
     * 
     * @param id the unique ID of the client
     * @param rut the Chilean national ID (RUT)
     * @param name the client's first name
     * @param lastName the client's last name
     * @param email the client's email address
     * @param phone the client's phone number
     * @param city the city where the client resides
     * @param address the client's physical address
     */
    public Client(
            int id,
            String rut,
            String name,
            String lastName,
            String email,
            String phone,
            String city,
            String address
    ) {
        this.id = id;
        this.rut = rut;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.city = city;
        this.address = address;
    }
    
    /**
     * Returns the unique ID of the client.
     * 
     * @return the client's ID
     */
    public int getId() {
        return id;
    }
    
    /**
     * Returns the client's RUT.
     * 
     * @return the client's RUT
     */
    public String getRut() {
        return rut;
    }
    
    /**
     * Sets the client's RUT.
     * 
     * @param rut the new RUT for the client
     */
    public void setRut(String rut) {
        this.rut = rut;
    }
    
    /**
     * Returns the client's first name.
     * 
     * @return the client's first name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Sets the client's first name.
     * 
     * @param name the new first name for the client
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Returns the client's last name.
     * 
     * @return the client's last name
     */
    public String getLastName() {
        return lastName;
    }
    
    /**
     * Sets the client's last name.
     * 
     * @param lastName the new last name for the client
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    /**
     * Returns the client's email address.
     * 
     * @return the client's email
     */

    public String getEmail() {
        return email;
    }
    
    /**
     * Sets the client's email address.
     * 
     * @param email the new email for the client
     */
    public void setEmail(String email) {
        this.email = email;
    }
    
    /**
     * Returns the client's phone number.
     * 
     * @return the client's phone number
     */
    public String getPhone() {
        return phone;
    }
    
    /**
     * Sets the client's phone number.
     * 
     * @param phone the new phone number for the client
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    /**
     * Returns the city where the client lives.
     * 
     * @return the client's city
     */
    public String getCity() {
        return city;
    }
    
    /**
     * Sets the city where the client lives.
     * 
     * @param city the new city for the client
     */
    public void setCity(String city) {
        this.city = city;
    }
    
    /**
     * Returns the client's address.
     * 
     * @return the client's address
     */
    public String getAddress() {
        return address;
    }
    
    /**
     * Sets the client's address.
     * 
     * @param address the new address for the client
     */
    public void setAddress(String address) {
        this.address = address;
    }
    
    /**
     * Returns a string representation of the client in the format "id - rut".
     * 
     * @return a string representation of the client
     */
    @Override
    public String toString() {
        return id + " - " + rut;
    }

}
