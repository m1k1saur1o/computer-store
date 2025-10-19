package com.computec.computerstore.view;

import com.computec.computerstore.manager.StoreManager;
import com.computec.computerstore.model.Client;
import java.awt.Frame;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

/**
 * Panel for managing clients. Displays a table of clients and provides an "Add
 * Client" button. Supports opening dialog to add, edit, or delete clients.
 */
public final class ClientPanel extends javax.swing.JPanel {

    private final StoreManager manager;
    private final ClientTableModel tableModel;

    /**
     * Constructs a ClientPanel with a given StoreManager.
     *
     * @param manager The StoreManager to interact with client data.
     */
    public ClientPanel(StoreManager manager) {
        initComponents();
        this.tableModel = new ClientTableModel();
        this.manager = manager;

        clientTable.setModel(tableModel);

        SwingUtilities.invokeLater(this::refreshTable);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        addBtn = new javax.swing.JButton();
        clientScrollPane = new javax.swing.JScrollPane();
        clientTable = new javax.swing.JTable();

        addBtn.setText("Add Client");
        addBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addBtnActionPerformed(evt);
            }
        });

        clientTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                clientTableMouseClicked(evt);
            }
        });
        clientScrollPane.setViewportView(clientTable);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(clientScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 976, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(addBtn)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(addBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(clientScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 491, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Handles the "Add Client" button action. Opens a ClientDialog for adding a
     * new client.
     */
    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBtnActionPerformed
        ClientDialog dialog = new ClientDialog(
                (Frame) SwingUtilities.getWindowAncestor(this),
                true,
                manager
        );
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
        refreshTable();
    }//GEN-LAST:event_addBtnActionPerformed

    /**
     * Handles clicks on the client table. Opens a ClientDialog to edit the
     * selected client.
     */
    private void clientTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientTableMouseClicked
        int row = clientTable.getSelectedRow();
        if (row >= 0) {
            Client client = tableModel.getClientByRow(row);

            if (client != null) {
                ClientDialog dialog = new ClientDialog(
                        (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(ClientPanel.this),
                        true,
                        manager,
                        client
                );
                dialog.setLocationRelativeTo(null);
                dialog.setVisible(true);
                refreshTable();
            }
        }

    }//GEN-LAST:event_clientTableMouseClicked

    /**
     * Refreshes the table data from the StoreManager.
     */
    public void refreshTable() {
        new SwingWorker<List<Client>, Void>() {

            @Override
            protected List<Client> doInBackground() throws Exception {
                return manager.getAllClients();
            }

            @Override
            protected void done() {
                try {
                    List<Client> clients = get(); 
                    tableModel.setClients(clients);
                } catch (InterruptedException | ExecutionException ex) {
                    JOptionPane.showMessageDialog(ClientPanel.this,
                            "Error loading client data: " + ex.getMessage(),
                            "Database Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addBtn;
    private javax.swing.JScrollPane clientScrollPane;
    private javax.swing.JTable clientTable;
    // End of variables declaration//GEN-END:variables
}
