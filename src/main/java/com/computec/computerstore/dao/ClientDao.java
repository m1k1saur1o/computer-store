package com.computec.computerstore.dao;

import com.computec.computerstore.database.DBConnection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.computec.computerstore.model.Client;

/**
 * Data Access Object (DAO) for Client.
 * Handles database operations for clients using stored procedures.
 */
public class ClientDao {
    
    /**
     * Creates a new client in the database.
     * @param c the client to create
     */
    public void create(Client c) {
        try (CallableStatement cs = DBConnection
                .get()
                .prepareCall("{CALL sp_client_create(?,?,?,?,?,?,?)}")) {
            cs.setString(1, c.getRut());
            cs.setString(2, c.getName());
            cs.setString(3, c.getLastName());
            cs.setString(4, c.getEmail());
            cs.setString(5, c.getPhone());
            cs.setString(6, c.getCity());
            cs.setString(7, c.getAddress());
            cs.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    /**
     * Reads a client by ID.
     * @param id the client's ID
     * @return the Client object or null if not found
     */
    public Client read(int id) {
        Client client = null;
        CallableStatement stmt = null;
        ResultSet rs = null;

        try {
            stmt = DBConnection.get().prepareCall("{CALL sp_client_read(?)}");
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if (rs.next()) {
                client = new Client(
                        id,
                        rs.getString("rut"),
                        rs.getString("name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("city"),
                        rs.getString("address"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return client;
    }
    
    /**
     * Reads a client by RUT.
     * @param rut the client's RUT
     * @return the Client object or null if not found
     */
    public Client getClientByRut(String rut) {
        Client client = null;
        CallableStatement stmt = null;
        ResultSet rs = null;

        try {
            stmt = DBConnection.get().prepareCall("{CALL sp_client_read_by_rut(?)}");
            stmt.setString(1, rut.toLowerCase());

            rs = stmt.executeQuery();

            if (rs.next()) {
                client = new Client(
                        rs.getInt("client_id"),
                        rs.getString("rut"),
                        rs.getString("name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("city"),
                        rs.getString("address"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return client;
    }
    
    /**
     * Retrieves all clients from the database.
     * @return list of clients
     */
    public List<Client> listClients() {
        List<Client> out = new ArrayList<>();
        try (CallableStatement cs = DBConnection
                .get()
                .prepareCall("{CALL get_all_clients()}")) {
            boolean hasResult = cs.execute();
            if (hasResult) {
                try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) {
                        out.add(new Client(
                                rs.getInt("client_id"),
                                rs.getString("rut"),
                                rs.getString("name"),
                                rs.getString("last_name"),
                                rs.getString("email"),
                                rs.getString("phone"),
                                rs.getString("city"),
                                rs.getString("address")));
                    }
                }
            }
            return out;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    /**
     * Updates an existing client in the database.
     * @param c the client to update
     */
    public void update(Client c) {
        CallableStatement cs = null;

        try {
            cs = DBConnection
                    .get()
                    .prepareCall("{CALL sp_client_update(?,?,?,?,?,?,?,?)}");

            cs.setInt(1, c.getId());
            cs.setString(2, c.getRut());
            cs.setString(3, c.getName());
            cs.setString(4, c.getLastName());
            cs.setString(5, c.getEmail());
            cs.setString(6, c.getPhone());
            cs.setString(7, c.getCity());
            cs.setString(8, c.getAddress());

            cs.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error updating client", e);
        } finally {
            try {
                if (cs != null) {
                    cs.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Deletes a client by ID.
     * @param clientId the ID of the client to delete
     */
    public void delete(int clientId) {
        CallableStatement cs = null;

        try {
            cs = DBConnection.get().prepareCall("{CALL sp_client_delete(?)}");
            cs.setInt(1, clientId);

            cs.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting client", e);
        } finally {
            try {
                if (cs != null) {
                    cs.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

}
