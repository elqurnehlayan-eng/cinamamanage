package cinemanage;

import javax.swing.*;
import java.awt.Color;

public class SeatsFrame extends javax.swing.JFrame {
    private int count=0;
    private String selected="";
    private String movie="Interstellar";
    private String time="3:00 PM";
    private boolean confirmed=false;

    public SeatsFrame() {
        initComponents();
        getContentPane().setBackground(java.awt.Color.WHITE);
        setSize(1016, 650);
        setLocationRelativeTo(null);
        seatC3.setEnabled(false);
        seatC3.setBackground(Color.GRAY);
        seatC4.setEnabled(false);
        seatC4.setBackground(Color.GRAY);
        seatD6.setEnabled(false);
        seatD6.setBackground(Color.GRAY);
        seatE2.setEnabled(false);
        seatE2.setBackground(Color.GRAY);
        lblUser.setText("Customer");
        updateSummary();
        txtCard.setEnabled(false);
        txtExpiry.setEnabled(false);
        txtCVV.setEnabled(false);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        paymentGroup = new javax.swing.ButtonGroup();
        pnlHeader = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        btnMovies = new javax.swing.JButton();
        btnBookings = new javax.swing.JButton();
        lblUser = new javax.swing.JLabel();
        lblSelect = new javax.swing.JLabel();
        lblScreen = new javax.swing.JLabel();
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
        lblLegend0 = new javax.swing.JLabel();
        lblLegend1 = new javax.swing.JLabel();
        lblLegend2 = new javax.swing.JLabel();
        pnlPayment = new javax.swing.JPanel();
        lblSummary = new javax.swing.JLabel();
        txtSummary = new javax.swing.JTextArea();
        lblPay = new javax.swing.JLabel();
        radioCash = new javax.swing.JRadioButton();
        radioCard = new javax.swing.JRadioButton();
        lblCard = new javax.swing.JLabel();
        txtCard = new javax.swing.JTextField();
        lblExpiry = new javax.swing.JLabel();
        txtExpiry = new javax.swing.JTextField();
        lblCVV = new javax.swing.JLabel();
        txtCVV = new javax.swing.JTextField();
        lblNote = new javax.swing.JLabel();
        btnConfirm = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CineManage - Seats & Payment");
        setResizable(false);
        getContentPane().setLayout(null);
        pnlHeader.setBackground(new java.awt.Color(31, 41, 55));
        pnlHeader.setLayout(null);
        lblHeader.setText("CineManage");
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setFont(new java.awt.Font("Dialog", 1, 15));
        btnMovies.setText("Movies");
        btnMovies.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnMovies.setBackground(new java.awt.Color(31, 41, 55));
        btnMovies.setForeground(new java.awt.Color(255, 255, 255));
        btnMovies.setOpaque(true);
        btnMovies.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMoviesActionPerformed(evt);
            }
        });
        btnBookings.setText("My Bookings");
        btnBookings.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnBookings.setBackground(new java.awt.Color(31, 41, 55));
        btnBookings.setForeground(new java.awt.Color(255, 255, 255));
        btnBookings.setOpaque(true);
        btnBookings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBookingsActionPerformed(evt);
            }
        });
        lblUser.setText("[User name]");
        lblUser.setForeground(new java.awt.Color(255, 255, 255));
        lblUser.setHorizontalAlignment(0);
        lblSelect.setText("Select your seats");
        lblSelect.setFont(new java.awt.Font("Dialog", 1, 15));
        lblScreen.setText("SCREEN");
        lblScreen.setBackground(new java.awt.Color(209, 213, 219));
        lblScreen.setOpaque(true);
        lblScreen.setHorizontalAlignment(0);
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
        lblLegend0.setText("  Available");
        lblLegend0.setBackground(new java.awt.Color(255, 255, 255));
        lblLegend0.setForeground(new java.awt.Color(31, 41, 55));
        lblLegend0.setOpaque(true);
        lblLegend0.setHorizontalAlignment(0);
        lblLegend1.setText("  Selected");
        lblLegend1.setBackground(new java.awt.Color(31, 41, 55));
        lblLegend1.setForeground(new java.awt.Color(255, 255, 255));
        lblLegend1.setOpaque(true);
        lblLegend1.setHorizontalAlignment(0);
        lblLegend2.setText("  Booked");
        lblLegend2.setBackground(new java.awt.Color(107, 114, 128));
        lblLegend2.setForeground(new java.awt.Color(255, 255, 255));
        lblLegend2.setOpaque(true);
        lblLegend2.setHorizontalAlignment(0);
        pnlPayment.setBackground(new java.awt.Color(243, 244, 246));
        pnlPayment.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlPayment.setLayout(null);
        lblSummary.setText("Booking summary");
        lblSummary.setFont(new java.awt.Font("Dialog", 1, 15));
        txtSummary.setText("");
        txtSummary.setEditable(false);
        lblPay.setText("Payment (simulated)");
        lblPay.setFont(new java.awt.Font("Dialog", 1, 15));
        radioCash.setText("Cash");
        radioCash.setSelected(true);
        paymentGroup.add(radioCash);
        radioCash.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                paymentActionPerformed(evt);
            }
        });
        radioCard.setText("Card");
        paymentGroup.add(radioCard);
        radioCard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                paymentActionPerformed(evt);
            }
        });
        lblCard.setText("Card number");
        txtCard.setText("");
        lblExpiry.setText("MM/YY");
        txtExpiry.setText("");
        lblCVV.setText("CVV");
        txtCVV.setText("");
        lblNote.setText("No real transaction is performed.");
        btnConfirm.setText("Confirm booking");
        btnConfirm.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnConfirm.setBackground(new java.awt.Color(31, 41, 55));
        btnConfirm.setForeground(new java.awt.Color(255, 255, 255));
        btnConfirm.setOpaque(true);
        btnConfirm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmActionPerformed(evt);
            }
        });
        getContentPane().add(pnlHeader);
        pnlHeader.setBounds(12, 12, 976, 45);
        pnlHeader.add(lblHeader);
        lblHeader.setBounds(16, 0, 270, 45);
        pnlHeader.add(btnMovies);
        btnMovies.setBounds(670, 8, 85, 29);
        pnlHeader.add(btnBookings);
        btnBookings.setBounds(758, 8, 110, 29);
        pnlHeader.add(lblUser);
        lblUser.setBounds(875, 0, 95, 45);
        getContentPane().add(lblSelect);
        lblSelect.setBounds(40, 73, 560, 28);
        getContentPane().add(lblScreen);
        lblScreen.setBounds(40, 110, 590, 31);
        getContentPane().add(lblRow0);
        lblRow0.setBounds(41, 160, 21, 44);
        getContentPane().add(seatA1);
        seatA1.setBounds(65, 160, 51, 39);
        getContentPane().add(seatA2);
        seatA2.setBounds(121, 160, 51, 39);
        getContentPane().add(seatA3);
        seatA3.setBounds(177, 160, 51, 39);
        getContentPane().add(seatA4);
        seatA4.setBounds(233, 160, 51, 39);
        getContentPane().add(seatA5);
        seatA5.setBounds(289, 160, 51, 39);
        getContentPane().add(seatA6);
        seatA6.setBounds(345, 160, 51, 39);
        getContentPane().add(seatA7);
        seatA7.setBounds(401, 160, 51, 39);
        getContentPane().add(seatA8);
        seatA8.setBounds(457, 160, 51, 39);
        getContentPane().add(seatA9);
        seatA9.setBounds(513, 160, 51, 39);
        getContentPane().add(seatA10);
        seatA10.setBounds(569, 160, 51, 39);
        getContentPane().add(lblRow1);
        lblRow1.setBounds(41, 204, 21, 44);
        getContentPane().add(seatB1);
        seatB1.setBounds(65, 204, 51, 39);
        getContentPane().add(seatB2);
        seatB2.setBounds(121, 204, 51, 39);
        getContentPane().add(seatB3);
        seatB3.setBounds(177, 204, 51, 39);
        getContentPane().add(seatB4);
        seatB4.setBounds(233, 204, 51, 39);
        getContentPane().add(seatB5);
        seatB5.setBounds(289, 204, 51, 39);
        getContentPane().add(seatB6);
        seatB6.setBounds(345, 204, 51, 39);
        getContentPane().add(seatB7);
        seatB7.setBounds(401, 204, 51, 39);
        getContentPane().add(seatB8);
        seatB8.setBounds(457, 204, 51, 39);
        getContentPane().add(seatB9);
        seatB9.setBounds(513, 204, 51, 39);
        getContentPane().add(seatB10);
        seatB10.setBounds(569, 204, 51, 39);
        getContentPane().add(lblRow2);
        lblRow2.setBounds(41, 248, 21, 44);
        getContentPane().add(seatC1);
        seatC1.setBounds(65, 248, 51, 39);
        getContentPane().add(seatC2);
        seatC2.setBounds(121, 248, 51, 39);
        getContentPane().add(seatC3);
        seatC3.setBounds(177, 248, 51, 39);
        getContentPane().add(seatC4);
        seatC4.setBounds(233, 248, 51, 39);
        getContentPane().add(seatC5);
        seatC5.setBounds(289, 248, 51, 39);
        getContentPane().add(seatC6);
        seatC6.setBounds(345, 248, 51, 39);
        getContentPane().add(seatC7);
        seatC7.setBounds(401, 248, 51, 39);
        getContentPane().add(seatC8);
        seatC8.setBounds(457, 248, 51, 39);
        getContentPane().add(seatC9);
        seatC9.setBounds(513, 248, 51, 39);
        getContentPane().add(seatC10);
        seatC10.setBounds(569, 248, 51, 39);
        getContentPane().add(lblRow3);
        lblRow3.setBounds(41, 292, 21, 44);
        getContentPane().add(seatD1);
        seatD1.setBounds(65, 292, 51, 39);
        getContentPane().add(seatD2);
        seatD2.setBounds(121, 292, 51, 39);
        getContentPane().add(seatD3);
        seatD3.setBounds(177, 292, 51, 39);
        getContentPane().add(seatD4);
        seatD4.setBounds(233, 292, 51, 39);
        getContentPane().add(seatD5);
        seatD5.setBounds(289, 292, 51, 39);
        getContentPane().add(seatD6);
        seatD6.setBounds(345, 292, 51, 39);
        getContentPane().add(seatD7);
        seatD7.setBounds(401, 292, 51, 39);
        getContentPane().add(seatD8);
        seatD8.setBounds(457, 292, 51, 39);
        getContentPane().add(seatD9);
        seatD9.setBounds(513, 292, 51, 39);
        getContentPane().add(seatD10);
        seatD10.setBounds(569, 292, 51, 39);
        getContentPane().add(lblRow4);
        lblRow4.setBounds(41, 336, 21, 44);
        getContentPane().add(seatE1);
        seatE1.setBounds(65, 336, 51, 39);
        getContentPane().add(seatE2);
        seatE2.setBounds(121, 336, 51, 39);
        getContentPane().add(seatE3);
        seatE3.setBounds(177, 336, 51, 39);
        getContentPane().add(seatE4);
        seatE4.setBounds(233, 336, 51, 39);
        getContentPane().add(seatE5);
        seatE5.setBounds(289, 336, 51, 39);
        getContentPane().add(seatE6);
        seatE6.setBounds(345, 336, 51, 39);
        getContentPane().add(seatE7);
        seatE7.setBounds(401, 336, 51, 39);
        getContentPane().add(seatE8);
        seatE8.setBounds(457, 336, 51, 39);
        getContentPane().add(seatE9);
        seatE9.setBounds(513, 336, 51, 39);
        getContentPane().add(seatE10);
        seatE10.setBounds(569, 336, 51, 39);
        getContentPane().add(lblRow5);
        lblRow5.setBounds(41, 380, 21, 44);
        getContentPane().add(seatF1);
        seatF1.setBounds(65, 380, 51, 39);
        getContentPane().add(seatF2);
        seatF2.setBounds(121, 380, 51, 39);
        getContentPane().add(seatF3);
        seatF3.setBounds(177, 380, 51, 39);
        getContentPane().add(seatF4);
        seatF4.setBounds(233, 380, 51, 39);
        getContentPane().add(seatF5);
        seatF5.setBounds(289, 380, 51, 39);
        getContentPane().add(seatF6);
        seatF6.setBounds(345, 380, 51, 39);
        getContentPane().add(seatF7);
        seatF7.setBounds(401, 380, 51, 39);
        getContentPane().add(seatF8);
        seatF8.setBounds(457, 380, 51, 39);
        getContentPane().add(seatF9);
        seatF9.setBounds(513, 380, 51, 39);
        getContentPane().add(seatF10);
        seatF10.setBounds(569, 380, 51, 39);
        getContentPane().add(lblLegend0);
        lblLegend0.setBounds(75, 445, 125, 29);
        getContentPane().add(lblLegend1);
        lblLegend1.setBounds(225, 445, 125, 29);
        getContentPane().add(lblLegend2);
        lblLegend2.setBounds(375, 445, 125, 29);
        getContentPane().add(pnlPayment);
        pnlPayment.setBounds(665, 65, 323, 520);
        pnlPayment.add(lblSummary);
        lblSummary.setBounds(15, 8, 285, 29);
        pnlPayment.add(txtSummary);
        txtSummary.setBounds(15, 45, 293, 115);
        pnlPayment.add(lblPay);
        lblPay.setBounds(15, 175, 285, 25);
        pnlPayment.add(radioCash);
        radioCash.setBounds(15, 205, 92, 29);
        pnlPayment.add(radioCard);
        radioCard.setBounds(115, 205, 92, 29);
        pnlPayment.add(lblCard);
        lblCard.setBounds(15, 245, 293, 18);
        pnlPayment.add(txtCard);
        txtCard.setBounds(15, 265, 293, 30);
        pnlPayment.add(lblExpiry);
        lblExpiry.setBounds(15, 300, 140, 18);
        pnlPayment.add(txtExpiry);
        txtExpiry.setBounds(15, 320, 140, 30);
        pnlPayment.add(lblCVV);
        lblCVV.setBounds(168, 300, 140, 18);
        pnlPayment.add(txtCVV);
        txtCVV.setBounds(168, 320, 140, 30);
        pnlPayment.add(lblNote);
        lblNote.setBounds(15, 365, 290, 25);
        pnlPayment.add(btnConfirm);
        btnConfirm.setBounds(15, 400, 293, 36);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBookingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookingsActionPerformed
        if (confirmed) JOptionPane.showMessageDialog(this,"Booking code: BK002");
        else JOptionPane.showMessageDialog(this,"No bookings yet.");
    }//GEN-LAST:event_btnBookingsActionPerformed

    private void btnConfirmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmActionPerformed
        if (count==0) {
            JOptionPane.showMessageDialog(this,"Select seats first");
            return;
        }
        if (radioCard.isSelected() && (txtCard.getText().isEmpty() || txtExpiry.getText().isEmpty() || txtCVV.getText().isEmpty())) {
            JOptionPane.showMessageDialog(this,"Enter demo card details");
            return;
        }
        confirmed=true;
        btnConfirm.setEnabled(false);
        JOptionPane.showMessageDialog(this,"Booking confirmed! Booking code: BK002");
    }//GEN-LAST:event_btnConfirmActionPerformed

    private void btnMoviesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMoviesActionPerformed
        BrowseMoviesFrame movies=new BrowseMoviesFrame();
        movies.setUser(lblUser.getText());
        movies.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btnMoviesActionPerformed

    private void paymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_paymentActionPerformed
        txtCard.setEnabled(radioCard.isSelected());
        txtExpiry.setEnabled(radioCard.isSelected());
        txtCVV.setEnabled(radioCard.isSelected());
    }//GEN-LAST:event_paymentActionPerformed

    private void seatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_seatActionPerformed
        if (confirmed) {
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
        updateSummary();
    }//GEN-LAST:event_seatActionPerformed

    public void setBookingDetails(String name,String showtime,String user) {
        movie=name;
        time=showtime;
        lblUser.setText(user);
        updateSummary();
    }

    private void updateSummary() {
        int price=7;
        if (time.equals("9:00 PM")) price=8;
        int total=count*price;
        txtSummary.setText(movie+"\nHall 1 | 20/12/2026 | "+time+"\nSeats: "+selected+"\nTotal: "+total+" JOD");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup paymentGroup;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JButton btnMovies;
    private javax.swing.JButton btnBookings;
    private javax.swing.JLabel lblUser;
    private javax.swing.JLabel lblSelect;
    private javax.swing.JLabel lblScreen;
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
    private javax.swing.JLabel lblLegend0;
    private javax.swing.JLabel lblLegend1;
    private javax.swing.JLabel lblLegend2;
    private javax.swing.JPanel pnlPayment;
    private javax.swing.JLabel lblSummary;
    private javax.swing.JTextArea txtSummary;
    private javax.swing.JLabel lblPay;
    private javax.swing.JRadioButton radioCash;
    private javax.swing.JRadioButton radioCard;
    private javax.swing.JLabel lblCard;
    private javax.swing.JTextField txtCard;
    private javax.swing.JLabel lblExpiry;
    private javax.swing.JTextField txtExpiry;
    private javax.swing.JLabel lblCVV;
    private javax.swing.JTextField txtCVV;
    private javax.swing.JLabel lblNote;
    private javax.swing.JButton btnConfirm;
    // End of variables declaration//GEN-END:variables
}
