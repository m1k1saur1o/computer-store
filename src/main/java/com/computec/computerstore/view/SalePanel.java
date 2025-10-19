package com.computec.computerstore.view;

import com.computec.computerstore.manager.StoreManager;
import com.computec.computerstore.model.Sale;
import java.awt.Frame;
import java.sql.SQLException;
import java.util.List;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

/**
 * Panel displaying all sales in a table with the option to add or edit entries.
 * Uses {@link StoreManager} to retrieve and manage sales data.
 */
public class SalePanel extends javax.swing.JPanel {

    private final StoreManager manager;
    private SaleTableModel tableModel = null;
    
    /**
     * Creates a new SalePanel and loads existing sales.
     *
     * @param manager the store manager handling data access
     * @throws SQLException if data retrieval fails
     */
    public SalePanel(StoreManager manager) throws SQLException {
        initComponents();
        this.manager = manager;
        this.tableModel = new SaleTableModel();

        salesTable.setModel(tableModel);
        SwingUtilities.invokeLater(this::refreshTable);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        addBtn = new javax.swing.JButton();
        salesScrollPanel = new javax.swing.JScrollPane();
        salesTable = new javax.swing.JTable();

        addBtn.setText("Add Sale");
        addBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addBtnActionPerformed(evt);
            }
        });

        salesTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                salesTableMouseClicked(evt);
            }
        });
        salesScrollPanel.setViewportView(salesTable);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(salesScrollPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 976, Short.MAX_VALUE)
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(salesScrollPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 485, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents
    
    /**
     * Opens the add-sale dialog and refreshes the table after completion.
     */
    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBtnActionPerformed
        SaleDialog dialog = new SaleDialog(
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
     * Opens the selected sale for editing and refreshes the table after completion.
     */
    private void salesTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salesTableMouseClicked
        int row = salesTable.getSelectedRow();
        if (row >= 0) {
            Sale sale = tableModel.getSaleAt(row);

            if (sale != null) {
                SaleDialog dialog = new SaleDialog(
                        (Frame) SwingUtilities.getWindowAncestor(this),
                        true,
                        manager,
                        sale
                );
                dialog.setLocationRelativeTo(null);
                dialog.setVisible(true);
                refreshTable();
            }
        }
    }//GEN-LAST:event_salesTableMouseClicked
    
    /**
     * Reloads sales data into the table.
     *
     * @throws SQLException if data retrieval fails
     */
    public void refreshTable() {
        new SwingWorker<List<Sale>, Void>() {
            @Override
            protected List<Sale> doInBackground() throws Exception {
                return manager.getAllSales();
            }

            @Override
            protected void done() {
                try {
                    tableModel.setSales(get());
                } catch (Exception ex) {
                    System.getLogger(SalePanel.class.getName())
                          .log(System.Logger.Level.ERROR, "Error refreshing sales table", ex);
                }
            }
        }.execute();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addBtn;
    private javax.swing.JScrollPane salesScrollPanel;
    private javax.swing.JTable salesTable;
    // End of variables declaration//GEN-END:variables
}
