package com.computec.computerstore.service.cart;

import com.computec.computerstore.model.Client;
import com.computec.computerstore.model.Equipment;

/**
 * Represents a shopping cart that holds an {@link Equipment} item
 * and the {@link Client} associated with the purchase.
 */
public class Cart {

    private Equipment item;
    private Client client;
    
    /**
     * Returns the equipment item currently in the cart.
     *
     * @return the current equipment item, or {@code null} if none
     */
    public Equipment getItem() {
        return item;
    }
    
    /**
     * Returns the client associated with the cart.
     *
     * @return the client, or {@code null} if none is set
     */
    public Client getClient() {
        return client;
    }
    
    /**
     * Sets the equipment item for this cart.
     *
     * @param item the equipment item to set
     */
    public void setItem(Equipment item) {
        this.item = item;
    }
    
    /**
     * Removes the equipment item from the cart.
     * If no item is present, this method does nothing.
     */
    public void removeItem() {
        if (item != null) {
            this.item = null;
        }
    }
    
    /**
     * Adds both an equipment item and a client to the cart.
     *
     * @param item   the equipment item to add
     * @param client the client associated with the cart
     */
    public void addData(Equipment item, Client client) {
        this.item = item;
        this.client = client;
    }
    
    /**
     * Sets the client associated with this cart.
     *
     * @param client the client to associate
     */
    public void setClient(Client client) {
        this.client = client;
    }   
    
    /**
     * Checks if a client is associated with this cart.
     *
     * @return {@code true} if a client is set, {@code false} otherwise
     */
    public boolean hasClient() {
        return client == null;
    }
    
    /**
     * Checks if the cart currently has no equipment item.
     *
     * @return {@code true} if the cart is empty, {@code false} otherwise
     */
    public boolean isEmpty() {
        return item == null;
    }
}
