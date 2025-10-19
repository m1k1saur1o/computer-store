package com.computec.computerstore.view;

import com.computec.computerstore.manager.StoreManager;
import com.computec.computerstore.model.Desktop;
import com.computec.computerstore.model.Equipment;
import com.computec.computerstore.model.EquipmentEnum;
import static com.computec.computerstore.model.EquipmentEnum.DESKTOP;
import static com.computec.computerstore.model.EquipmentEnum.LAPTOP;
import com.computec.computerstore.model.Laptop;
import com.computec.computerstore.util.validator.DesktopValidator;
import com.computec.computerstore.util.validator.LaptopValidator;
import java.awt.CardLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

/**
 * A dialog for adding, editing, or deleting equipment in the store.
 * <p>
 * This dialog supports two types of equipment: {@link Desktop} and
 * {@link Laptop}. The type of equipment is selected via a combo box, and the
 * corresponding input panel ({@link DesktopPanel} or {@link LaptopPanel}) is
 * displayed.
 * </p>
 * <p>
 * The dialog can operate in two modes:
 * <ul>
 * <li>Add mode: a new equipment is created and added to the
 * {@link StoreManager}.</li>
 * <li>Edit/Delete mode: an existing equipment object is modified or
 * deleted.</li>
 * </ul>
 * </p>
 */
public class EquipmentDialog extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EquipmentDialog.class.getName());
    private final DesktopPanel desktopPanel;
    private final LaptopPanel laptopPanel;
    private final StoreManager manager;
    private final Equipment equipment;

    /**
     * Constructs a new EquipmentDialog for adding new equipment.
     *
     * @param parent the parent frame of this dialog
     * @param modal whether the dialog is modal
     * @param manager the StoreManager responsible for handling equipment
     * operations
     */
    public EquipmentDialog(java.awt.Frame parent, boolean modal, StoreManager manager) {
        super(parent, modal);
        initComponents();
        this.equipment = null;
        this.manager = manager;
        this.desktopPanel = new DesktopPanel();
        this.laptopPanel = new LaptopPanel();
        topBar.setFloatable(false);
        mainPanel.add(desktopPanel, "DESKTOP");
        mainPanel.add(laptopPanel, "LAPTOP");
        equipmentCB.setModel(new DefaultComboBoxModel<>(EquipmentEnum.values()));
        equipmentCB.setSelectedItem(EquipmentEnum.DESKTOP);

        deleteBtn.setVisible(false);
        editBtn.setVisible(false);

    }

    /**
     * Constructs a new EquipmentDialog for editing or deleting existing
     * equipment.
     *
     * @param parent the parent frame of this dialog
     * @param modal whether the dialog is modal
     * @param manager the StoreManager responsible for handling equipment
     * operations
     * @param equipment the existing equipment to be edited or deleted
     * @throws IllegalArgumentException if the equipment type is unknown
     */
    public EquipmentDialog(java.awt.Frame parent, boolean modal, StoreManager manager, Equipment equipment) {
        super(parent, modal);
        initComponents();
        this.equipment = equipment;
        this.manager = manager;
        this.desktopPanel = new DesktopPanel();
        this.laptopPanel = new LaptopPanel();
        topBar.setFloatable(false);
        mainPanel.add(desktopPanel, "DESKTOP");
        mainPanel.add(laptopPanel, "LAPTOP");
        equipmentCB.setModel(new DefaultComboBoxModel<>(EquipmentEnum.values()));

        topBar.setVisible(false);
        addBtn.setVisible(false);

        if (equipment instanceof Desktop desktop) {
            equipmentCB.setSelectedItem(EquipmentEnum.DESKTOP);
            desktopPanel.populateFields(desktop);
            equipmentCB.setSelectedItem(EquipmentEnum.DESKTOP);
        } else if (equipment instanceof Laptop laptop) {
            equipmentCB.setSelectedItem(EquipmentEnum.LAPTOP);
            laptopPanel.populateFields(laptop);
            equipmentCB.setSelectedItem(EquipmentEnum.LAPTOP);
        } else {
            throw new IllegalArgumentException("Unknown equipment type");
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        topBar = new javax.swing.JToolBar();
        jLabel1 = new javax.swing.JLabel();
        equipmentCB = new javax.swing.JComboBox<>();
        addBtn = new javax.swing.JButton();
        editBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(900, 396));

        mainPanel.setLayout(new java.awt.CardLayout());

        topBar.setRollover(true);

        jLabel1.setText("Equipment Type    ");
        topBar.add(jLabel1);

        equipmentCB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                equipmentCBActionPerformed(evt);
            }
        });
        topBar.add(equipmentCB);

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(topBar, javax.swing.GroupLayout.DEFAULT_SIZE, 811, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(deleteBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(editBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(addBtn)
                        .addGap(12, 12, 12)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(topBar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 310, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addBtn)
                    .addComponent(editBtn)
                    .addComponent(deleteBtn))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Handles the action when the equipment type combo box selection changes.
     * <p>
     * Updates the visible panel in the CardLayout based on the selected type.
     * </p>
     *
     * @param evt the event triggered by changing the combo box selection
     */
    private void equipmentCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_equipmentCBActionPerformed
        EquipmentEnum selected = (EquipmentEnum) equipmentCB.getSelectedItem();
        CardLayout layout = (CardLayout) mainPanel.getLayout();

        switch (selected) {
            case DESKTOP -> {
                layout.show(mainPanel, "DESKTOP");
            }
            case LAPTOP -> {
                layout.show(mainPanel, "LAPTOP");
            }
            default ->
                throw new AssertionError("Unknown equipment type");
        }
    }//GEN-LAST:event_equipmentCBActionPerformed

    /**
     * Validates and adds a new Desktop equipment based on user input from the
     * DesktopPanel.
     * <p>
     * Performs the following validations before adding:
     * <ul>
     * <li>All text fields are non-empty.</li>
     * <li>Storage, RAM, PSU Watts, Stock quantity are positive integers.</li>
     * <li>Price is a positive number and fits within a 10,2 decimal
     * format.</li>
     * </ul>
     * If validation passes, the Desktop is added to the {@link StoreManager}.
     * Shows appropriate error messages for validation failures or exceptions.
     */
    private void handleAddDesktop() {
        Desktop d = desktopPanel.getDesktopFromFields();

        if (!DesktopValidator.validateNotEmpty(d.getBrand())
                || !DesktopValidator.validateNotEmpty(d.getModel())
                || !DesktopValidator.validateNotEmpty(d.getDescription())
                || !DesktopValidator.validateNotEmpty(d.getCpu())
                || !DesktopValidator.validateNotEmpty(d.getMotherboardForm())) {
            JOptionPane.showMessageDialog(this, "All text fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!DesktopValidator.validatePositiveInt(d.getStorageMb())) {
            JOptionPane.showMessageDialog(this, "Storage must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!DesktopValidator.validatePositiveInt(d.getRamGb())) {
            JOptionPane.showMessageDialog(this, "RAM must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!DesktopValidator.validatePositiveBigDecimal(d.getPrice())) {
            JOptionPane.showMessageDialog(this, "Price must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!DesktopValidator.validatePositiveInt(d.getStockQuantity())) {
            JOptionPane.showMessageDialog(this, "Stock must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!DesktopValidator.validatePositiveInt(d.getPsuWatts())) {
            JOptionPane.showMessageDialog(this, "PSU Watts must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validateDecimal(d.getPrice(), 10, 2)) {
            JOptionPane.showMessageDialog(this,
                    "Price is out of range or has too many decimals (max 99999999.99).",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            manager.addDesktop(d);
            JOptionPane.showMessageDialog(this, "Desktop added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding desktop: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Validates and adds a new Laptop equipment based on user input from the
     * LaptopPanel.
     * <p>
     * Performs the following validations before adding:
     * <ul>
     * <li>All text fields are non-empty.</li>
     * <li>Storage, RAM, USB ports, Stock quantity are positive integers.</li>
     * <li>Screen size and price are positive numbers and within allowed decimal
     * ranges.</li>
     * </ul>
     * If validation passes, the Laptop is added to the {@link StoreManager}.
     * Shows appropriate error messages for validation failures or exceptions.
     */
    private void handleAddLaptop() {
        Laptop l = laptopPanel.getLaptopFromFields();

        if (!LaptopValidator.validateNotEmpty(l.getBrand())
                || !LaptopValidator.validateNotEmpty(l.getModel())
                || !LaptopValidator.validateNotEmpty(l.getDescription())
                || !LaptopValidator.validateNotEmpty(l.getCpu())) {
            JOptionPane.showMessageDialog(this, "All text fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validatePositiveInt(l.getStorageMb())) {
            JOptionPane.showMessageDialog(this, "Storage must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validatePositiveInt(l.getRamGb())) {
            JOptionPane.showMessageDialog(this, "RAM must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validatePositiveBigDecimal(l.getPrice())) {
            JOptionPane.showMessageDialog(this, "Price must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validatePositiveInt(l.getStockQuantity())) {
            JOptionPane.showMessageDialog(this, "Stock must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validatePositiveBigDecimal(l.getScreenSize())) {
            JOptionPane.showMessageDialog(this, "Screen size must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validatePositiveInt(l.getUsbPort())) {
            JOptionPane.showMessageDialog(this, "USB ports must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validateDecimal(l.getScreenSize(), 3, 1)) {
            JOptionPane.showMessageDialog(this,
                    "Screen size is out of range or has too many decimals (max 99.9).",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validateDecimal(l.getPrice(), 10, 2)) {
            JOptionPane.showMessageDialog(this,
                    "Price is out of range or has too many decimals (max 99999999.99).",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            manager.addLaptop(l);
            JOptionPane.showMessageDialog(this, "Laptop added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            JOptionPane.showMessageDialog(this, "Error adding laptop: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Validates and updates the current Laptop equipment based on user input
     * from the LaptopPanel.
     * <p>
     * Performs the same validations as {@link #handleAddLaptop()}, then updates
     * the existing Laptop in the {@link StoreManager} using its ID. Shows
     * appropriate error messages for validation failures or exceptions.
     */
    private void handleEditLaptop() {
        Laptop l = laptopPanel.getLaptopFromFields();
        l.setEquipId(equipment.getEquipId());

        if (!LaptopValidator.validateNotEmpty(l.getBrand())
                || !LaptopValidator.validateNotEmpty(l.getModel())
                || !LaptopValidator.validateNotEmpty(l.getDescription())
                || !LaptopValidator.validateNotEmpty(l.getCpu())) {
            JOptionPane.showMessageDialog(this, "All text fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validatePositiveInt(l.getStorageMb())) {
            JOptionPane.showMessageDialog(this, "Storage must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validatePositiveInt(l.getRamGb())) {
            JOptionPane.showMessageDialog(this, "RAM must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validatePositiveBigDecimal(l.getPrice())) {
            JOptionPane.showMessageDialog(this, "Price must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validatePositiveInt(l.getStockQuantity())) {
            JOptionPane.showMessageDialog(this, "Stock must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validatePositiveBigDecimal(l.getScreenSize())) {
            JOptionPane.showMessageDialog(this, "Screen size must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validatePositiveInt(l.getUsbPort())) {
            JOptionPane.showMessageDialog(this, "USB ports must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validateDecimal(l.getScreenSize(), 3, 1)) {
            JOptionPane.showMessageDialog(this,
                    "Screen size is out of range or has too many decimals (max 99.9).",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validateDecimal(l.getPrice(), 10, 2)) {
            JOptionPane.showMessageDialog(this,
                    "Price is out of range or has too many decimals (max 99999999.99).",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            manager.updateLaptop(l);
            JOptionPane.showMessageDialog(this, "Laptop added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            JOptionPane.showMessageDialog(this, "Error adding laptop: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Validates and updates the current Desktop equipment based on user input
     * from the DesktopPanel.
     * <p>
     * Performs the same validations as {@link #handleAddDesktop()}, then
     * updates the existing Desktop in the {@link StoreManager} using its ID.
     * Shows appropriate error messages for validation failures or exceptions.
     */
    private void handleEditDesktop() {
        Desktop d = desktopPanel.getDesktopFromFields();
        d.setEquipId(equipment.getEquipId());

        if (!DesktopValidator.validateNotEmpty(d.getBrand())
                || !DesktopValidator.validateNotEmpty(d.getModel())
                || !DesktopValidator.validateNotEmpty(d.getDescription())
                || !DesktopValidator.validateNotEmpty(d.getCpu())
                || !DesktopValidator.validateNotEmpty(d.getMotherboardForm())) {
            JOptionPane.showMessageDialog(this, "All text fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!DesktopValidator.validatePositiveInt(d.getStorageMb())) {
            JOptionPane.showMessageDialog(this, "Storage must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!DesktopValidator.validatePositiveInt(d.getRamGb())) {
            JOptionPane.showMessageDialog(this, "RAM must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!DesktopValidator.validatePositiveBigDecimal(d.getPrice())) {
            JOptionPane.showMessageDialog(this, "Price must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!DesktopValidator.validatePositiveInt(d.getStockQuantity())) {
            JOptionPane.showMessageDialog(this, "Stock must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!DesktopValidator.validatePositiveInt(d.getPsuWatts())) {
            JOptionPane.showMessageDialog(this, "PSU Watts must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!LaptopValidator.validateDecimal(d.getPrice(), 10, 2)) {
            JOptionPane.showMessageDialog(this,
                    "Price is out of range or has too many decimals (max 99999999.99).",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            manager.updateDesktop(d);
            JOptionPane.showMessageDialog(this, "Desktop added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding desktop: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Handles the action of adding a new equipment based on the selected type.
     * <p>
     * If a Desktop is selected, {@link #handleAddDesktop()} is called. If a
     * Laptop is selected, {@link #handleAddLaptop()} is called.
     * </p>
     *
     * @param evt the event triggered by clicking the "Add" button
     */
    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBtnActionPerformed
        EquipmentEnum selected = (EquipmentEnum) equipmentCB.getSelectedItem();
        switch (selected) {
            case DESKTOP -> {
                handleAddDesktop();
            }
            case LAPTOP -> {
                handleAddLaptop();
            }
            default ->
                throw new AssertionError("Unknown equipment type");
        }
    }//GEN-LAST:event_addBtnActionPerformed

    /**
     * Handles the action of deleting the current equipment.
     * <p>
     * Confirms deletion with the user and attempts to remove the equipment from
     * the StoreManager. Displays error messages for constraint violations.
     * </p>
     *
     * @param evt the event triggered by clicking the "Delete" button
     */
    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        if (equipment != null) {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this equipment?");
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    manager.deleteEquipment(equipment.getEquipId());
                    JOptionPane.showMessageDialog(this, "Equipment deleted successfully!");
                    this.dispose();
                } catch (RuntimeException e) {
                    Throwable cause = e.getCause();
                    if (cause instanceof java.sql.SQLIntegrityConstraintViolationException) {
                        JOptionPane.showMessageDialog(this,
                                "Cannot delete this equipment because it has been sold before.",
                                "Deletion Error",
                                JOptionPane.WARNING_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this,
                                "An unexpected error occurred: " + e.getMessage(),
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }
    }//GEN-LAST:event_deleteBtnActionPerformed

    /**
     * Handles the action of editing the current equipment based on its type.
     * <p>
     * Calls {@link #handleEditDesktop()} if the equipment is a Desktop, or
     * {@link #handleEditLaptop()} if the equipment is a Laptop.
     * </p>
     *
     * @param evt the event triggered by clicking the "Edit" button
     */
    private void editBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editBtnActionPerformed
        EquipmentEnum selected = (EquipmentEnum) equipmentCB.getSelectedItem();
        switch (selected) {
            case DESKTOP -> {
                handleEditDesktop();
            }
            case LAPTOP -> {
                handleEditLaptop();
            }
            default ->
                throw new AssertionError("Unknown equipment type");
        }
    }//GEN-LAST:event_editBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addBtn;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JButton editBtn;
    private javax.swing.JComboBox<EquipmentEnum> equipmentCB;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JToolBar topBar;
    // End of variables declaration//GEN-END:variables
}
