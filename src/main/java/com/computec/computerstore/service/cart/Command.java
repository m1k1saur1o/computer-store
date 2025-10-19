package com.computec.computerstore.service.cart;

/**
 * Defines the contract for a command that can be executed and undone.
 * Commonly used in the Command design pattern to encapsulate actions as objects.
 */
public interface Command {
    /**
     * Executes the command’s action.
     */
    void execute();
    /**
     * Reverts the effects of a previously executed command.
     */
    void undo();
}
