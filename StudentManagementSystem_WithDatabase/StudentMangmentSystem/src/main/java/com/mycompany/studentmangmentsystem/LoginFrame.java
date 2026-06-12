package com.mycompany.studentmangmentsystem;

import javax.swing.*;

/**
 * Login screen.
 * Default credentials:  admin / admin123
 */
public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Student Management System – Login");
        setSize(420, 320);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(java.awt.Color.WHITE);

        // --- Title ---
        JLabel title = new JLabel("Student Management System", SwingConstants.CENTER);
        title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        title.setForeground(new java.awt.Color(0, 0, 153));
        title.setBounds(30, 30, 360, 30);
        add(title);

        JLabel sub = new JLabel("Please log in to continue", SwingConstants.CENTER);
        sub.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        sub.setForeground(java.awt.Color.GRAY);
        sub.setBounds(30, 62, 360, 20);
        add(sub);

        // --- Username ---
        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(60, 110, 90, 25);
        add(userLbl);
        JTextField userField = new JTextField();
        userField.setBounds(160, 110, 190, 28);
        add(userField);

        // --- Password ---
        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(60, 155, 90, 25);
        add(passLbl);
        JPasswordField passField = new JPasswordField();
        passField.setBounds(160, 155, 190, 28);
        add(passField);

        // --- Login button ---
        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(155, 210, 110, 35);
        loginBtn.setBackground(new java.awt.Color(0, 0, 153));
        loginBtn.setForeground(java.awt.Color.WHITE);
        loginBtn.setFocusPainted(false);
        add(loginBtn);

        // --- Error label (hidden by default) ---
        JLabel errorLbl = new JLabel("Invalid username or password!", SwingConstants.CENTER);
        errorLbl.setForeground(java.awt.Color.RED);
        errorLbl.setBounds(60, 255, 300, 20);
        errorLbl.setVisible(false);
        add(errorLbl);

        // --- Action ---
        loginBtn.addActionListener(e -> {
            String user = userField.getText().trim();
            String pass = new String(passField.getPassword()).trim();
            // Simple credential check – update as needed
            if ("admin".equals(user) && "admin123".equals(pass)) {
                new JframeStudent().setVisible(true);
                dispose();
            } else {
                errorLbl.setVisible(true);
                passField.setText("");
            }
        });

        // Allow Enter key to trigger login
        passField.addActionListener(e -> loginBtn.doClick());

        setLocationRelativeTo(null);
    }
}
