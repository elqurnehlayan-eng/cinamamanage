package cinemanage;

import javax.swing.*;

public class LoginFrame extends javax.swing.JFrame {

    public LoginFrame() {
        initComponents();
        getContentPane().setBackground(java.awt.Color.WHITE);
        setSize(1016, 650);
        setLocationRelativeTo(null);

    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        pnlHeader = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        pnlLogin = new javax.swing.JPanel();
        lblLogin = new javax.swing.JLabel();
        pnlRegister = new javax.swing.JPanel();
        lblRegister = new javax.swing.JLabel();
        lblRole = new javax.swing.JLabel();
        cmbRole = new javax.swing.JComboBox<>();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        btnLogin = new javax.swing.JButton();
        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblNewEmail = new javax.swing.JLabel();
        txtNewEmail = new javax.swing.JTextField();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        lblNewPassword = new javax.swing.JLabel();
        txtNewPassword = new javax.swing.JPasswordField();
        btnRegister = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CineManage - Login & Register");
        setResizable(false);
        getContentPane().setLayout(null);
        pnlHeader.setBackground(new java.awt.Color(31, 41, 55));
        pnlHeader.setLayout(null);
        lblHeader.setText("CineManage");
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setFont(new java.awt.Font("Dialog", 1, 15));
        pnlLogin.setBackground(new java.awt.Color(255, 255, 255));
        pnlLogin.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlLogin.setLayout(null);
        lblLogin.setText("Log in");
        lblLogin.setFont(new java.awt.Font("Dialog", 1, 15));
        pnlRegister.setBackground(new java.awt.Color(255, 255, 255));
        pnlRegister.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY));
        pnlRegister.setLayout(null);
        lblRegister.setText("Create customer account");
        lblRegister.setFont(new java.awt.Font("Dialog", 1, 15));
        lblRole.setText("Role");
        cmbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Customer", "Administrator", "Cinema Manager", "Ticket Clerk"}));
        lblEmail.setText("Email");
        txtEmail.setText("");
        lblPassword.setText("Password");
        txtPassword.setText("");
        btnLogin.setText("Log in");
        btnLogin.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnLogin.setBackground(new java.awt.Color(31, 41, 55));
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setOpaque(true);
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        lblName.setText("Full name");
        txtName.setText("");
        lblNewEmail.setText("Email");
        txtNewEmail.setText("");
        lblPhone.setText("Phone number");
        txtPhone.setText("");
        lblNewPassword.setText("Password");
        txtNewPassword.setText("");
        btnRegister.setText("Create account");
        btnRegister.setMargin(new java.awt.Insets(2, 4, 2, 4));
        btnRegister.setBackground(new java.awt.Color(31, 41, 55));
        btnRegister.setForeground(new java.awt.Color(255, 255, 255));
        btnRegister.setOpaque(true);
        btnRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterActionPerformed(evt);
            }
        });
        getContentPane().add(pnlHeader);
        pnlHeader.setBounds(12, 12, 976, 45);
        pnlHeader.add(lblHeader);
        lblHeader.setBounds(16, 0, 270, 45);
        getContentPane().add(pnlLogin);
        pnlLogin.setBounds(135, 112, 350, 380);
        pnlLogin.add(lblLogin);
        lblLogin.setBounds(20, 12, 300, 30);
        getContentPane().add(pnlRegister);
        pnlRegister.setBounds(535, 112, 350, 380);
        pnlRegister.add(lblRegister);
        lblRegister.setBounds(20, 12, 300, 30);
        pnlLogin.add(lblRole);
        lblRole.setBounds(20, 40, 310, 18);
        pnlLogin.add(cmbRole);
        cmbRole.setBounds(20, 60, 310, 35);
        pnlLogin.add(lblEmail);
        lblEmail.setBounds(20, 94, 310, 18);
        pnlLogin.add(txtEmail);
        txtEmail.setBounds(20, 112, 310, 32);
        pnlLogin.add(lblPassword);
        lblPassword.setBounds(20, 146, 310, 18);
        pnlLogin.add(txtPassword);
        txtPassword.setBounds(20, 164, 310, 32);
        pnlLogin.add(btnLogin);
        btnLogin.setBounds(20, 220, 310, 36);
        pnlRegister.add(lblName);
        lblName.setBounds(20, 39, 310, 18);
        pnlRegister.add(txtName);
        txtName.setBounds(20, 58, 310, 31);
        pnlRegister.add(lblNewEmail);
        lblNewEmail.setBounds(20, 92, 310, 18);
        pnlRegister.add(txtNewEmail);
        txtNewEmail.setBounds(20, 111, 310, 31);
        pnlRegister.add(lblPhone);
        lblPhone.setBounds(20, 145, 310, 18);
        pnlRegister.add(txtPhone);
        txtPhone.setBounds(20, 164, 310, 31);
        pnlRegister.add(lblNewPassword);
        lblNewPassword.setBounds(20, 198, 310, 18);
        pnlRegister.add(txtNewPassword);
        txtNewPassword.setBounds(20, 217, 310, 31);
        pnlRegister.add(btnRegister);
        btnRegister.setBounds(20, 280, 310, 36);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        if (txtEmail.getText().isEmpty() || txtPassword.getPassword().length == 0) {
            JOptionPane.showMessageDialog(this, "Enter email and password");
            return;
        }
        String role=cmbRole.getSelectedItem().toString();
        if (role.equals("Customer")) {
            BrowseMoviesFrame movies=new BrowseMoviesFrame();
            movies.setUser(txtEmail.getText());
            movies.setVisible(true);
        } else if (role.equals("Administrator")) {
            AdminFrame admin=new AdminFrame();
            admin.setVisible(true);
        } else if (role.equals("Cinema Manager")) {
            ManagerFrame manager=new ManagerFrame();
            manager.setVisible(true);
        } else {
            ClerkFrame clerk=new ClerkFrame();
            clerk.setVisible(true);
        }
        this.setVisible(false);
    }//GEN-LAST:event_btnLoginActionPerformed

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed
        if (txtName.getText().isEmpty() || txtNewEmail.getText().isEmpty() || txtPhone.getText().isEmpty() || txtNewPassword.getPassword().length==0) {
            JOptionPane.showMessageDialog(this,"All fields are required");
            return;
        }
        txtEmail.setText(txtNewEmail.getText());
        txtPassword.setText("");
        cmbRole.setSelectedItem("Customer");
        JOptionPane.showMessageDialog(this,"Demo account created. You can log in now.");
    }//GEN-LAST:event_btnRegisterActionPerformed

    public static void main(String[] args) {
        LoginFrame login=new LoginFrame();
        login.setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JPanel pnlLogin;
    private javax.swing.JLabel lblLogin;
    private javax.swing.JPanel pnlRegister;
    private javax.swing.JLabel lblRegister;
    private javax.swing.JLabel lblRole;
    private javax.swing.JComboBox<String> cmbRole;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JButton btnLogin;
    private javax.swing.JLabel lblName;
    private javax.swing.JTextField txtName;
    private javax.swing.JLabel lblNewEmail;
    private javax.swing.JTextField txtNewEmail;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JLabel lblNewPassword;
    private javax.swing.JPasswordField txtNewPassword;
    private javax.swing.JButton btnRegister;
    // End of variables declaration//GEN-END:variables
}
