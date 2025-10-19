package com.computec.computerstore.view;

import com.computec.computerstore.model.Client;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 * Table model for displaying clients in a JTable.
 * Maintains a LinkedHashMap of clients keyed by their RUT to preserve order.
 */
public class ClientTableModel extends AbstractTableModel {

    private final String[] columnNames = {
        "RUT", "Name", "Last Name", "Email", "Phone", "City", "Address"
    };

    private LinkedHashMap<String, Client> clientsMap = new LinkedHashMap<>();
    
    /**
     * Sets the clients to display in the table.
     * Replaces any previous data and notifies the table that the data changed.
     *
     * @param clientList List of clients to display
     */
    public void setClients(List<Client> clientList) {
        LinkedHashMap<String, Client> map = new LinkedHashMap<>();
        for (Client c : clientList) {
            map.put(c.getRut(), c);
        }
        this.clientsMap = map;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return clientsMap.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        List<Client> clients = new ArrayList<>(clientsMap.values());
        Client client = clients.get(rowIndex);

        return switch (columnIndex) {
            case 0 ->
                client.getRut();
            case 1 ->
                client.getName();
            case 2 ->
                client.getLastName();
            case 3 ->
                client.getEmail();
            case 4 ->
                client.getPhone();
            case 5 ->
                client.getCity();
            case 6 ->
                client.getAddress();
            default ->
                null;
        };
    }
    
    /**
     * Retrieves the Client object for a given row index.
     *
     * @param rowIndex The row index
     * @return The Client at the specified row
     */
    public Client getClientByRow(int rowIndex) {
        String rut = (String) getValueAt(rowIndex, 0);
        return clientsMap.get(rut);
    }
}
