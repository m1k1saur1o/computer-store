package com.computec.computerstore.view;

import com.computec.computerstore.manager.StoreManager;
import com.computec.computerstore.model.Equipment;
import java.awt.Frame;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

/**
 * A JPanel that displays a table of all equipment and provides options to add
 * or edit equipment.
 * <p>
 * This panel uses an {@link EquipmentTableModel} to manage the JTable data and
 * interacts with a {@link StoreManager} to fetch and update equipment.
 */
public class EquipmentPanel extends javax.swing.JPanel {

    private final StoreManager manager;
    private final EquipmentTableModel tableModel;

    /**
     * Constructs an EquipmentPanel with the given StoreManager.
     *
     * @param manager the StoreManager instance used to manage equipment data
     */
    public EquipmentPanel(StoreManager manager) {
        initComponents();
        this.tableModel = new EquipmentTableModel();
        this.manager = manager;

        equipmentTable.setModel(tableModel);

        SwingUtilities.invokeLater(this::refreshTable);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        addBtn = new javax.swing.JButton();
        equipmentScrollPanel = new javax.swing.JScrollPane();
        equipmentTable = new javax.swing.JTable();

        addBtn.setText("Add Equipment");
        addBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addBtnActionPerformed(evt);
            }
        });

        equipmentTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                equipmentTableMouseClicked(evt);
            }
        });
        equipmentScrollPanel.setViewportView(equipmentTable);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(equipmentScrollPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 986, Short.MAX_VALUE)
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
                .addComponent(equipmentScrollPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 491, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Opens an {@link EquipmentDialog} to add a new equipment entry. Refreshes
     * the table after the dialog is closed.
     *
     * @param evt the ActionEvent triggered by clicking the "Add Equipment"
     * button
     */
    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBtnActionPerformed
        EquipmentDialog dialog = new EquipmentDialog(
                (Frame) SwingUtilities.getWindowAncestor(this),
                true,
                manager
        );
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
        refreshTable();
    }//GEN-LAST:event_addBtnActionPerformed

    /**
     * Opens an {@link EquipmentDialog} to edit the selected equipment entry
     * from the table. Refreshes the table after the dialog is closed.
     *
     * @param evt the MouseEvent triggered by clicking a row in the equipment
     * table
     */
    private void equipmentTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_equipmentTableMouseClicked
        int row = equipmentTable.getSelectedRow();
        if (row >= 0) {
            Equipment equipment = tableModel.getEquipmentAt(row);
            if (equipment != null) {
                EquipmentDialog dialog = new EquipmentDialog(
                        (Frame) SwingUtilities.getWindowAncestor(this),
                        true,
                        manager,
                        equipment
                );
                dialog.setLocationRelativeTo(null);
                dialog.setVisible(true);
                refreshTable();
            }
        }
    }//GEN-LAST:event_equipmentTableMouseClicked

    /**
     * Refreshes the table data by fetching all equipment from the
     * {@link StoreManager}.
     */
    public void refreshTable() {
        equipmentTable.setEnabled(false);

        SwingWorker<List<Equipment>, Void> worker;
        worker = new SwingWorker<>() {
            @Override
            protected List<Equipment> doInBackground() throws Exception {
                return manager.getAllEquipment();
            }

            @Override
            protected void done() {
                try {
                    List<Equipment> list = get();
                    tableModel.setEquipment(list);
                } catch (InterruptedException | ExecutionException ex) {
                    JOptionPane.showMessageDialog(EquipmentPanel.this,
                            "Error loading equipment data: " + ex.getMessage(),
                            "Database Error", JOptionPane.ERROR_MESSAGE);
                } finally {
                    equipmentTable.setEnabled(true);
                }
            }
        };

        worker.execute();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addBtn;
    private javax.swing.JScrollPane equipmentScrollPanel;
    private javax.swing.JTable equipmentTable;
    // End of variables declaration//GEN-END:variables
}
