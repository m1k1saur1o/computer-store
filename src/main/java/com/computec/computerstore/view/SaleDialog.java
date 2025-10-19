package com.computec.computerstore.view;

import com.computec.computerstore.manager.StoreManager;
import com.computec.computerstore.model.Client;
import com.computec.computerstore.model.DiscountEnum;
import com.computec.computerstore.model.Equipment;
import com.computec.computerstore.model.Sale;
import com.computec.computerstore.service.cart.AddItemCommand;
import com.computec.computerstore.service.cart.Cart;
import com.computec.computerstore.service.cart.ChangeClientCommand;
import com.computec.computerstore.service.discount.BaseDiscount;
import com.computec.computerstore.service.discount.Discount;
import com.computec.computerstore.service.discount.FlatDiscount;
import com.computec.computerstore.service.discount.PercentageDiscount;
import com.computec.computerstore.util.validator.ClientValidator;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;

/**
 * Dialog for managing sales operations, including creating, editing, and deleting sales.
 * Allows selecting clients, equipment, and applying discounts.
 */
public class SaleDialog extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SaleDialog.class.getName());
    private final StoreManager manager;
    private final Cart cart = new Cart();
    private final Map<Integer, Equipment> allEquipment;
    private Boolean isInitializing = true;
    private final Sale sale;
    
    /**
     * Creates a dialog for adding a new sale.
     *
     * @param parent the parent frame
     * @param modal  whether the dialog is modal
     * @param manager the store manager instance used for data operations
     */
    public SaleDialog(java.awt.Frame parent, boolean modal, StoreManager manager) {
        super(parent, modal);
        initComponents();
        this.manager = manager;
        this.allEquipment = new HashMap<>();
        this.sale = null;

        loadData();

        noDiscountRadio.setSelected(true);
        amountTF.setText("");
        amountTF.setEnabled(false);
        productCB.setSelectedItem(null);
        deleteBtn.setVisible(false);
        editBtn.setVisible(false);
        isInitializing = false;
    }
    
    /**
     * Creates a dialog for editing or deleting an existing sale.
     *
     * @param parent the parent frame
     * @param modal  whether the dialog is modal
     * @param manager the store manager instance used for data operations
     * @param sale the sale to edit or delete
     */
    public SaleDialog(java.awt.Frame parent, boolean modal, StoreManager manager, Sale sale) {
        super(parent, modal);
        initComponents();
        this.manager = manager;
        this.allEquipment = new HashMap<>();
        this.sale = sale;

        loadData();

        Client client = manager.getClient(sale.getClientId());

        productCB.setSelectedItem(allEquipment.get(sale.getProductId()));
        addBtn.setVisible(false);
        isInitializing = false;
        switch (sale.getDiscountType()) {
            case NONE -> {
                noDiscountRadio.setSelected(true);
                amountTF.setEnabled(false);
                amountTF.setText("");
            }
            case FLAT -> {
                flatDiscountRadio.setSelected(true);
                amountTF.setEnabled(true);
            }
            case PERCENTAGE -> {
                percentageDiscountRadio.setSelected(true);
                amountTF.setEnabled(true);
            }
            default ->
                throw new AssertionError("Unknown discount type: " + sale.getDiscountType());
        }
        amountTF.setText(sale.getDiscountAmount().toString());
        filterTF.setText(client.getRut());
        searchBtn.doClick();
        AddItemCommand addCommand = new AddItemCommand(cart, allEquipment.get(sale.getProductId()));
        addCommand.execute();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        discountButtonGroup = new javax.swing.ButtonGroup();
        mainPanel = new javax.swing.JPanel();
        addBtn = new javax.swing.JButton();
        editBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        filterLabel = new javax.swing.JLabel();
        filterTF = new javax.swing.JTextField();
        equipmentLabel = new javax.swing.JLabel();
        productCB = new javax.swing.JComboBox<>();
        searchBtn = new javax.swing.JButton();
        clientLabel = new javax.swing.JLabel();
        clientInfoLabel = new javax.swing.JLabel();
        noDiscountRadio = new javax.swing.JRadioButton();
        flatDiscountRadio = new javax.swing.JRadioButton();
        percentageDiscountRadio = new javax.swing.JRadioButton();
        discountLabel = new javax.swing.JLabel();
        amountLabel = new javax.swing.JLabel();
        amountTF = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        addBtn.setText("Add");
        addBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addBtnActionPerformed(evt);
            }
        });

        editBtn.setText("Edit");
        editBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editBtnActionPerformed(evt);
            }
        });

        deleteBtn.setText("Delete");
        deleteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBtnActionPerformed(evt);
            }
        });

        filterLabel.setText("Find By Rut");

        equipmentLabel.setText("Equipment");

        productCB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productCBActionPerformed(evt);
            }
        });

        searchBtn.setText("Search");
        searchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchBtnActionPerformed(evt);
            }
        });

        clientLabel.setText("Client:");

        discountButtonGroup.add(noDiscountRadio);
        noDiscountRadio.setText("None");
        noDiscountRadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                noDiscountRadioActionPerformed(evt);
            }
        });

        discountButtonGroup.add(flatDiscountRadio);
        flatDiscountRadio.setText("Flat");
        flatDiscountRadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                flatDiscountRadioActionPerformed(evt);
            }
        });

        discountButtonGroup.add(percentageDiscountRadio);
        percentageDiscountRadio.setText("Percentage");
        percentageDiscountRadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                percentageDiscountRadioActionPerformed(evt);
            }
        });

        discountLabel.setText("Discount");

        amountLabel.setText("Amount");

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(mainPanelLayout.createSequentialGroup()
                                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(filterLabel)
                                    .addComponent(clientLabel))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(clientInfoLabel)
                                    .addGroup(mainPanelLayout.createSequentialGroup()
                                        .addComponent(filterTF, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(searchBtn)
                                        .addGap(0, 0, Short.MAX_VALUE))))
                            .addGroup(mainPanelLayout.createSequentialGroup()
                                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(equipmentLabel)
                                    .addComponent(discountLabel))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(productCB, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(mainPanelLayout.createSequentialGroup()
                                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(flatDiscountRadio)
                                            .addComponent(percentageDiscountRadio)
                                            .addGroup(mainPanelLayout.createSequentialGroup()
                                                .addComponent(noDiscountRadio)
                                                .addGap(98, 98, 98)
                                                .addComponent(amountLabel)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(amountTF, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGap(0, 124, Short.MAX_VALUE)))))
                        .addGap(78, 78, 78))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(deleteBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(editBtn)
                        .addGap(13, 13, 13)))
                .addComponent(addBtn)
                .addGap(23, 23, 23))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(filterLabel)
                    .addComponent(filterTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(searchBtn))
                .addGap(18, 18, 18)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(clientLabel)
                    .addComponent(clientInfoLabel))
                .addGap(37, 37, 37)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(equipmentLabel)
                    .addComponent(productCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(79, 79, 79)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(noDiscountRadio)
                    .addComponent(discountLabel)
                    .addComponent(amountLabel)
                    .addComponent(amountTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(flatDiscountRadio)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(percentageDiscountRadio)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addBtn)
                    .addComponent(editBtn)
                    .addComponent(deleteBtn))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    /**
     * Searches for a client by RUT and updates the cart with the found client.
     *
     * @param evt the action event triggered by the Search button
     */
    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        String rut = filterTF.getText().trim();

        if (!ClientValidator.validateRut(rut)) {
            JOptionPane.showMessageDialog(this, "Invalid RUT format. Example: 11111111-1", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Client client = manager.getClientByRut(rut);
        if (client == null) {
            JOptionPane.showMessageDialog(this, "No client found with RUT: " + rut);
            clientInfoLabel.setText("");
        } else {
            clientInfoLabel.setText(client.getName() + " " + client.getLastName());

            ChangeClientCommand changeClientCmd = new ChangeClientCommand(cart, client);
            changeClientCmd.execute();
        }
    }//GEN-LAST:event_searchBtnActionPerformed
    
    /**
     * Handles product selection and updates the cart accordingly.
     *
     * @param evt the action event triggered by the product combo box
     */
    private void productCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productCBActionPerformed
        if (isInitializing) {
            return;
        }
        Equipment selectedEquipment = (Equipment) productCB.getSelectedItem();

        if (selectedEquipment != null) {

            AddItemCommand addCommand = new AddItemCommand(cart, selectedEquipment);
            addCommand.execute();

            if (addCommand.getPreviousItem() != null) {
                JOptionPane.showMessageDialog(this,
                        "Added to cart: " + selectedEquipment.getBrand() + " " + selectedEquipment.getModel()
                        + "\nRemoved: " + addCommand.getPreviousItem().getBrand() + " " + addCommand.getPreviousItem().getModel()
                );
            } else {
                JOptionPane.showMessageDialog(this,
                        "Added to cart: " + selectedEquipment.getBrand() + " " + selectedEquipment.getModel());
            }

        }
    }//GEN-LAST:event_productCBActionPerformed
    
    /** Disables discount input when no discount is selected. */
    private void noDiscountRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_noDiscountRadioActionPerformed
        amountTF.setText("");
        amountTF.setEnabled(false);
    }//GEN-LAST:event_noDiscountRadioActionPerformed
    
    /** Enables discount input for flat discount selection. */
    private void flatDiscountRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_flatDiscountRadioActionPerformed
        amountTF.setEnabled(true);
    }//GEN-LAST:event_flatDiscountRadioActionPerformed
    
    /** Enables discount input for percentage discount selection. */
    private void percentageDiscountRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_percentageDiscountRadioActionPerformed
        amountTF.setEnabled(true);
    }//GEN-LAST:event_percentageDiscountRadioActionPerformed
    
    /**
     * Adds a new sale to the system after validation and discount calculation.
     *
     * @param evt the action event triggered by the Add button
     */
    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBtnActionPerformed
        if (cart.getClient() == null) {
            JOptionPane.showMessageDialog(this, "Please select a client first.");
            return;
        }

        if (cart.getItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select an equipment.");
            return;
        }

        DiscountEnum discountType = DiscountEnum.NONE;
        BigDecimal discountValue = BigDecimal.ZERO;

        if (flatDiscountRadio.isSelected() || percentageDiscountRadio.isSelected()) {
            String text = amountTF.getText().trim();
            if (text.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a discount value.");
                return;
            }

            try {
                discountValue = new BigDecimal(text);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Discount value must be a valid number.");
                return;
            }
            
            if (discountValue.compareTo(BigDecimal.ZERO) <= 0) {
                JOptionPane.showMessageDialog(this, "The discount must be greater than zero.");
                return;
            }

            if (percentageDiscountRadio.isSelected()) {
                discountType = DiscountEnum.PERCENTAGE;
                if (discountValue.compareTo(new BigDecimal("100")) >= 0) {
                    JOptionPane.showMessageDialog(this, "Percentage discount cannot be 100% or more.");
                    return;
                }
            } else if (flatDiscountRadio.isSelected()) {
                discountType = DiscountEnum.FLAT;
                if (discountValue.compareTo(cart.getItem().getPrice()) > 0) {
                    JOptionPane.showMessageDialog(this, "Flat discount cannot be higher than the item price.");
                    return;
                }
            }
        }

        BigDecimal basePrice = cart.getItem().getPrice();
        BigDecimal finalPrice = calculateDiscountedPrice(basePrice);

        Sale sale = new Sale(
                cart.getClient().getId(),
                cart.getItem().getEquipId(),
                finalPrice,
                discountType,
                discountValue
        );

        try {
            manager.addSale(sale);
            JOptionPane.showMessageDialog(this,
                    "Sale added!\nClient: " + cart.getClient().getName()
                    + "\nEquipment: " + cart.getItem().getBrand() + " " + cart.getItem().getModel()
                    + "\nFinal Price: " + finalPrice
                    + "\nDiscount: " + discountType + " " + discountValue
            );
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving sale: " + ex.getMessage());
            ex.printStackTrace();
        }

    }//GEN-LAST:event_addBtnActionPerformed
    
    /**
     * Deletes the current sale after user confirmation.
     *
     * @param evt the action event triggered by the Delete button
     */
    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        if (sale != null) {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this sale?");
            if (confirm == JOptionPane.YES_OPTION) {
                manager.deleteSale(sale.getId());
                JOptionPane.showMessageDialog(this, "Sale deleted successfully!");
                this.dispose();
            }
        }
    }//GEN-LAST:event_deleteBtnActionPerformed
    
    /**
     * Updates an existing sale after validating fields and recalculating the discount.
     *
     * @param evt the action event triggered by the Edit button
     */
    private void editBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editBtnActionPerformed
        if (cart.getClient() == null) {
            JOptionPane.showMessageDialog(this, "Please select a client first.");
            return;
        }

        if (cart.getItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select an equipment.");
            return;
        }

        DiscountEnum discountType = DiscountEnum.NONE;
        BigDecimal discountValue = BigDecimal.ZERO;

        if (flatDiscountRadio.isSelected() || percentageDiscountRadio.isSelected()) {
            String text = amountTF.getText().trim();
            if (text.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a discount value.");
                return;
            }

            try {
                discountValue = new BigDecimal(text);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Discount value must be a valid number.");
                return;
            }

            if (discountValue.compareTo(BigDecimal.ZERO) <= 0) {
                JOptionPane.showMessageDialog(this, "The discount must be greater than zero.");
                return;
            }

            if (percentageDiscountRadio.isSelected()) {
                discountType = DiscountEnum.PERCENTAGE;
                if (discountValue.compareTo(new BigDecimal("100")) >= 0) {
                    JOptionPane.showMessageDialog(this, "Percentage discount cannot be 100% or more.");
                    return;
                }
            } else if (flatDiscountRadio.isSelected()) {
                discountType = DiscountEnum.FLAT;
                if (discountValue.compareTo(cart.getItem().getPrice()) > 0) {
                    JOptionPane.showMessageDialog(this, "Flat discount cannot be higher than the item price.");
                    return;
                }
            }
        }

        BigDecimal basePrice = cart.getItem().getPrice();
        BigDecimal finalPrice = calculateDiscountedPrice(basePrice);

        Sale sale = new Sale(
                this.sale.getId(),
                cart.getClient().getId(),
                cart.getItem().getEquipId(),
                this.sale.getSaleDate(),
                finalPrice,
                discountType,
                discountValue
        );

        try {
            manager.updateSale(sale);
            JOptionPane.showMessageDialog(this,
                    "Sale added!\nClient: " + cart.getClient().getName()
                    + "\nEquipment: " + cart.getItem().getBrand() + " " + cart.getItem().getModel()
                    + "\nFinal Price: " + finalPrice
                    + "\nDiscount: " + discountType + " " + discountValue
            );
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving sale: " + ex.getMessage());
            ex.printStackTrace();
        }
    }//GEN-LAST:event_editBtnActionPerformed
    
    /**
     * Calculates the final price after applying the selected discount.
     *
     * @param basePrice the original price before discount
     * @return the final price after applying discount
     */
    private BigDecimal calculateDiscountedPrice(BigDecimal basePrice) {
        Discount discount = new BaseDiscount();
        BigDecimal value = BigDecimal.ZERO;

        if (!amountTF.getText().trim().isEmpty()) {
            value = new BigDecimal(amountTF.getText().trim());
        }

        if (flatDiscountRadio.isSelected()) {
            discount = new FlatDiscount(discount, value);
        } else if (percentageDiscountRadio.isSelected()) {
            discount = new PercentageDiscount(discount, value);
        }

        return discount.apply(basePrice);
    }
    
    /** Loads all available equipment into the combo box. */
    private void loadData() {
        List<Equipment> products = manager.getAllEquipment();
        for (Equipment e : products) {
            allEquipment.put(e.getEquipId(), e);
            productCB.addItem(e);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addBtn;
    private javax.swing.JLabel amountLabel;
    private javax.swing.JTextField amountTF;
    private javax.swing.JLabel clientInfoLabel;
    private javax.swing.JLabel clientLabel;
    private javax.swing.JButton deleteBtn;
    private javax.swing.ButtonGroup discountButtonGroup;
    private javax.swing.JLabel discountLabel;
    private javax.swing.JButton editBtn;
    private javax.swing.JLabel equipmentLabel;
    private javax.swing.JLabel filterLabel;
    private javax.swing.JTextField filterTF;
    private javax.swing.JRadioButton flatDiscountRadio;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JRadioButton noDiscountRadio;
    private javax.swing.JRadioButton percentageDiscountRadio;
    private javax.swing.JComboBox<Equipment> productCB;
    private javax.swing.JButton searchBtn;
    // End of variables declaration//GEN-END:variables
}
