package com.computec.computerstore.controller;

import com.computec.computerstore.dao.ClientDao;
import java.util.List;
import com.computec.computerstore.model.Client;

/**
 * Controller class for managing Client operations.
 * Delegates CRUD operations to the ClientDao.
 */

public class ClientController {

    private final ClientDao dao = new ClientDao();

    /** 
     * Creates a new client. 
     * @param c the client to create
     */ 
    public void create(Client c) {
        dao.create(c);
    }
    
    /** 
     * Retrieves a client by ID. 
     * @param id the client's ID
     * @return the client with the given ID, or null if not found
     */    
    public Client read(int id) {
        return dao.read(id);
    }
    
    /** 
     * Retrieves a client by RUT (unique identifier). 
     * @param rut the client's RUT
     * @return the client with the given RUT, or null if not found
     */
    public Client readByRut(String rut) {
        return dao.getClientByRut(rut);
    }
    
    /** 
     * Updates an existing client. 
     * @param c the client to update
     */
    public void update(Client c) {
        dao.update(c);
    }
    
    /** 
     * Deletes a client by ID. 
     * @param id the ID of the client to delete
     */
    public void delete(int id) {
        dao.delete(id);
    }
    
    /** 
     * Retrieves all clients. 
     * @return a list of all clients
     */
    public List<Client> listClients() {
        return dao.listClients();
    }
}
