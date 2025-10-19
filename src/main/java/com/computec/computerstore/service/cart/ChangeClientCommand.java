package com.computec.computerstore.service.cart;

import com.computec.computerstore.model.Client;

/**
 * Command to change the client associated with a {@link Cart}.
 * Implements the {@link Command} interface to support undo/redo.
 */
public class ChangeClientCommand implements Command {

    private final Cart cart;
    private final Client newClient;
    private Client previousClient;
    
    /**
     * Creates a new ChangeClientCommand.
     *
     * @param cart      the cart whose client will be changed
     * @param newClient the new client to set in the cart
     */
    public ChangeClientCommand(Cart cart, Client newClient) {
        this.cart = cart;
        this.newClient = newClient;
    }
    
    /**
     * Executes the command by replacing the cart's current client
     * with the new client. Stores the previous client for undo.
     */
    @Override
    public void execute() {
        previousClient = cart.getClient();
        cart.setClient(newClient);
    }
    
    /**
     * Undoes the command by restoring the cart's previous client.
     */
    @Override
    public void undo() {
        cart.setClient(previousClient);
    }
}
