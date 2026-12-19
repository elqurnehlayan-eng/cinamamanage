package cinemanage;

import javax.swing.*;

public class BrowseMoviesFrame extends javax.swing.JFrame {
    private String movie="Interstellar";
    private String time="";
    private boolean comingSoon=false;

    public BrowseMoviesFrame() {
        initComponents();
        getContentPane().setBackground(java.awt.Color.WHITE);
        setSize(1016, 650);
        setLocationRelativeTo(null);
        txtDetails.setLineWrap(true);
        txtDetails.setWrapStyleWord(true);
        lblUser.setText("Customer");
        showNowShowing();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        pnlHeader = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        btnMovies = new javax.swing.JButton();
        btnBookings = new javax.swing.JButton();
        lblUser = new javax.swing.JLabel();
        btnNow = new javax.swing.JButton();
        btnSoon = new javax.swing.JButton();
        txtSearch = new javax.swing.JTextField();
        cmbCategory = new javax.swing.JComboBox<>();
        pnlMovie0 = new javax.swing.JPanel();
        lblPoster0 = new javax.swing.JLabel();
        lblMovie0 = new javax.swing.JLabel();
        lblInfo0 = new javax.swing.JLabel();
        btnBook0 = new javax.swing.JButton();
        pnlMovie1 = new javax.swing.JPanel();
        lblPoster1 = new javax.swing.JLabel();
        lblMovie1 = new javax.swing.JLabel();
        lblInfo1 = new javax.swing.JLabel();
        btnBook1 = new javax.swing.JButton();
        pnlMovie2 = new javax.swing.JPanel();
        lblPoster2 = new javax.swing.JLabel();
        lblMovie2 = new javax.swing.JLabel();
        lblInfo2 = new javax.swing.JLabel();
        btnBook2 = new javax.swing.JButton();
        pnlMovie3 = new javax.swing.JPanel();
        lblPoster3 = new javax.swing.JLabel();
        lblMovie3 = new javax.swing.JLabel();
        lblInfo3 = new javax.swing.JLabel();
        btnBook3 = new javax.swing.JButton();
        pnlMovie4 = new javax.swing.JPanel();
        lblPoster4 = new javax.swing.JLabel();
        lblMovie4 = new javax.swing.JLabel();
        lblInfo4 = new javax.swing.JLabel();
        btnBook4 = new javax.swing.JButton();
        pnlMovie5 = new javax.swing.JPanel();
        lblPoster5 = new javax.swing.JLabel();
        lblMovie5 = new javax.swing.JLabel();
        lblInfo5 = new javax.swing.JLabel();
        btnBook5 = new javax.swing.JButton();
        pnlDetails = new javax.swing.JPanel();
        lblDetails = new javax.swing.JLabel();
        lblPreview = new javax.swing.JLabel();
        btnTrailer = new javax.swing.JButton();
        txtDetails = new javax.swing.JTextArea();
        lblTimes = new javax.swing.JLabel();
        btnTime0 = new javax.swing.JButton();
        btnTime1 = new javax.swing.JButton();
        btnTime2 = new javax.swing.JButton();
        btnSeats = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CineManage - Browse Movies");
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
        btnNow.setText("Now Showing");
        btnNow.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnNow.setBackground(new java.awt.Color(31, 41, 55));
        btnNow.setForeground(new java.awt.Color(255, 255, 255));
        btnNow.setOpaque(true);
        btnNow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNowActionPerformed(evt);
            }
        });
        btnSoon.setText("Coming Soon");
        btnSoon.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnSoon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSoonActionPerformed(evt);
            }
        });
        txtSearch.setText("");
        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchActionPerformed(evt);
            }
        });
        cmbCategory.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"All", "Action", "Sci-Fi", "Romance", "Animation", "Horror", "Comedy", "Drama"}));
        cmbCategory.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchActionPerformed(evt);
            }
        });
        pnlMovie0.setBackground(new java.awt.Color(243, 244, 246));
        pnlMovie0.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlMovie0.setLayout(null);
        lblPoster0.setText("Poster");
        lblPoster0.setBackground(new java.awt.Color(209, 213, 219));
        lblPoster0.setOpaque(true);
        lblPoster0.setHorizontalAlignment(0);
        lblMovie0.setText("[Movie title]");
        lblMovie0.setFont(new java.awt.Font("Dialog", 1, 15));
        lblInfo0.setText("[Category] · [Duration]");
        btnBook0.setText("Book");
        btnBook0.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnBook0.setBackground(new java.awt.Color(31, 41, 55));
        btnBook0.setForeground(new java.awt.Color(255, 255, 255));
        btnBook0.setOpaque(true);
        btnBook0.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseMovieActionPerformed(evt);
            }
        });
        pnlMovie1.setBackground(new java.awt.Color(243, 244, 246));
        pnlMovie1.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlMovie1.setLayout(null);
        lblPoster1.setText("Poster");
        lblPoster1.setBackground(new java.awt.Color(209, 213, 219));
        lblPoster1.setOpaque(true);
        lblPoster1.setHorizontalAlignment(0);
        lblMovie1.setText("[Movie title]");
        lblMovie1.setFont(new java.awt.Font("Dialog", 1, 15));
        lblInfo1.setText("[Category] · [Duration]");
        btnBook1.setText("Book");
        btnBook1.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnBook1.setBackground(new java.awt.Color(31, 41, 55));
        btnBook1.setForeground(new java.awt.Color(255, 255, 255));
        btnBook1.setOpaque(true);
        btnBook1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseMovieActionPerformed(evt);
            }
        });
        pnlMovie2.setBackground(new java.awt.Color(243, 244, 246));
        pnlMovie2.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlMovie2.setLayout(null);
        lblPoster2.setText("Poster");
        lblPoster2.setBackground(new java.awt.Color(209, 213, 219));
        lblPoster2.setOpaque(true);
        lblPoster2.setHorizontalAlignment(0);
        lblMovie2.setText("[Movie title]");
        lblMovie2.setFont(new java.awt.Font("Dialog", 1, 15));
        lblInfo2.setText("[Category] · [Duration]");
        btnBook2.setText("Book");
        btnBook2.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnBook2.setBackground(new java.awt.Color(31, 41, 55));
        btnBook2.setForeground(new java.awt.Color(255, 255, 255));
        btnBook2.setOpaque(true);
        btnBook2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseMovieActionPerformed(evt);
            }
        });
        pnlMovie3.setBackground(new java.awt.Color(243, 244, 246));
        pnlMovie3.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlMovie3.setLayout(null);
        lblPoster3.setText("Poster");
        lblPoster3.setBackground(new java.awt.Color(209, 213, 219));
        lblPoster3.setOpaque(true);
        lblPoster3.setHorizontalAlignment(0);
        lblMovie3.setText("[Movie title]");
        lblMovie3.setFont(new java.awt.Font("Dialog", 1, 15));
        lblInfo3.setText("[Category] · [Duration]");
        btnBook3.setText("Book");
        btnBook3.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnBook3.setBackground(new java.awt.Color(31, 41, 55));
        btnBook3.setForeground(new java.awt.Color(255, 255, 255));
        btnBook3.setOpaque(true);
        btnBook3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseMovieActionPerformed(evt);
            }
        });
        pnlMovie4.setBackground(new java.awt.Color(243, 244, 246));
        pnlMovie4.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlMovie4.setLayout(null);
        lblPoster4.setText("Poster");
        lblPoster4.setBackground(new java.awt.Color(209, 213, 219));
        lblPoster4.setOpaque(true);
        lblPoster4.setHorizontalAlignment(0);
        lblMovie4.setText("[Movie title]");
        lblMovie4.setFont(new java.awt.Font("Dialog", 1, 15));
        lblInfo4.setText("[Category] · [Duration]");
        btnBook4.setText("Book");
        btnBook4.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnBook4.setBackground(new java.awt.Color(31, 41, 55));
        btnBook4.setForeground(new java.awt.Color(255, 255, 255));
        btnBook4.setOpaque(true);
        btnBook4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseMovieActionPerformed(evt);
            }
        });
        pnlMovie5.setBackground(new java.awt.Color(243, 244, 246));
        pnlMovie5.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlMovie5.setLayout(null);
        lblPoster5.setText("Poster");
        lblPoster5.setBackground(new java.awt.Color(209, 213, 219));
        lblPoster5.setOpaque(true);
        lblPoster5.setHorizontalAlignment(0);
        lblMovie5.setText("[Movie title]");
        lblMovie5.setFont(new java.awt.Font("Dialog", 1, 15));
        lblInfo5.setText("[Category] · [Duration]");
        btnBook5.setText("Book");
        btnBook5.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnBook5.setBackground(new java.awt.Color(31, 41, 55));
        btnBook5.setForeground(new java.awt.Color(255, 255, 255));
        btnBook5.setOpaque(true);
        btnBook5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseMovieActionPerformed(evt);
            }
        });
        pnlDetails.setBackground(new java.awt.Color(243, 244, 246));
        pnlDetails.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlDetails.setLayout(null);
        lblDetails.setText("Movie details");
        lblDetails.setFont(new java.awt.Font("Dialog", 1, 15));
        lblPreview.setText("Poster / Trailer preview");
        lblPreview.setBackground(new java.awt.Color(209, 213, 219));
        lblPreview.setOpaque(true);
        lblPreview.setHorizontalAlignment(0);
        btnTrailer.setText("Watch trailer");
        btnTrailer.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnTrailer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTrailerActionPerformed(evt);
            }
        });
        txtDetails.setText("[Synopsis, cast, rating]");
        txtDetails.setEditable(false);
        lblTimes.setText("Showtimes");
        lblTimes.setFont(new java.awt.Font("Dialog", 1, 15));
        btnTime0.setText("[Time]");
        btnTime0.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnTime0.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseTimeActionPerformed(evt);
            }
        });
        btnTime1.setText("[Time]");
        btnTime1.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnTime1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseTimeActionPerformed(evt);
            }
        });
        btnTime2.setText("[Time]");
        btnTime2.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnTime2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseTimeActionPerformed(evt);
            }
        });
        btnSeats.setText("Select seats");
        btnSeats.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnSeats.setBackground(new java.awt.Color(31, 41, 55));
        btnSeats.setForeground(new java.awt.Color(255, 255, 255));
        btnSeats.setOpaque(true);
        btnSeats.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSeatsActionPerformed(evt);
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
        getContentPane().add(btnNow);
        btnNow.setBounds(25, 72, 115, 32);
        getContentPane().add(btnSoon);
        btnSoon.setBounds(148, 72, 115, 32);
        getContentPane().add(txtSearch);
        txtSearch.setBounds(365, 72, 170, 32);
        getContentPane().add(cmbCategory);
        cmbCategory.setBounds(545, 72, 118, 32);
        getContentPane().add(pnlMovie0);
        pnlMovie0.setBounds(25, 117, 205, 204);
        pnlMovie0.add(lblPoster0);
        lblPoster0.setBounds(8, 8, 189, 112);
        pnlMovie0.add(lblMovie0);
        lblMovie0.setBounds(8, 125, 189, 20);
        pnlMovie0.add(lblInfo0);
        lblInfo0.setBounds(8, 148, 189, 18);
        pnlMovie0.add(btnBook0);
        btnBook0.setBounds(8, 169, 189, 27);
        getContentPane().add(pnlMovie1);
        pnlMovie1.setBounds(242, 117, 205, 204);
        pnlMovie1.add(lblPoster1);
        lblPoster1.setBounds(8, 8, 189, 112);
        pnlMovie1.add(lblMovie1);
        lblMovie1.setBounds(8, 125, 189, 20);
        pnlMovie1.add(lblInfo1);
        lblInfo1.setBounds(8, 148, 189, 18);
        pnlMovie1.add(btnBook1);
        btnBook1.setBounds(8, 169, 189, 27);
        getContentPane().add(pnlMovie2);
        pnlMovie2.setBounds(459, 117, 205, 204);
        pnlMovie2.add(lblPoster2);
        lblPoster2.setBounds(8, 8, 189, 112);
        pnlMovie2.add(lblMovie2);
        lblMovie2.setBounds(8, 125, 189, 20);
        pnlMovie2.add(lblInfo2);
        lblInfo2.setBounds(8, 148, 189, 18);
        pnlMovie2.add(btnBook2);
        btnBook2.setBounds(8, 169, 189, 27);
        getContentPane().add(pnlMovie3);
        pnlMovie3.setBounds(25, 332, 205, 204);
        pnlMovie3.add(lblPoster3);
        lblPoster3.setBounds(8, 8, 189, 112);
        pnlMovie3.add(lblMovie3);
        lblMovie3.setBounds(8, 125, 189, 20);
        pnlMovie3.add(lblInfo3);
        lblInfo3.setBounds(8, 148, 189, 18);
        pnlMovie3.add(btnBook3);
        btnBook3.setBounds(8, 169, 189, 27);
        getContentPane().add(pnlMovie4);
        pnlMovie4.setBounds(242, 332, 205, 204);
        pnlMovie4.add(lblPoster4);
        lblPoster4.setBounds(8, 8, 189, 112);
        pnlMovie4.add(lblMovie4);
        lblMovie4.setBounds(8, 125, 189, 20);
        pnlMovie4.add(lblInfo4);
        lblInfo4.setBounds(8, 148, 189, 18);
        pnlMovie4.add(btnBook4);
        btnBook4.setBounds(8, 169, 189, 27);
        getContentPane().add(pnlMovie5);
        pnlMovie5.setBounds(459, 332, 205, 204);
        pnlMovie5.add(lblPoster5);
        lblPoster5.setBounds(8, 8, 189, 112);
        pnlMovie5.add(lblMovie5);
        lblMovie5.setBounds(8, 125, 189, 20);
        pnlMovie5.add(lblInfo5);
        lblInfo5.setBounds(8, 148, 189, 18);
        pnlMovie5.add(btnBook5);
        btnBook5.setBounds(8, 169, 189, 27);
        getContentPane().add(pnlDetails);
        pnlDetails.setBounds(680, 65, 308, 520);
        pnlDetails.add(lblDetails);
        lblDetails.setBounds(15, 8, 280, 30);
        pnlDetails.add(lblPreview);
        lblPreview.setBounds(15, 48, 278, 125);
        pnlDetails.add(btnTrailer);
        btnTrailer.setBounds(15, 181, 278, 30);
        pnlDetails.add(txtDetails);
        txtDetails.setBounds(15, 220, 278, 90);
        pnlDetails.add(lblTimes);
        lblTimes.setBounds(15, 316, 278, 23);
        pnlDetails.add(btnTime0);
        btnTime0.setBounds(15, 345, 89, 32);
        pnlDetails.add(btnTime1);
        btnTime1.setBounds(109, 345, 89, 32);
        pnlDetails.add(btnTime2);
        btnTime2.setBounds(203, 345, 89, 32);
        pnlDetails.add(btnSeats);
        btnSeats.setBounds(15, 392, 278, 35);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBookingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookingsActionPerformed
        JOptionPane.showMessageDialog(this, "No bookings yet (demo).");
    }//GEN-LAST:event_btnBookingsActionPerformed

    private void btnMoviesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMoviesActionPerformed
        showNowShowing();
    }//GEN-LAST:event_btnMoviesActionPerformed

    private void btnNowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNowActionPerformed
        showNowShowing();
    }//GEN-LAST:event_btnNowActionPerformed

    private void btnSeatsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSeatsActionPerformed
        if (time.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Select a showtime first");
            return;
        }
        SeatsFrame seats=new SeatsFrame();
        seats.setBookingDetails(movie,time,lblUser.getText());
        seats.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btnSeatsActionPerformed

    private void btnSoonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSoonActionPerformed
        comingSoon=true;
        time="";
        movie="Upcoming Movie";
        lblMovie0.setText(movie);
        lblInfo0.setText("Drama");
        pnlMovie0.setVisible(true);
        btnBook0.setEnabled(false);
        pnlMovie1.setVisible(false);
        pnlMovie2.setVisible(false);
        pnlMovie3.setVisible(false);
        pnlMovie4.setVisible(false);
        pnlMovie5.setVisible(false);
        lblPreview.setText(movie);
        txtDetails.setText("A new movie coming soon.");
        btnTime0.setEnabled(false);
        btnTime1.setEnabled(false);
        btnTime2.setEnabled(false);
        btnSeats.setEnabled(false);
    }//GEN-LAST:event_btnSoonActionPerformed

    private void btnTrailerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTrailerActionPerformed
        JOptionPane.showMessageDialog(this, "Trailer preview (demo)");
    }//GEN-LAST:event_btnTrailerActionPerformed

    private void chooseMovieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chooseMovieActionPerformed
        if (evt.getSource()==btnBook0) showMovie("Interstellar");
        else if (evt.getSource()==btnBook1) showMovie("The Batman");
        else if (evt.getSource()==btnBook2) showMovie("Titanic");
        else if (evt.getSource()==btnBook3) showMovie("Inside Out");
        else if (evt.getSource()==btnBook4) showMovie("The Dark Knight");
        else if (evt.getSource()==btnBook5) showMovie("The Conjuring");
    }//GEN-LAST:event_chooseMovieActionPerformed

    private void chooseTimeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chooseTimeActionPerformed
        if (evt.getSource()==btnTime0) time=btnTime0.getText();
        else if (evt.getSource()==btnTime1) time=btnTime1.getText();
        else if (evt.getSource()==btnTime2) time=btnTime2.getText();
        JOptionPane.showMessageDialog(this,"Selected time: "+time);
    }//GEN-LAST:event_chooseTimeActionPerformed

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed
        if (!comingSoon) {
            pnlMovie0.setVisible(matches(lblMovie0.getText(),lblInfo0.getText()));
            pnlMovie1.setVisible(matches(lblMovie1.getText(),lblInfo1.getText()));
            pnlMovie2.setVisible(matches(lblMovie2.getText(),lblInfo2.getText()));
            pnlMovie3.setVisible(matches(lblMovie3.getText(),lblInfo3.getText()));
            pnlMovie4.setVisible(matches(lblMovie4.getText(),lblInfo4.getText()));
            pnlMovie5.setVisible(matches(lblMovie5.getText(),lblInfo5.getText()));
        } else {
            pnlMovie0.setVisible(matches(lblMovie0.getText(),lblInfo0.getText()));
        }
    }//GEN-LAST:event_searchActionPerformed

    public void setUser(String name) {
        lblUser.setText(name);
    }

    private void showNowShowing() {
        comingSoon=false;
        pnlMovie0.setVisible(true);
        lblMovie0.setText("Interstellar");
        lblInfo0.setText("Sci-Fi | 169 min.");
        btnBook0.setEnabled(true);
        pnlMovie1.setVisible(true);
        lblMovie1.setText("The Batman");
        lblInfo1.setText("Action | 176 min.");
        btnBook1.setEnabled(true);
        pnlMovie2.setVisible(true);
        lblMovie2.setText("Titanic");
        lblInfo2.setText("Romance | 194 min.");
        btnBook2.setEnabled(true);
        pnlMovie3.setVisible(true);
        lblMovie3.setText("Inside Out");
        lblInfo3.setText("Animation | 95 min.");
        btnBook3.setEnabled(true);
        pnlMovie4.setVisible(true);
        lblMovie4.setText("The Dark Knight");
        lblInfo4.setText("Action | 152 min.");
        btnBook4.setEnabled(true);
        pnlMovie5.setVisible(true);
        lblMovie5.setText("The Conjuring");
        lblInfo5.setText("Horror | 112 min.");
        btnBook5.setEnabled(true);
        showMovie("Interstellar");
    }

    private boolean matches(String title,String info) {
        String search=txtSearch.getText().toLowerCase();
        String category=cmbCategory.getSelectedItem().toString();
        return title.toLowerCase().contains(search) && (category.equals("All") || info.startsWith(category));
    }

    private void showMovie(String title) {
        movie=title;
        time="";
        lblPreview.setText(title);
        if (title.equals("Interstellar")) txtDetails.setText("Interstellar\nSpace exploration. Duration: 169 min.");
        if (title.equals("The Batman")) txtDetails.setText("The Batman\nA mystery in Gotham. Duration: 176 min.");
        if (title.equals("Titanic")) txtDetails.setText("Titanic\nA story at sea. Duration: 194 min.");
        if (title.equals("Inside Out")) txtDetails.setText("Inside Out\nAn animated adventure. Duration: 95 min.");
        if (title.equals("The Dark Knight")) txtDetails.setText("The Dark Knight\nA hero faces a new threat. Duration: 152 min.");
        if (title.equals("The Conjuring")) txtDetails.setText("The Conjuring\nA supernatural mystery. Duration: 112 min.");
        btnTime0.setText("3:00 PM");
        btnTime1.setText("6:00 PM");
        btnTime2.setText("9:00 PM");
        btnTime0.setEnabled(true);
        btnTime1.setEnabled(true);
        btnTime2.setEnabled(true);
        btnSeats.setEnabled(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JButton btnMovies;
    private javax.swing.JButton btnBookings;
    private javax.swing.JLabel lblUser;
    private javax.swing.JButton btnNow;
    private javax.swing.JButton btnSoon;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JComboBox<String> cmbCategory;
    private javax.swing.JPanel pnlMovie0;
    private javax.swing.JLabel lblPoster0;
    private javax.swing.JLabel lblMovie0;
    private javax.swing.JLabel lblInfo0;
    private javax.swing.JButton btnBook0;
    private javax.swing.JPanel pnlMovie1;
    private javax.swing.JLabel lblPoster1;
    private javax.swing.JLabel lblMovie1;
    private javax.swing.JLabel lblInfo1;
    private javax.swing.JButton btnBook1;
    private javax.swing.JPanel pnlMovie2;
    private javax.swing.JLabel lblPoster2;
    private javax.swing.JLabel lblMovie2;
    private javax.swing.JLabel lblInfo2;
    private javax.swing.JButton btnBook2;
    private javax.swing.JPanel pnlMovie3;
    private javax.swing.JLabel lblPoster3;
    private javax.swing.JLabel lblMovie3;
    private javax.swing.JLabel lblInfo3;
    private javax.swing.JButton btnBook3;
    private javax.swing.JPanel pnlMovie4;
    private javax.swing.JLabel lblPoster4;
    private javax.swing.JLabel lblMovie4;
    private javax.swing.JLabel lblInfo4;
    private javax.swing.JButton btnBook4;
    private javax.swing.JPanel pnlMovie5;
    private javax.swing.JLabel lblPoster5;
    private javax.swing.JLabel lblMovie5;
    private javax.swing.JLabel lblInfo5;
    private javax.swing.JButton btnBook5;
    private javax.swing.JPanel pnlDetails;
    private javax.swing.JLabel lblDetails;
    private javax.swing.JLabel lblPreview;
    private javax.swing.JButton btnTrailer;
    private javax.swing.JTextArea txtDetails;
    private javax.swing.JLabel lblTimes;
    private javax.swing.JButton btnTime0;
    private javax.swing.JButton btnTime1;
    private javax.swing.JButton btnTime2;
    private javax.swing.JButton btnSeats;
    // End of variables declaration//GEN-END:variables
}
