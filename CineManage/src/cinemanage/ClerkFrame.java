package cinemanage;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;

public class ClerkFrame extends javax.swing.JFrame {
    private int count=0;
    private String selected="";
    private boolean sold=false;
    private boolean firstVerified=false;
    private boolean secondVerified=false;
    private String soldMovie="";
    private String soldTime="";

    public ClerkFrame() {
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

        cmbShow.removeAllItems();
        cmbShow.addItem("Hall 1 | 20/12/2026 | 3:00 PM");
        cmbShow.addItem("Hall 1 | 20/12/2026 | 6:00 PM");
        cmbShow.addItem("Hall 2 | 20/12/2026 | 9:00 PM");
        seatC3.setEnabled(false);
        seatC3.setBackground(Color.GRAY);
        seatC4.setEnabled(false);
        seatC4.setBackground(Color.GRAY);
        seatD6.setEnabled(false);
        seatD6.setBackground(Color.GRAY);
        seatE2.setEnabled(false);
        seatE2.setBackground(Color.GRAY);
        lblTotal.setText("Total: 0 JOD");
        DefaultTableModel model=(DefaultTableModel)tblReservations.getModel();
        model.addRow(new Object[]{"BK001","Demo Customer","C3, C4, D6, E2"});
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        paymentGroup = new javax.swing.ButtonGroup();
        pnlHeader = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        lblCreate = new javax.swing.JLabel();
        cmbMovie = new javax.swing.JComboBox<>();
        cmbShow = new javax.swing.JComboBox<>();
        pnlSeatMap = new javax.swing.JPanel();
        lblSeatMap = new javax.swing.JLabel();
        lblRow0 = new javax.swing.JLabel();
        seatA1 = new javax.swing.JToggleButton();
        seatA2 = new javax.swing.JToggleButton();
        seatA3 = new javax.swing.JToggleButton();
        seatA4 = new javax.swing.JToggleButton();
        seatA5 = new javax.swing.JToggleButton();
        seatA6 = new javax.swing.JToggleButton();
        seatA7 = new javax.swing.JToggleButton();
        seatA8 = new javax.swing.JToggleButton();
        seatA9 = new javax.swing.JToggleButton();
        seatA10 = new javax.swing.JToggleButton();
        lblRow1 = new javax.swing.JLabel();
        seatB1 = new javax.swing.JToggleButton();
        seatB2 = new javax.swing.JToggleButton();
        seatB3 = new javax.swing.JToggleButton();
        seatB4 = new javax.swing.JToggleButton();
        seatB5 = new javax.swing.JToggleButton();
        seatB6 = new javax.swing.JToggleButton();
        seatB7 = new javax.swing.JToggleButton();
        seatB8 = new javax.swing.JToggleButton();
        seatB9 = new javax.swing.JToggleButton();
        seatB10 = new javax.swing.JToggleButton();
        lblRow2 = new javax.swing.JLabel();
        seatC1 = new javax.swing.JToggleButton();
        seatC2 = new javax.swing.JToggleButton();
        seatC3 = new javax.swing.JToggleButton();
        seatC4 = new javax.swing.JToggleButton();
        seatC5 = new javax.swing.JToggleButton();
        seatC6 = new javax.swing.JToggleButton();
        seatC7 = new javax.swing.JToggleButton();
        seatC8 = new javax.swing.JToggleButton();
        seatC9 = new javax.swing.JToggleButton();
        seatC10 = new javax.swing.JToggleButton();
        lblRow3 = new javax.swing.JLabel();
        seatD1 = new javax.swing.JToggleButton();
        seatD2 = new javax.swing.JToggleButton();
        seatD3 = new javax.swing.JToggleButton();
        seatD4 = new javax.swing.JToggleButton();
        seatD5 = new javax.swing.JToggleButton();
        seatD6 = new javax.swing.JToggleButton();
        seatD7 = new javax.swing.JToggleButton();
        seatD8 = new javax.swing.JToggleButton();
        seatD9 = new javax.swing.JToggleButton();
        seatD10 = new javax.swing.JToggleButton();
        lblRow4 = new javax.swing.JLabel();
        seatE1 = new javax.swing.JToggleButton();
        seatE2 = new javax.swing.JToggleButton();
        seatE3 = new javax.swing.JToggleButton();
        seatE4 = new javax.swing.JToggleButton();
        seatE5 = new javax.swing.JToggleButton();
        seatE6 = new javax.swing.JToggleButton();
        seatE7 = new javax.swing.JToggleButton();
        seatE8 = new javax.swing.JToggleButton();
        seatE9 = new javax.swing.JToggleButton();
        seatE10 = new javax.swing.JToggleButton();
        lblRow5 = new javax.swing.JLabel();
        seatF1 = new javax.swing.JToggleButton();
        seatF2 = new javax.swing.JToggleButton();
        seatF3 = new javax.swing.JToggleButton();
        seatF4 = new javax.swing.JToggleButton();
        seatF5 = new javax.swing.JToggleButton();
        seatF6 = new javax.swing.JToggleButton();
        seatF7 = new javax.swing.JToggleButton();
        seatF8 = new javax.swing.JToggleButton();
        seatF9 = new javax.swing.JToggleButton();
        seatF10 = new javax.swing.JToggleButton();
        radioCash = new javax.swing.JRadioButton();
        radioCard = new javax.swing.JRadioButton();
        lblTotal = new javax.swing.JLabel();
        btnSale = new javax.swing.JButton();
        pnlReservations = new javax.swing.JPanel();
        lblReservations = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        lblSearch = new javax.swing.JLabel();
        scrollTblReservations = new javax.swing.JScrollPane();
        tblReservations = new javax.swing.JTable();
        lblVerify = new javax.swing.JLabel();
        txtTicket = new javax.swing.JTextArea();
        btnVerify = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CineManage - Ticket Clerk");
        setResizable(false);
        getContentPane().setLayout(null);
        pnlHeader.setBackground(new java.awt.Color(31, 41, 55));
        pnlHeader.setLayout(null);
        lblHeader.setText("Ticket Clerk");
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
        lblCreate.setText("Create booking");
        lblCreate.setFont(new java.awt.Font("Dialog", 1, 15));
        cmbMovie.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Select movie"}));
        cmbMovie.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                movieActionPerformed(evt);
            }
        });
        cmbShow.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Select showtime"}));
        cmbShow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showActionPerformed(evt);
            }
        });
        pnlSeatMap.setBackground(new java.awt.Color(243, 244, 246));
        pnlSeatMap.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlSeatMap.setLayout(null);
        lblSeatMap.setText("Seat map (available / booked)");
        lblSeatMap.setFont(new java.awt.Font("Dialog", 1, 15));
        lblSeatMap.setHorizontalAlignment(0);
        lblRow0.setText("A");
        lblRow0.setHorizontalAlignment(0);
        seatA1.setText("A1");
        seatA1.setBackground(new java.awt.Color(255, 255, 255));
        seatA1.setForeground(new java.awt.Color(0, 0, 0));
        seatA1.setOpaque(true);
        seatA1.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatA1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatA2.setText("A2");
        seatA2.setBackground(new java.awt.Color(255, 255, 255));
        seatA2.setForeground(new java.awt.Color(0, 0, 0));
        seatA2.setOpaque(true);
        seatA2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatA2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatA3.setText("A3");
        seatA3.setBackground(new java.awt.Color(255, 255, 255));
        seatA3.setForeground(new java.awt.Color(0, 0, 0));
        seatA3.setOpaque(true);
        seatA3.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatA3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatA4.setText("A4");
        seatA4.setBackground(new java.awt.Color(255, 255, 255));
        seatA4.setForeground(new java.awt.Color(0, 0, 0));
        seatA4.setOpaque(true);
        seatA4.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatA4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatA5.setText("A5");
        seatA5.setBackground(new java.awt.Color(255, 255, 255));
        seatA5.setForeground(new java.awt.Color(0, 0, 0));
        seatA5.setOpaque(true);
        seatA5.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatA5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatA6.setText("A6");
        seatA6.setBackground(new java.awt.Color(255, 255, 255));
        seatA6.setForeground(new java.awt.Color(0, 0, 0));
        seatA6.setOpaque(true);
        seatA6.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatA6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatA7.setText("A7");
        seatA7.setBackground(new java.awt.Color(255, 255, 255));
        seatA7.setForeground(new java.awt.Color(0, 0, 0));
        seatA7.setOpaque(true);
        seatA7.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatA7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatA8.setText("A8");
        seatA8.setBackground(new java.awt.Color(255, 255, 255));
        seatA8.setForeground(new java.awt.Color(0, 0, 0));
        seatA8.setOpaque(true);
        seatA8.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatA8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatA9.setText("A9");
        seatA9.setBackground(new java.awt.Color(255, 255, 255));
        seatA9.setForeground(new java.awt.Color(0, 0, 0));
        seatA9.setOpaque(true);
        seatA9.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatA9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatA10.setText("A10");
        seatA10.setBackground(new java.awt.Color(255, 255, 255));
        seatA10.setForeground(new java.awt.Color(0, 0, 0));
        seatA10.setOpaque(true);
        seatA10.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatA10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        lblRow1.setText("B");
        lblRow1.setHorizontalAlignment(0);
        seatB1.setText("B1");
        seatB1.setBackground(new java.awt.Color(255, 255, 255));
        seatB1.setForeground(new java.awt.Color(0, 0, 0));
        seatB1.setOpaque(true);
        seatB1.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatB1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatB2.setText("B2");
        seatB2.setBackground(new java.awt.Color(255, 255, 255));
        seatB2.setForeground(new java.awt.Color(0, 0, 0));
        seatB2.setOpaque(true);
        seatB2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatB2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatB3.setText("B3");
        seatB3.setBackground(new java.awt.Color(255, 255, 255));
        seatB3.setForeground(new java.awt.Color(0, 0, 0));
        seatB3.setOpaque(true);
        seatB3.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatB3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatB4.setText("B4");
        seatB4.setBackground(new java.awt.Color(255, 255, 255));
        seatB4.setForeground(new java.awt.Color(0, 0, 0));
        seatB4.setOpaque(true);
        seatB4.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatB4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatB5.setText("B5");
        seatB5.setBackground(new java.awt.Color(255, 255, 255));
        seatB5.setForeground(new java.awt.Color(0, 0, 0));
        seatB5.setOpaque(true);
        seatB5.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatB5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatB6.setText("B6");
        seatB6.setBackground(new java.awt.Color(255, 255, 255));
        seatB6.setForeground(new java.awt.Color(0, 0, 0));
        seatB6.setOpaque(true);
        seatB6.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatB6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatB7.setText("B7");
        seatB7.setBackground(new java.awt.Color(255, 255, 255));
        seatB7.setForeground(new java.awt.Color(0, 0, 0));
        seatB7.setOpaque(true);
        seatB7.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatB7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatB8.setText("B8");
        seatB8.setBackground(new java.awt.Color(255, 255, 255));
        seatB8.setForeground(new java.awt.Color(0, 0, 0));
        seatB8.setOpaque(true);
        seatB8.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatB8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatB9.setText("B9");
        seatB9.setBackground(new java.awt.Color(255, 255, 255));
        seatB9.setForeground(new java.awt.Color(0, 0, 0));
        seatB9.setOpaque(true);
        seatB9.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatB9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatB10.setText("B10");
        seatB10.setBackground(new java.awt.Color(255, 255, 255));
        seatB10.setForeground(new java.awt.Color(0, 0, 0));
        seatB10.setOpaque(true);
        seatB10.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatB10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        lblRow2.setText("C");
        lblRow2.setHorizontalAlignment(0);
        seatC1.setText("C1");
        seatC1.setBackground(new java.awt.Color(255, 255, 255));
        seatC1.setForeground(new java.awt.Color(0, 0, 0));
        seatC1.setOpaque(true);
        seatC1.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatC1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatC2.setText("C2");
        seatC2.setBackground(new java.awt.Color(255, 255, 255));
        seatC2.setForeground(new java.awt.Color(0, 0, 0));
        seatC2.setOpaque(true);
        seatC2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatC2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatC3.setText("C3");
        seatC3.setBackground(new java.awt.Color(255, 255, 255));
        seatC3.setForeground(new java.awt.Color(0, 0, 0));
        seatC3.setOpaque(true);
        seatC3.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatC3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatC4.setText("C4");
        seatC4.setBackground(new java.awt.Color(255, 255, 255));
        seatC4.setForeground(new java.awt.Color(0, 0, 0));
        seatC4.setOpaque(true);
        seatC4.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatC4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatC5.setText("C5");
        seatC5.setBackground(new java.awt.Color(255, 255, 255));
        seatC5.setForeground(new java.awt.Color(0, 0, 0));
        seatC5.setOpaque(true);
        seatC5.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatC5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatC6.setText("C6");
        seatC6.setBackground(new java.awt.Color(255, 255, 255));
        seatC6.setForeground(new java.awt.Color(0, 0, 0));
        seatC6.setOpaque(true);
        seatC6.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatC6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatC7.setText("C7");
        seatC7.setBackground(new java.awt.Color(255, 255, 255));
        seatC7.setForeground(new java.awt.Color(0, 0, 0));
        seatC7.setOpaque(true);
        seatC7.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatC7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatC8.setText("C8");
        seatC8.setBackground(new java.awt.Color(255, 255, 255));
        seatC8.setForeground(new java.awt.Color(0, 0, 0));
        seatC8.setOpaque(true);
        seatC8.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatC8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatC9.setText("C9");
        seatC9.setBackground(new java.awt.Color(255, 255, 255));
        seatC9.setForeground(new java.awt.Color(0, 0, 0));
        seatC9.setOpaque(true);
        seatC9.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatC9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatC10.setText("C10");
        seatC10.setBackground(new java.awt.Color(255, 255, 255));
        seatC10.setForeground(new java.awt.Color(0, 0, 0));
        seatC10.setOpaque(true);
        seatC10.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatC10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        lblRow3.setText("D");
        lblRow3.setHorizontalAlignment(0);
        seatD1.setText("D1");
        seatD1.setBackground(new java.awt.Color(255, 255, 255));
        seatD1.setForeground(new java.awt.Color(0, 0, 0));
        seatD1.setOpaque(true);
        seatD1.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatD1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatD2.setText("D2");
        seatD2.setBackground(new java.awt.Color(255, 255, 255));
        seatD2.setForeground(new java.awt.Color(0, 0, 0));
        seatD2.setOpaque(true);
        seatD2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatD2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatD3.setText("D3");
        seatD3.setBackground(new java.awt.Color(255, 255, 255));
        seatD3.setForeground(new java.awt.Color(0, 0, 0));
        seatD3.setOpaque(true);
        seatD3.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatD3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatD4.setText("D4");
        seatD4.setBackground(new java.awt.Color(255, 255, 255));
        seatD4.setForeground(new java.awt.Color(0, 0, 0));
        seatD4.setOpaque(true);
        seatD4.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatD4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatD5.setText("D5");
        seatD5.setBackground(new java.awt.Color(255, 255, 255));
        seatD5.setForeground(new java.awt.Color(0, 0, 0));
        seatD5.setOpaque(true);
        seatD5.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatD5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatD6.setText("D6");
        seatD6.setBackground(new java.awt.Color(255, 255, 255));
        seatD6.setForeground(new java.awt.Color(0, 0, 0));
        seatD6.setOpaque(true);
        seatD6.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatD6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatD7.setText("D7");
        seatD7.setBackground(new java.awt.Color(255, 255, 255));
        seatD7.setForeground(new java.awt.Color(0, 0, 0));
        seatD7.setOpaque(true);
        seatD7.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatD7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatD8.setText("D8");
        seatD8.setBackground(new java.awt.Color(255, 255, 255));
        seatD8.setForeground(new java.awt.Color(0, 0, 0));
        seatD8.setOpaque(true);
        seatD8.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatD8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatD9.setText("D9");
        seatD9.setBackground(new java.awt.Color(255, 255, 255));
        seatD9.setForeground(new java.awt.Color(0, 0, 0));
        seatD9.setOpaque(true);
        seatD9.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatD9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatD10.setText("D10");
        seatD10.setBackground(new java.awt.Color(255, 255, 255));
        seatD10.setForeground(new java.awt.Color(0, 0, 0));
        seatD10.setOpaque(true);
        seatD10.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatD10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        lblRow4.setText("E");
        lblRow4.setHorizontalAlignment(0);
        seatE1.setText("E1");
        seatE1.setBackground(new java.awt.Color(255, 255, 255));
        seatE1.setForeground(new java.awt.Color(0, 0, 0));
        seatE1.setOpaque(true);
        seatE1.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatE1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatE2.setText("E2");
        seatE2.setBackground(new java.awt.Color(255, 255, 255));
        seatE2.setForeground(new java.awt.Color(0, 0, 0));
        seatE2.setOpaque(true);
        seatE2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatE2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatE3.setText("E3");
        seatE3.setBackground(new java.awt.Color(255, 255, 255));
        seatE3.setForeground(new java.awt.Color(0, 0, 0));
        seatE3.setOpaque(true);
        seatE3.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatE3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatE4.setText("E4");
        seatE4.setBackground(new java.awt.Color(255, 255, 255));
        seatE4.setForeground(new java.awt.Color(0, 0, 0));
        seatE4.setOpaque(true);
        seatE4.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatE4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatE5.setText("E5");
        seatE5.setBackground(new java.awt.Color(255, 255, 255));
        seatE5.setForeground(new java.awt.Color(0, 0, 0));
        seatE5.setOpaque(true);
        seatE5.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatE5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatE6.setText("E6");
        seatE6.setBackground(new java.awt.Color(255, 255, 255));
        seatE6.setForeground(new java.awt.Color(0, 0, 0));
        seatE6.setOpaque(true);
        seatE6.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatE6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatE7.setText("E7");
        seatE7.setBackground(new java.awt.Color(255, 255, 255));
        seatE7.setForeground(new java.awt.Color(0, 0, 0));
        seatE7.setOpaque(true);
        seatE7.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatE7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatE8.setText("E8");
        seatE8.setBackground(new java.awt.Color(255, 255, 255));
        seatE8.setForeground(new java.awt.Color(0, 0, 0));
        seatE8.setOpaque(true);
        seatE8.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatE8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatE9.setText("E9");
        seatE9.setBackground(new java.awt.Color(255, 255, 255));
        seatE9.setForeground(new java.awt.Color(0, 0, 0));
        seatE9.setOpaque(true);
        seatE9.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatE9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatE10.setText("E10");
        seatE10.setBackground(new java.awt.Color(255, 255, 255));
        seatE10.setForeground(new java.awt.Color(0, 0, 0));
        seatE10.setOpaque(true);
        seatE10.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatE10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        lblRow5.setText("F");
        lblRow5.setHorizontalAlignment(0);
        seatF1.setText("F1");
        seatF1.setBackground(new java.awt.Color(255, 255, 255));
        seatF1.setForeground(new java.awt.Color(0, 0, 0));
        seatF1.setOpaque(true);
        seatF1.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatF1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatF2.setText("F2");
        seatF2.setBackground(new java.awt.Color(255, 255, 255));
        seatF2.setForeground(new java.awt.Color(0, 0, 0));
        seatF2.setOpaque(true);
        seatF2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatF2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatF3.setText("F3");
        seatF3.setBackground(new java.awt.Color(255, 255, 255));
        seatF3.setForeground(new java.awt.Color(0, 0, 0));
        seatF3.setOpaque(true);
        seatF3.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatF3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatF4.setText("F4");
        seatF4.setBackground(new java.awt.Color(255, 255, 255));
        seatF4.setForeground(new java.awt.Color(0, 0, 0));
        seatF4.setOpaque(true);
        seatF4.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatF4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatF5.setText("F5");
        seatF5.setBackground(new java.awt.Color(255, 255, 255));
        seatF5.setForeground(new java.awt.Color(0, 0, 0));
        seatF5.setOpaque(true);
        seatF5.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatF5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatF6.setText("F6");
        seatF6.setBackground(new java.awt.Color(255, 255, 255));
        seatF6.setForeground(new java.awt.Color(0, 0, 0));
        seatF6.setOpaque(true);
        seatF6.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatF6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatF7.setText("F7");
        seatF7.setBackground(new java.awt.Color(255, 255, 255));
        seatF7.setForeground(new java.awt.Color(0, 0, 0));
        seatF7.setOpaque(true);
        seatF7.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatF7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatF8.setText("F8");
        seatF8.setBackground(new java.awt.Color(255, 255, 255));
        seatF8.setForeground(new java.awt.Color(0, 0, 0));
        seatF8.setOpaque(true);
        seatF8.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatF8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatF9.setText("F9");
        seatF9.setBackground(new java.awt.Color(255, 255, 255));
        seatF9.setForeground(new java.awt.Color(0, 0, 0));
        seatF9.setOpaque(true);
        seatF9.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatF9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        seatF10.setText("F10");
        seatF10.setBackground(new java.awt.Color(255, 255, 255));
        seatF10.setForeground(new java.awt.Color(0, 0, 0));
        seatF10.setOpaque(true);
        seatF10.setMargin(new java.awt.Insets(0, 0, 0, 0));
        seatF10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seatActionPerformed(evt);
            }
        });
        radioCash.setText("Cash");
        radioCash.setSelected(true);
        paymentGroup.add(radioCash);
        radioCash.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioCashActionPerformed(evt);
            }
        });
        radioCard.setText("Card");
        paymentGroup.add(radioCard);
        radioCard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioCardActionPerformed(evt);
            }
        });
        lblTotal.setText("Total: [PRICE]");
        lblTotal.setFont(new java.awt.Font("Dialog", 1, 15));
        lblTotal.setHorizontalAlignment(4);
        btnSale.setText("Process sale");
        btnSale.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnSale.setBackground(new java.awt.Color(31, 41, 55));
        btnSale.setForeground(new java.awt.Color(255, 255, 255));
        btnSale.setOpaque(true);
        btnSale.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaleActionPerformed(evt);
            }
        });
        pnlReservations.setBackground(new java.awt.Color(243, 244, 246));
        pnlReservations.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlReservations.setLayout(null);
        lblReservations.setText("Reservations");
        lblReservations.setFont(new java.awt.Font("Dialog", 1, 15));
        txtSearch.setText("");
        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchActionPerformed(evt);
            }
        });
        btnSearch.setText("Search");
        btnSearch.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnSearch.setBackground(new java.awt.Color(31, 41, 55));
        btnSearch.setForeground(new java.awt.Color(255, 255, 255));
        btnSearch.setOpaque(true);
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchActionPerformed(evt);
            }
        });
        lblSearch.setText("Booking code or customer name");
        tblReservations.setModel(new javax.swing.table.DefaultTableModel(new Object[][] {}, new String[] {"Booking #", "Customer", "Seats"}) { public boolean isCellEditable(int row, int column) { return false; } });
        scrollTblReservations.setViewportView(tblReservations);
        tblReservations.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reservationMouseClicked(evt);
            }
        });
        lblVerify.setText("Verify ticket");
        lblVerify.setFont(new java.awt.Font("Dialog", 1, 15));
        txtTicket.setText("");
        txtTicket.setEditable(false);
        btnVerify.setText("Mark as verified");
        btnVerify.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnVerify.setBackground(new java.awt.Color(31, 41, 55));
        btnVerify.setForeground(new java.awt.Color(255, 255, 255));
        btnVerify.setOpaque(true);
        btnVerify.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerifyActionPerformed(evt);
            }
        });
        getContentPane().add(pnlHeader);
        pnlHeader.setBounds(12, 12, 976, 45);
        pnlHeader.add(lblHeader);
        lblHeader.setBounds(16, 0, 270, 45);
        pnlHeader.add(btnLogout);
        btnLogout.setBounds(867, 8, 100, 29);
        getContentPane().add(lblCreate);
        lblCreate.setBounds(28, 65, 450, 28);
        getContentPane().add(cmbMovie);
        cmbMovie.setBounds(28, 102, 465, 34);
        getContentPane().add(cmbShow);
        cmbShow.setBounds(28, 147, 465, 34);
        getContentPane().add(pnlSeatMap);
        pnlSeatMap.setBounds(28, 195, 465, 260);
        pnlSeatMap.add(lblSeatMap);
        lblSeatMap.setBounds(10, 6, 445, 26);
        pnlSeatMap.add(lblRow0);
        lblRow0.setBounds(4, 42, 21, 34);
        pnlSeatMap.add(seatA1);
        seatA1.setBounds(28, 42, 38, 29);
        pnlSeatMap.add(seatA2);
        seatA2.setBounds(71, 42, 38, 29);
        pnlSeatMap.add(seatA3);
        seatA3.setBounds(114, 42, 38, 29);
        pnlSeatMap.add(seatA4);
        seatA4.setBounds(157, 42, 38, 29);
        pnlSeatMap.add(seatA5);
        seatA5.setBounds(200, 42, 38, 29);
        pnlSeatMap.add(seatA6);
        seatA6.setBounds(243, 42, 38, 29);
        pnlSeatMap.add(seatA7);
        seatA7.setBounds(286, 42, 38, 29);
        pnlSeatMap.add(seatA8);
        seatA8.setBounds(329, 42, 38, 29);
        pnlSeatMap.add(seatA9);
        seatA9.setBounds(372, 42, 38, 29);
        pnlSeatMap.add(seatA10);
        seatA10.setBounds(415, 42, 38, 29);
        pnlSeatMap.add(lblRow1);
        lblRow1.setBounds(4, 76, 21, 34);
        pnlSeatMap.add(seatB1);
        seatB1.setBounds(28, 76, 38, 29);
        pnlSeatMap.add(seatB2);
        seatB2.setBounds(71, 76, 38, 29);
        pnlSeatMap.add(seatB3);
        seatB3.setBounds(114, 76, 38, 29);
        pnlSeatMap.add(seatB4);
        seatB4.setBounds(157, 76, 38, 29);
        pnlSeatMap.add(seatB5);
        seatB5.setBounds(200, 76, 38, 29);
        pnlSeatMap.add(seatB6);
        seatB6.setBounds(243, 76, 38, 29);
        pnlSeatMap.add(seatB7);
        seatB7.setBounds(286, 76, 38, 29);
        pnlSeatMap.add(seatB8);
        seatB8.setBounds(329, 76, 38, 29);
        pnlSeatMap.add(seatB9);
        seatB9.setBounds(372, 76, 38, 29);
        pnlSeatMap.add(seatB10);
        seatB10.setBounds(415, 76, 38, 29);
        pnlSeatMap.add(lblRow2);
        lblRow2.setBounds(4, 110, 21, 34);
        pnlSeatMap.add(seatC1);
        seatC1.setBounds(28, 110, 38, 29);
        pnlSeatMap.add(seatC2);
        seatC2.setBounds(71, 110, 38, 29);
        pnlSeatMap.add(seatC3);
        seatC3.setBounds(114, 110, 38, 29);
        pnlSeatMap.add(seatC4);
        seatC4.setBounds(157, 110, 38, 29);
        pnlSeatMap.add(seatC5);
        seatC5.setBounds(200, 110, 38, 29);
        pnlSeatMap.add(seatC6);
        seatC6.setBounds(243, 110, 38, 29);
        pnlSeatMap.add(seatC7);
        seatC7.setBounds(286, 110, 38, 29);
        pnlSeatMap.add(seatC8);
        seatC8.setBounds(329, 110, 38, 29);
        pnlSeatMap.add(seatC9);
        seatC9.setBounds(372, 110, 38, 29);
        pnlSeatMap.add(seatC10);
        seatC10.setBounds(415, 110, 38, 29);
        pnlSeatMap.add(lblRow3);
        lblRow3.setBounds(4, 144, 21, 34);
        pnlSeatMap.add(seatD1);
        seatD1.setBounds(28, 144, 38, 29);
        pnlSeatMap.add(seatD2);
        seatD2.setBounds(71, 144, 38, 29);
        pnlSeatMap.add(seatD3);
        seatD3.setBounds(114, 144, 38, 29);
        pnlSeatMap.add(seatD4);
        seatD4.setBounds(157, 144, 38, 29);
        pnlSeatMap.add(seatD5);
        seatD5.setBounds(200, 144, 38, 29);
        pnlSeatMap.add(seatD6);
        seatD6.setBounds(243, 144, 38, 29);
        pnlSeatMap.add(seatD7);
        seatD7.setBounds(286, 144, 38, 29);
        pnlSeatMap.add(seatD8);
        seatD8.setBounds(329, 144, 38, 29);
        pnlSeatMap.add(seatD9);
        seatD9.setBounds(372, 144, 38, 29);
        pnlSeatMap.add(seatD10);
        seatD10.setBounds(415, 144, 38, 29);
        pnlSeatMap.add(lblRow4);
        lblRow4.setBounds(4, 178, 21, 34);
        pnlSeatMap.add(seatE1);
        seatE1.setBounds(28, 178, 38, 29);
        pnlSeatMap.add(seatE2);
        seatE2.setBounds(71, 178, 38, 29);
        pnlSeatMap.add(seatE3);
        seatE3.setBounds(114, 178, 38, 29);
        pnlSeatMap.add(seatE4);
        seatE4.setBounds(157, 178, 38, 29);
        pnlSeatMap.add(seatE5);
        seatE5.setBounds(200, 178, 38, 29);
        pnlSeatMap.add(seatE6);
        seatE6.setBounds(243, 178, 38, 29);
        pnlSeatMap.add(seatE7);
        seatE7.setBounds(286, 178, 38, 29);
        pnlSeatMap.add(seatE8);
        seatE8.setBounds(329, 178, 38, 29);
        pnlSeatMap.add(seatE9);
        seatE9.setBounds(372, 178, 38, 29);
        pnlSeatMap.add(seatE10);
        seatE10.setBounds(415, 178, 38, 29);
        pnlSeatMap.add(lblRow5);
        lblRow5.setBounds(4, 212, 21, 34);
        pnlSeatMap.add(seatF1);
        seatF1.setBounds(28, 212, 38, 29);
        pnlSeatMap.add(seatF2);
        seatF2.setBounds(71, 212, 38, 29);
        pnlSeatMap.add(seatF3);
        seatF3.setBounds(114, 212, 38, 29);
        pnlSeatMap.add(seatF4);
        seatF4.setBounds(157, 212, 38, 29);
        pnlSeatMap.add(seatF5);
        seatF5.setBounds(200, 212, 38, 29);
        pnlSeatMap.add(seatF6);
        seatF6.setBounds(243, 212, 38, 29);
        pnlSeatMap.add(seatF7);
        seatF7.setBounds(286, 212, 38, 29);
        pnlSeatMap.add(seatF8);
        seatF8.setBounds(329, 212, 38, 29);
        pnlSeatMap.add(seatF9);
        seatF9.setBounds(372, 212, 38, 29);
        pnlSeatMap.add(seatF10);
        seatF10.setBounds(415, 212, 38, 29);
        getContentPane().add(radioCash);
        radioCash.setBounds(28, 468, 90, 29);
        getContentPane().add(radioCard);
        radioCard.setBounds(132, 468, 90, 29);
        getContentPane().add(lblTotal);
        lblTotal.setBounds(290, 468, 200, 29);
        getContentPane().add(btnSale);
        btnSale.setBounds(28, 513, 465, 36);
        getContentPane().add(pnlReservations);
        pnlReservations.setBounds(515, 65, 473, 520);
        pnlReservations.add(lblReservations);
        lblReservations.setBounds(15, 8, 440, 27);
        pnlReservations.add(txtSearch);
        txtSearch.setBounds(15, 48, 305, 34);
        pnlReservations.add(btnSearch);
        btnSearch.setBounds(330, 48, 128, 34);
        pnlReservations.add(lblSearch);
        lblSearch.setBounds(15, 32, 305, 16);
        pnlReservations.add(scrollTblReservations);
        scrollTblReservations.setBounds(15, 94, 443, 150);
        pnlReservations.add(lblVerify);
        lblVerify.setBounds(15, 252, 443, 30);
        pnlReservations.add(txtTicket);
        txtTicket.setBounds(15, 290, 443, 100);
        pnlReservations.add(btnVerify);
        btnVerify.setBounds(15, 405, 443, 35);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        LoginFrame login=new LoginFrame();
        login.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnSaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaleActionPerformed
        if (count==0) {
            JOptionPane.showMessageDialog(this,"Select a showtime and seats");
            return;
        }
        DefaultTableModel model=(DefaultTableModel)tblReservations.getModel();
        model.addRow(new Object[]{"BK002","Walk-in customer",selected});
        soldMovie=cmbMovie.getSelectedItem().toString();
        soldTime=cmbShow.getSelectedItem().toString();
        sold=true;
        btnSale.setEnabled(false);
        JOptionPane.showMessageDialog(this,"Sale completed. Booking code: BK002");
    }//GEN-LAST:event_btnSaleActionPerformed

    private void btnVerifyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerifyActionPerformed
        if (tblReservations.getSelectedRow()==-1) {
            JOptionPane.showMessageDialog(this,"Select a reservation");
            return;
        }
        int row=tblReservations.getSelectedRow();
        if ((row==0 && firstVerified) || (row==1 && secondVerified)) {
            JOptionPane.showMessageDialog(this,"Ticket is already used");
            return;
        }
        if (row==0) firstVerified=true;
        else secondVerified=true;
        showTicket(row);
        JOptionPane.showMessageDialog(this,"Ticket verified");
    }//GEN-LAST:event_btnVerifyActionPerformed

    private void movieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_movieActionPerformed

    }//GEN-LAST:event_movieActionPerformed

    private void radioCardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioCardActionPerformed

    }//GEN-LAST:event_radioCardActionPerformed

    private void radioCashActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioCashActionPerformed

    }//GEN-LAST:event_radioCashActionPerformed

    private void reservationMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reservationMouseClicked
        int row=tblReservations.getSelectedRow();
        if (row==-1) return;
        showTicket(row);
    }//GEN-LAST:event_reservationMouseClicked

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed
        for (int i=0;i<tblReservations.getRowCount();i++) {
            String id=tblReservations.getValueAt(i,0).toString();
            String name=tblReservations.getValueAt(i,1).toString();
            String search=txtSearch.getText().toLowerCase();
            if (id.toLowerCase().contains(search) || name.toLowerCase().contains(search)) {
                tblReservations.setRowSelectionInterval(i,i);
                showTicket(i);
                return;
            }
        }
        JOptionPane.showMessageDialog(this,"No reservation found");
    }//GEN-LAST:event_searchActionPerformed

    private void seatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_seatActionPerformed
        if (sold) {
            JToggleButton seat=(JToggleButton)evt.getSource();
            seat.setSelected(!seat.isSelected());
            return;
        }
        JToggleButton seat=(JToggleButton)evt.getSource();
        if (seat.isSelected()) {
            count=count+1;
            selected=selected+seat.getText()+" ";
            seat.setBackground(java.awt.Color.DARK_GRAY);
            seat.setForeground(java.awt.Color.WHITE);
        } else {
            count=count-1;
            selected=selected.replace(seat.getText()+" ","");
            seat.setBackground(java.awt.Color.WHITE);
            seat.setForeground(java.awt.Color.BLACK);
        }
        int price=7;
        if (cmbShow.getSelectedIndex()==2) price=8;
        int total=count*price;
        lblTotal.setText("Total: "+total+" JOD");
    }//GEN-LAST:event_seatActionPerformed

    private void showActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showActionPerformed
        if (lblTotal!=null) {
            int price=7;
            if (cmbShow.getSelectedIndex()==2) price=8;
            lblTotal.setText("Total: "+count*price+" JOD");
        }
    }//GEN-LAST:event_showActionPerformed


    private void showTicket(int row) {
        String movie="Interstellar";
        String time="20/12/2026 | 3:00 PM";
        String status="Valid";
        if (row==0 && firstVerified) status="Used";
        if (row==1) {
            movie=soldMovie;
            time=soldTime;
            if (secondVerified) status="Used";
        }
        txtTicket.setText("Movie: "+movie+"\nShowtime: "+time+"\nSeats: "+tblReservations.getValueAt(row,2)+"\nStatus: "+status);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup paymentGroup;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JButton btnLogout;
    private javax.swing.JLabel lblCreate;
    private javax.swing.JComboBox<String> cmbMovie;
    private javax.swing.JComboBox<String> cmbShow;
    private javax.swing.JPanel pnlSeatMap;
    private javax.swing.JLabel lblSeatMap;
    private javax.swing.JLabel lblRow0;
    private javax.swing.JToggleButton seatA1;
    private javax.swing.JToggleButton seatA2;
    private javax.swing.JToggleButton seatA3;
    private javax.swing.JToggleButton seatA4;
    private javax.swing.JToggleButton seatA5;
    private javax.swing.JToggleButton seatA6;
    private javax.swing.JToggleButton seatA7;
    private javax.swing.JToggleButton seatA8;
    private javax.swing.JToggleButton seatA9;
    private javax.swing.JToggleButton seatA10;
    private javax.swing.JLabel lblRow1;
    private javax.swing.JToggleButton seatB1;
    private javax.swing.JToggleButton seatB2;
    private javax.swing.JToggleButton seatB3;
    private javax.swing.JToggleButton seatB4;
    private javax.swing.JToggleButton seatB5;
    private javax.swing.JToggleButton seatB6;
    private javax.swing.JToggleButton seatB7;
    private javax.swing.JToggleButton seatB8;
    private javax.swing.JToggleButton seatB9;
    private javax.swing.JToggleButton seatB10;
    private javax.swing.JLabel lblRow2;
    private javax.swing.JToggleButton seatC1;
    private javax.swing.JToggleButton seatC2;
    private javax.swing.JToggleButton seatC3;
    private javax.swing.JToggleButton seatC4;
    private javax.swing.JToggleButton seatC5;
    private javax.swing.JToggleButton seatC6;
    private javax.swing.JToggleButton seatC7;
    private javax.swing.JToggleButton seatC8;
    private javax.swing.JToggleButton seatC9;
    private javax.swing.JToggleButton seatC10;
    private javax.swing.JLabel lblRow3;
    private javax.swing.JToggleButton seatD1;
    private javax.swing.JToggleButton seatD2;
    private javax.swing.JToggleButton seatD3;
    private javax.swing.JToggleButton seatD4;
    private javax.swing.JToggleButton seatD5;
    private javax.swing.JToggleButton seatD6;
    private javax.swing.JToggleButton seatD7;
    private javax.swing.JToggleButton seatD8;
    private javax.swing.JToggleButton seatD9;
    private javax.swing.JToggleButton seatD10;
    private javax.swing.JLabel lblRow4;
    private javax.swing.JToggleButton seatE1;
    private javax.swing.JToggleButton seatE2;
    private javax.swing.JToggleButton seatE3;
    private javax.swing.JToggleButton seatE4;
    private javax.swing.JToggleButton seatE5;
    private javax.swing.JToggleButton seatE6;
    private javax.swing.JToggleButton seatE7;
    private javax.swing.JToggleButton seatE8;
    private javax.swing.JToggleButton seatE9;
    private javax.swing.JToggleButton seatE10;
    private javax.swing.JLabel lblRow5;
    private javax.swing.JToggleButton seatF1;
    private javax.swing.JToggleButton seatF2;
    private javax.swing.JToggleButton seatF3;
    private javax.swing.JToggleButton seatF4;
    private javax.swing.JToggleButton seatF5;
    private javax.swing.JToggleButton seatF6;
    private javax.swing.JToggleButton seatF7;
    private javax.swing.JToggleButton seatF8;
    private javax.swing.JToggleButton seatF9;
    private javax.swing.JToggleButton seatF10;
    private javax.swing.JRadioButton radioCash;
    private javax.swing.JRadioButton radioCard;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JButton btnSale;
    private javax.swing.JPanel pnlReservations;
    private javax.swing.JLabel lblReservations;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JButton btnSearch;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JScrollPane scrollTblReservations;
    private javax.swing.JTable tblReservations;
    private javax.swing.JLabel lblVerify;
    private javax.swing.JTextArea txtTicket;
    private javax.swing.JButton btnVerify;
    // End of variables declaration//GEN-END:variables
}
