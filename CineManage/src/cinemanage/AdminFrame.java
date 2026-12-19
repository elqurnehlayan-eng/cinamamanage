package cinemanage;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AdminFrame extends javax.swing.JFrame {
    private int row=-1;

    public AdminFrame() {
        initComponents();
        getContentPane().setBackground(java.awt.Color.WHITE);
        setSize(1016, 650);
        setLocationRelativeTo(null);
        txtDescription.setLineWrap(true);
        txtDescription.setWrapStyleWord(true);
        DefaultTableModel model=(DefaultTableModel)tblMovies.getModel();
        model.addRow(new Object[]{"Interstellar","Sci-Fi","Now Showing","Edit | Delete"});
        model.addRow(new Object[]{"The Batman","Action","Now Showing","Edit | Delete"});
        model.addRow(new Object[]{"Titanic","Romance","Now Showing","Edit | Delete"});
        model.addRow(new Object[]{"Inside Out","Animation","Now Showing","Edit | Delete"});
        model.addRow(new Object[]{"The Dark Knight","Action","Now Showing","Edit | Delete"});
        model.addRow(new Object[]{"The Conjuring","Horror","Now Showing","Edit | Delete"});
        model.addRow(new Object[]{"Upcoming Movie","Drama","Coming Soon","Edit | Delete"});
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        pnlHeader = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        pnlMenu = new javax.swing.JPanel();
        btnMovieMenu = new javax.swing.JButton();
        btnCategories = new javax.swing.JButton();
        btnCustomers = new javax.swing.JButton();
        btnEmployees = new javax.swing.JButton();
        lblRecords = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        scrollTblMovies = new javax.swing.JScrollPane();
        tblMovies = new javax.swing.JTable();
        pnlEdit = new javax.swing.JPanel();
        lblEdit = new javax.swing.JLabel();
        lblTitle = new javax.swing.JLabel();
        txtTitle = new javax.swing.JTextField();
        lblCategory = new javax.swing.JLabel();
        cmbCategory = new javax.swing.JComboBox<>();
        lblTrailer = new javax.swing.JLabel();
        txtTrailer = new javax.swing.JTextField();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        lblDesc = new javax.swing.JLabel();
        txtDescription = new javax.swing.JTextArea();
        btnSave = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CineManage - Administrator");
        setResizable(false);
        getContentPane().setLayout(null);
        pnlHeader.setBackground(new java.awt.Color(31, 41, 55));
        pnlHeader.setLayout(null);
        lblHeader.setText("Administrator");
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setFont(new java.awt.Font("Dialog", 1, 15));
        btnLogout.setText("Log out");
        btnLogout.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnLogout.setBackground(new java.awt.Color(31, 41, 55));
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setOpaque(true);
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        pnlMenu.setBackground(new java.awt.Color(243, 244, 246));
        pnlMenu.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlMenu.setLayout(null);
        btnMovieMenu.setText("Movies");
        btnMovieMenu.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnMovieMenu.setBackground(new java.awt.Color(31, 41, 55));
        btnMovieMenu.setForeground(new java.awt.Color(255, 255, 255));
        btnMovieMenu.setOpaque(true);
        btnMovieMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMovieMenuActionPerformed(evt);
            }
        });
        btnCategories.setText("Categories");
        btnCategories.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnCategories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCategoriesActionPerformed(evt);
            }
        });
        btnCustomers.setText("Customer accounts");
        btnCustomers.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnCustomers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCustomersActionPerformed(evt);
            }
        });
        btnEmployees.setText("Employee accounts");
        btnEmployees.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnEmployees.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEmployeesActionPerformed(evt);
            }
        });
        lblRecords.setText("Movie records");
        lblRecords.setFont(new java.awt.Font("Dialog", 1, 15));
        txtSearch.setText("");
        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchActionPerformed(evt);
            }
        });
        btnAdd.setText("+ Add movie");
        btnAdd.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnAdd.setBackground(new java.awt.Color(31, 41, 55));
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setOpaque(true);
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        tblMovies.setModel(new javax.swing.table.DefaultTableModel(new Object[][] {}, new String[] {"Title", "Category", "Status", "Actions"}) { public boolean isCellEditable(int row, int column) { return false; } });
        scrollTblMovies.setViewportView(tblMovies);
        tblMovies.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                selectMovieMouseClicked(evt);
            }
        });
        pnlEdit.setBackground(new java.awt.Color(243, 244, 246));
        pnlEdit.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlEdit.setLayout(null);
        lblEdit.setText("Add / edit movie");
        lblEdit.setFont(new java.awt.Font("Dialog", 1, 15));
        lblTitle.setText("Title");
        txtTitle.setText("");
        lblCategory.setText("Category");
        cmbCategory.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Action", "Sci-Fi", "Romance", "Animation", "Horror", "Comedy", "Drama"}));
        lblTrailer.setText("Trailer link");
        txtTrailer.setText("");
        lblStatus.setText("Status");
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Now Showing", "Coming Soon"}));
        lblDesc.setText("Description / poster upload");
        txtDescription.setText("");
        btnSave.setText("Save movie");
        btnSave.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnSave.setBackground(new java.awt.Color(31, 41, 55));
        btnSave.setForeground(new java.awt.Color(255, 255, 255));
        btnSave.setOpaque(true);
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });
        getContentPane().add(pnlHeader);
        pnlHeader.setBounds(12, 12, 976, 45);
        pnlHeader.add(lblHeader);
        lblHeader.setBounds(16, 0, 270, 45);
        pnlHeader.add(btnLogout);
        btnLogout.setBounds(867, 8, 100, 29);
        getContentPane().add(pnlMenu);
        pnlMenu.setBounds(12, 65, 163, 520);
        pnlMenu.add(btnMovieMenu);
        btnMovieMenu.setBounds(8, 12, 147, 35);
        pnlMenu.add(btnCategories);
        btnCategories.setBounds(8, 55, 147, 35);
        pnlMenu.add(btnCustomers);
        btnCustomers.setBounds(8, 98, 147, 35);
        pnlMenu.add(btnEmployees);
        btnEmployees.setBounds(8, 141, 147, 35);
        getContentPane().add(lblRecords);
        lblRecords.setBounds(190, 65, 170, 35);
        getContentPane().add(txtSearch);
        txtSearch.setBounds(360, 70, 165, 30);
        getContentPane().add(btnAdd);
        btnAdd.setBounds(535, 70, 125, 30);
        getContentPane().add(scrollTblMovies);
        scrollTblMovies.setBounds(190, 110, 470, 280);
        getContentPane().add(pnlEdit);
        pnlEdit.setBounds(680, 65, 308, 520);
        pnlEdit.add(lblEdit);
        lblEdit.setBounds(15, 8, 280, 30);
        pnlEdit.add(lblTitle);
        lblTitle.setBounds(15, 35, 278, 18);
        pnlEdit.add(txtTitle);
        txtTitle.setBounds(15, 52, 278, 32);
        pnlEdit.add(lblCategory);
        lblCategory.setBounds(15, 96, 278, 18);
        pnlEdit.add(cmbCategory);
        cmbCategory.setBounds(15, 113, 278, 32);
        pnlEdit.add(lblTrailer);
        lblTrailer.setBounds(15, 157, 278, 18);
        pnlEdit.add(txtTrailer);
        txtTrailer.setBounds(15, 174, 278, 32);
        pnlEdit.add(lblStatus);
        lblStatus.setBounds(15, 218, 278, 18);
        pnlEdit.add(cmbStatus);
        cmbStatus.setBounds(15, 235, 278, 32);
        pnlEdit.add(lblDesc);
        lblDesc.setBounds(15, 290, 278, 20);
        pnlEdit.add(txtDescription);
        txtDescription.setBounds(15, 313, 278, 100);
        pnlEdit.add(btnSave);
        btnSave.setBounds(15, 435, 278, 34);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        clearFields();
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnCategoriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCategoriesActionPerformed
        JOptionPane.showMessageDialog(this, "This section is not included in the prototype.");
    }//GEN-LAST:event_btnCategoriesActionPerformed

    private void btnCustomersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCustomersActionPerformed
        JOptionPane.showMessageDialog(this, "This section is not included in the prototype.");
    }//GEN-LAST:event_btnCustomersActionPerformed

    private void btnEmployeesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmployeesActionPerformed
        JOptionPane.showMessageDialog(this, "This section is not included in the prototype.");
    }//GEN-LAST:event_btnEmployeesActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        LoginFrame login=new LoginFrame();
        login.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnMovieMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMovieMenuActionPerformed
        clearFields();
    }//GEN-LAST:event_btnMovieMenuActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        if (txtTitle.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,"Title is required");
            return;
        }
        String title=txtTitle.getText();
        String cat=cmbCategory.getSelectedItem().toString();
        String status=cmbStatus.getSelectedItem().toString();
        DefaultTableModel model=(DefaultTableModel)tblMovies.getModel();
        if (row==-1) {
            model.addRow(new Object[]{title,cat,status,"Edit | Delete"});
        } else {
            model.setValueAt(title,row,0);
            model.setValueAt(cat,row,1);
            model.setValueAt(status,row,2);
        }
        clearFields();
        JOptionPane.showMessageDialog(this,"Movie saved in the prototype");
    }//GEN-LAST:event_btnSaveActionPerformed

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed
        for (int i=0;i<tblMovies.getRowCount();i++) {
            String title=tblMovies.getValueAt(i,0).toString();
            if (title.toLowerCase().contains(txtSearch.getText().toLowerCase())) {
                tblMovies.setRowSelectionInterval(i,i);
                return;
            }
        }
        JOptionPane.showMessageDialog(this,"No movies found");
    }//GEN-LAST:event_searchActionPerformed

    private void selectMovieMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_selectMovieMouseClicked
        row=tblMovies.getSelectedRow();
        if (row==-1) return;
        txtTitle.setText(tblMovies.getValueAt(row,0).toString());
        cmbCategory.setSelectedItem(tblMovies.getValueAt(row,1).toString());
        cmbStatus.setSelectedItem(tblMovies.getValueAt(row,2).toString());
        if (tblMovies.getSelectedColumn()==3) {
            int choice=JOptionPane.showConfirmDialog(this,"Delete this movie? Choose No to edit.","Movie",JOptionPane.YES_NO_OPTION);
            if (choice==JOptionPane.YES_OPTION) {
                DefaultTableModel model=(DefaultTableModel)tblMovies.getModel();
                model.removeRow(row);
                clearFields();
            }
        }
    }//GEN-LAST:event_selectMovieMouseClicked

    private void clearFields() {
        row=-1;
        tblMovies.clearSelection();
        txtTitle.setText("");
        txtTrailer.setText("");
        txtDescription.setText("");
        cmbCategory.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JButton btnLogout;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JButton btnMovieMenu;
    private javax.swing.JButton btnCategories;
    private javax.swing.JButton btnCustomers;
    private javax.swing.JButton btnEmployees;
    private javax.swing.JLabel lblRecords;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JButton btnAdd;
    private javax.swing.JScrollPane scrollTblMovies;
    private javax.swing.JTable tblMovies;
    private javax.swing.JPanel pnlEdit;
    private javax.swing.JLabel lblEdit;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTextField txtTitle;
    private javax.swing.JLabel lblCategory;
    private javax.swing.JComboBox<String> cmbCategory;
    private javax.swing.JLabel lblTrailer;
    private javax.swing.JTextField txtTrailer;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel lblDesc;
    private javax.swing.JTextArea txtDescription;
    private javax.swing.JButton btnSave;
    // End of variables declaration//GEN-END:variables
}
