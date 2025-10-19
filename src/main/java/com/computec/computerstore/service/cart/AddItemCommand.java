package com.computec.computerstore.service.cart;

import com.computec.computerstore.model.Equipment;

/**
 * A command that adds an {@link Equipment} item to a {@link Cart}.
 * Supports undoing the action by restoring the previous item.
 */
public class AddItemCommand implements Command {

    private final Cart cart;
    private final Equipment item;
    private Equipment previousItem;
    
    /**
     * Constructs an {@code AddItemCommand} with the specified cart and item.
     *
     * @param cart the cart to which the item will be added
     * @param newItem the new equipment item to add
     */
    public AddItemCommand(Cart cart, Equipment newItem) {
        this.cart = cart;
        this.item = newItem;
        this.previousItem = cart.getItem();
    }
    
    /**
     * Returns the equipment item that was in the cart before this command executed.
     *
     * @return the previous equipment item
     */
    public Equipment getPreviousItem() {
        return this.previousItem;
    }
    
    /**
     * Executes the command by setting the new equipment item in the cart.
     */
    @Override
    public void execute() {
        cart.setItem(item);
    }
    
    /**
     * Undoes the command by restoring the previous equipment item in the cart.
     */
    @Override
    public void undo() {
        cart.setItem(previousItem);
    }
}
