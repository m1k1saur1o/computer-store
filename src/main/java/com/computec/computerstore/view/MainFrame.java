package com.computec.computerstore.view;

import com.computec.computerstore.manager.StoreManager;
import java.awt.CardLayout;
import java.sql.SQLException;

/**
 * Main window of the store management system.
 * <p>
 * Allows switching between Clients, Equipments, Sales, and Reports panels using
 * a CardLayout.</p>
 */
public class MainFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainFrame.class.getName());
    private final StoreManager manager;
    private final ClientPanel clientPanel;
    private final EquipmentPanel equipmentPanel;
    private final SalePanel salePanel;
    private final ReportPanel reportPanel;

    /**
     * Creates the main application frame and initializes all panels.
     *
     * @param manager the StoreManager providing data access
     * @throws SQLException if data loading fails
     */
    public MainFrame(StoreManager manager) throws SQLException {
        initComponents();
        this.manager = manager;
        this.clientPanel = new ClientPanel(this.manager);
        this.equipmentPanel = new EquipmentPanel(this.manager);
        this.salePanel = new SalePanel(this.manager);
        this.reportPanel = new ReportPanel(this.manager);

        topBar.setFloatable(false);
        mainPanel.add(clientPanel, "CLIENTS");
        mainPanel.add(equipmentPanel, "EQUIPMENTS");
        mainPanel.add(salePanel, "SALES");
        mainPanel.add(reportPanel, "REPORTS");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        topBar = new javax.swing.JToolBar();
        clientBtn = new javax.swing.JButton();
        equipmentBtn = new javax.swing.JButton();
        salesBtn = new javax.swing.JButton();
        reportBtn = new javax.swing.JButton();
        mainPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        topBar.setRollover(true);

        clientBtn.setText("Clients Management");
        clientBtn.setFocusable(false);
        clientBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        clientBtn.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        clientBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clientBtnActionPerformed(evt);
            }
        });
        topBar.add(clientBtn);

        equipmentBtn.setText("Equipments Management");
        equipmentBtn.setFocusable(false);
        equipmentBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        equipmentBtn.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        equipmentBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                equipmentBtnActionPerformed(evt);
            }
        });
        topBar.add(equipmentBtn);

        salesBtn.setText("Sales Management");
        salesBtn.setFocusable(false);
        salesBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        salesBtn.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        salesBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesBtnActionPerformed(evt);
            }
        });
        topBar.add(salesBtn);

        reportBtn.setText("Sales Reports");
        reportBtn.setFocusable(false);
        reportBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        reportBtn.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        reportBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reportBtnActionPerformed(evt);
            }
        });
        topBar.add(reportBtn);

        mainPanel.setLayout(new java.awt.CardLayout());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(topBar, javax.swing.GroupLayout.DEFAULT_SIZE, 988, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(topBar, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 532, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    /** Shows the Clients panel. */
    private void clientBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clientBtnActionPerformed
        CardLayout layout = (CardLayout) mainPanel.getLayout();
        layout.show(mainPanel, "CLIENTS");
        clientPanel.refreshTable();
    }//GEN-LAST:event_clientBtnActionPerformed
    
    /** Shows the Equipments panel. */
    private void equipmentBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_equipmentBtnActionPerformed
        CardLayout layout = (CardLayout) mainPanel.getLayout();
        layout.show(mainPanel, "EQUIPMENTS");
        equipmentPanel.refreshTable();
    }//GEN-LAST:event_equipmentBtnActionPerformed
    
    /** Shows the Sales panel and refreshes it. */
    private void salesBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesBtnActionPerformed
        CardLayout layout = (CardLayout) mainPanel.getLayout();
        layout.show(mainPanel, "SALES");
        salePanel.refreshTable();
    }//GEN-LAST:event_salesBtnActionPerformed
    
    /** Shows the Reports panel. */
    private void reportBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reportBtnActionPerformed
        CardLayout layout = (CardLayout) mainPanel.getLayout();
        layout.show(mainPanel, "REPORTS");
    }//GEN-LAST:event_reportBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton clientBtn;
    private javax.swing.JButton equipmentBtn;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JButton reportBtn;
    private javax.swing.JButton salesBtn;
    private javax.swing.JToolBar topBar;
    // End of variables declaration//GEN-END:variables
}
