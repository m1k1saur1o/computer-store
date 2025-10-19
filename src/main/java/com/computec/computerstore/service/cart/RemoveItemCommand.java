package com.computec.computerstore.service.cart;

import com.computec.computerstore.model.Client;
import com.computec.computerstore.model.Equipment;

/**
 * Command to remove the item and associated client from a {@link Cart}.
 * Implements the {@link Command} interface to support undo/redo.
 */
public class RemoveItemCommand implements Command {
    private final Cart cart;
    private Equipment removedItem;
    private Client removedClient;
    
    /**
     * Creates a new RemoveItemCommand for the given cart.
     *
     * @param cart the cart from which the item will be removed
     */
    public RemoveItemCommand(Cart cart) {
        this.cart = cart;
    }
    
    /**
     * Executes the command by removing the item from the cart.
     * Stores the removed item and client to support undo.
     */
    @Override
    public void execute() {
        removedItem = cart.getItem();
        removedClient = cart.getClient();
        cart.removeItem();
    }
    
    /**
     * Undoes the command by restoring the previously removed item and client.
     */
    @Override
    public void undo() {
        if (removedItem != null && removedClient != null) {
            cart.addData(removedItem, removedClient);
        }
    }
}
