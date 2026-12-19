package cinemanage;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ManagerFrame extends javax.swing.JFrame {

    public ManagerFrame() {
        initComponents();
        getContentPane().setBackground(java.awt.Color.WHITE);
        setSize(1016, 650);
        setLocationRelativeTo(null);
        cmbMovie.removeAllItems();
        cmbMovie.addItem("Interstellar");
        cmbMovie.addItem("The Batman");
        cmbMovie.addItem("Titanic");
        cmbMovie.addItem("Inside Out");
        cmbMovie.addItem("The Dark Knight");
        cmbMovie.addItem("The Conjuring");
        cmbMovie.addItem("Upcoming Movie");
        DefaultTableModel model=(DefaultTableModel)tblSchedule.getModel();
        model.addRow(new Object[]{"Interstellar","Hall 1","20/12/2026 / 3:00 PM","7"});
        model.addRow(new Object[]{"Interstellar","Hall 1","20/12/2026 / 6:00 PM","7"});
        model.addRow(new Object[]{"Interstellar","Hall 2","20/12/2026 / 9:00 PM","8"});
        model.addRow(new Object[]{"The Batman","Hall 2","21/12/2026 / 6:00 PM","7"});
        model.addRow(new Object[]{"Titanic","Hall 2","21/12/2026 / 6:00 PM","7"});
        model.addRow(new Object[]{"Inside Out","Hall 2","21/12/2026 / 6:00 PM","7"});
        model.addRow(new Object[]{"The Dark Knight","Hall 2","21/12/2026 / 6:00 PM","7"});
        model.addRow(new Object[]{"The Conjuring","Hall 2","21/12/2026 / 6:00 PM","7"});
        DefaultTableModel bookings=(DefaultTableModel)tblBookings.getModel();
        bookings.addRow(new Object[]{"BK001","Interstellar / 3:00 PM","C3, C4, D6, E2","Cash"});
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        pnlHeader = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        pnlMenu = new javax.swing.JPanel();
        btnHalls = new javax.swing.JButton();
        btnShowtimes = new javax.swing.JButton();
        btnPrices = new javax.swing.JButton();
        btnBookings = new javax.swing.JButton();
        lblSchedule = new javax.swing.JLabel();
        scrollTblSchedule = new javax.swing.JScrollPane();
        tblSchedule = new javax.swing.JTable();
        lblMonitor = new javax.swing.JLabel();
        scrollTblBookings = new javax.swing.JScrollPane();
        tblBookings = new javax.swing.JTable();
        pnlNew = new javax.swing.JPanel();
        lblNew = new javax.swing.JLabel();
        lblMovie = new javax.swing.JLabel();
        cmbMovie = new javax.swing.JComboBox<>();
        lblHall = new javax.swing.JLabel();
        cmbHall = new javax.swing.JComboBox<>();
        lblDate = new javax.swing.JLabel();
        txtDate = new javax.swing.JTextField();
        lblTime = new javax.swing.JLabel();
        txtTime = new javax.swing.JTextField();
        lblPrice = new javax.swing.JLabel();
        txtPrice = new javax.swing.JTextField();
        btnCreate = new javax.swing.JButton();
        btnManage = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CineManage - Cinema Manager");
        setResizable(false);
        getContentPane().setLayout(null);
        pnlHeader.setBackground(new java.awt.Color(31, 41, 55));
        pnlHeader.setLayout(null);
        lblHeader.setText("Cinema Manager");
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
        btnHalls.setText("Halls");
        btnHalls.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnHalls.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHallsActionPerformed(evt);
            }
        });
        btnShowtimes.setText("Showtimes");
        btnShowtimes.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnShowtimes.setBackground(new java.awt.Color(31, 41, 55));
        btnShowtimes.setForeground(new java.awt.Color(255, 255, 255));
        btnShowtimes.setOpaque(true);
        btnShowtimes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnShowtimesActionPerformed(evt);
            }
        });
        btnPrices.setText("Ticket prices");
        btnPrices.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnPrices.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPricesActionPerformed(evt);
            }
        });
        btnBookings.setText("Bookings");
        btnBookings.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnBookings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBookingsActionPerformed(evt);
            }
        });
        lblSchedule.setText("Schedule");
        lblSchedule.setFont(new java.awt.Font("Dialog", 1, 15));
        tblSchedule.setModel(new javax.swing.table.DefaultTableModel(new Object[][] {}, new String[] {"Movie", "Hall", "Date / Time", "Price"}) { public boolean isCellEditable(int row, int column) { return false; } });
        scrollTblSchedule.setViewportView(tblSchedule);
        lblMonitor.setText("Bookings monitor");
        lblMonitor.setFont(new java.awt.Font("Dialog", 1, 15));
        tblBookings.setModel(new javax.swing.table.DefaultTableModel(new Object[][] {}, new String[] {"Booking #", "Showtime", "Seats", "Payment"}) { public boolean isCellEditable(int row, int column) { return false; } });
        scrollTblBookings.setViewportView(tblBookings);
        pnlNew.setBackground(new java.awt.Color(243, 244, 246));
        pnlNew.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlNew.setLayout(null);
        lblNew.setText("New showtime");
        lblNew.setFont(new java.awt.Font("Dialog", 1, 15));
        lblMovie.setText("Select movie");
        cmbMovie.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Select movie"}));
        lblHall.setText("Select hall");
        cmbHall.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Hall 1", "Hall 2", "Hall 3"}));
        lblDate.setText("Date");
        txtDate.setText("");
        lblTime.setText("Time");
        txtTime.setText("");
        lblPrice.setText("Ticket price");
        txtPrice.setText("");
        btnCreate.setText("Create showtime");
        btnCreate.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnCreate.setBackground(new java.awt.Color(31, 41, 55));
        btnCreate.setForeground(new java.awt.Color(255, 255, 255));
        btnCreate.setOpaque(true);
        btnCreate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateActionPerformed(evt);
            }
        });
        btnManage.setText("Manage halls");
        btnManage.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnManage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnManageActionPerformed(evt);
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
        pnlMenu.add(btnHalls);
        btnHalls.setBounds(8, 12, 147, 35);
        pnlMenu.add(btnShowtimes);
        btnShowtimes.setBounds(8, 55, 147, 35);
        pnlMenu.add(btnPrices);
        btnPrices.setBounds(8, 98, 147, 35);
        pnlMenu.add(btnBookings);
        btnBookings.setBounds(8, 141, 147, 35);
        getContentPane().add(lblSchedule);
        lblSchedule.setBounds(190, 65, 450, 32);
        getContentPane().add(scrollTblSchedule);
        scrollTblSchedule.setBounds(190, 104, 470, 190);
        getContentPane().add(lblMonitor);
        lblMonitor.setBounds(190, 309, 450, 32);
        getContentPane().add(scrollTblBookings);
        scrollTblBookings.setBounds(190, 348, 470, 210);
        getContentPane().add(pnlNew);
        pnlNew.setBounds(680, 65, 308, 520);
        pnlNew.add(lblNew);
        lblNew.setBounds(15, 8, 278, 30);
        pnlNew.add(lblMovie);
        lblMovie.setBounds(15, 39, 278, 18);
        pnlNew.add(cmbMovie);
        cmbMovie.setBounds(15, 57, 278, 31);
        pnlNew.add(lblHall);
        lblHall.setBounds(15, 98, 278, 18);
        pnlNew.add(cmbHall);
        cmbHall.setBounds(15, 116, 278, 31);
        pnlNew.add(lblDate);
        lblDate.setBounds(15, 157, 278, 18);
        pnlNew.add(txtDate);
        txtDate.setBounds(15, 175, 278, 31);
        pnlNew.add(lblTime);
        lblTime.setBounds(15, 216, 278, 18);
        pnlNew.add(txtTime);
        txtTime.setBounds(15, 234, 278, 31);
        pnlNew.add(lblPrice);
        lblPrice.setBounds(15, 275, 278, 18);
        pnlNew.add(txtPrice);
        txtPrice.setBounds(15, 293, 278, 31);
        pnlNew.add(btnCreate);
        btnCreate.setBounds(15, 370, 278, 34);
        pnlNew.add(btnManage);
        btnManage.setBounds(15, 416, 278, 34);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBookingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookingsActionPerformed
        tblBookings.requestFocus();
    }//GEN-LAST:event_btnBookingsActionPerformed

    private void btnCreateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateActionPerformed
        if (txtDate.getText().isEmpty() || txtTime.getText().isEmpty() || txtPrice.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,"All fields are required");
            return;
        }
        double price;
        try {
            price=Double.parseDouble(txtPrice.getText());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,"Enter a numeric price");
            return;
        }
        if (price<=0) {
            JOptionPane.showMessageDialog(this,"Enter a positive price");
            return;
        }
        DefaultTableModel model=(DefaultTableModel)tblSchedule.getModel();
        model.addRow(new Object[]{cmbMovie.getSelectedItem(),cmbHall.getSelectedItem(),txtDate.getText()+" / "+txtTime.getText(),txtPrice.getText()});
        JOptionPane.showMessageDialog(this,"Showtime created in the prototype");
    }//GEN-LAST:event_btnCreateActionPerformed

    private void btnHallsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHallsActionPerformed
        JOptionPane.showMessageDialog(this, "This section is not included in the prototype.");
    }//GEN-LAST:event_btnHallsActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        LoginFrame login=new LoginFrame();
        login.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnManageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnManageActionPerformed
        JOptionPane.showMessageDialog(this, "This section is not included in the prototype.");
    }//GEN-LAST:event_btnManageActionPerformed

    private void btnPricesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPricesActionPerformed
        JOptionPane.showMessageDialog(this, "Set the ticket price when creating a showtime.");
    }//GEN-LAST:event_btnPricesActionPerformed

    private void btnShowtimesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShowtimesActionPerformed
        tblSchedule.requestFocus();
    }//GEN-LAST:event_btnShowtimesActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JButton btnLogout;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JButton btnHalls;
    private javax.swing.JButton btnShowtimes;
    private javax.swing.JButton btnPrices;
    private javax.swing.JButton btnBookings;
    private javax.swing.JLabel lblSchedule;
    private javax.swing.JScrollPane scrollTblSchedule;
    private javax.swing.JTable tblSchedule;
    private javax.swing.JLabel lblMonitor;
    private javax.swing.JScrollPane scrollTblBookings;
    private javax.swing.JTable tblBookings;
    private javax.swing.JPanel pnlNew;
    private javax.swing.JLabel lblNew;
    private javax.swing.JLabel lblMovie;
    private javax.swing.JComboBox<String> cmbMovie;
    private javax.swing.JLabel lblHall;
    private javax.swing.JComboBox<String> cmbHall;
    private javax.swing.JLabel lblDate;
    private javax.swing.JTextField txtDate;
    private javax.swing.JLabel lblTime;
    private javax.swing.JTextField txtTime;
    private javax.swing.JLabel lblPrice;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JButton btnCreate;
    private javax.swing.JButton btnManage;
    // End of variables declaration//GEN-END:variables
}
