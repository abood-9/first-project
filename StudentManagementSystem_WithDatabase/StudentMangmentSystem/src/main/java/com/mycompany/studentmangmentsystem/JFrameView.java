package com.mycompany.studentmangmentsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

/**
 * View Students screen – loads all students from the database into a JTable.
 */
public class JFrameView extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;

    public JFrameView() {
        setTitle("Student Management System – View Students");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setSize(900, 580);
        setResizable(false);
        getContentPane().setBackground(java.awt.Color.WHITE);

        buildNavPanel();
        buildViewPanel();
        loadStudents();

        setLocationRelativeTo(null);
    }

    // ── Navigation panel ─────────────────────────────────────────────────
    private void buildNavPanel() {
        JPanel nav = new JPanel(null);
        nav.setBounds(5, 5, 155, 540);
        nav.setBackground(java.awt.Color.WHITE);
        add(nav);

        JTextField navTitle = new JTextField("Main Menu");
        navTitle.setEditable(false);
        navTitle.setBackground(new java.awt.Color(0, 0, 153));
        navTitle.setForeground(java.awt.Color.WHITE);
        navTitle.setHorizontalAlignment(JTextField.CENTER);
        navTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        navTitle.setBounds(5, 5, 140, 38);
        nav.add(navTitle);

        JButton[] btns = {
            navBtn("Add Student",    60),
            navBtn("View Students",  115),
            navBtn("Search Student", 170),
            navBtn("Update Student", 225),
            navBtn("Delete Student", 280),
            navBtn("Reports",        335),
            navBtn("Settings",       390),
            navBtn("Exit",           445)
        };
        btns[1].setBackground(new java.awt.Color(51, 102, 255));
        btns[1].setForeground(java.awt.Color.WHITE);

        for (JButton b : btns) nav.add(b);

        btns[0].addActionListener(e -> { new JframeStudent().setVisible(true); dispose(); });
        btns[2].addActionListener(e -> { new JframeSearch().setVisible(true); dispose(); });
        btns[3].addActionListener(e -> { new JFrameUpdate().setVisible(true); dispose(); });
        btns[4].addActionListener(e -> { new JFrameUpdate().setVisible(true); dispose(); });
        btns[7].addActionListener(e -> System.exit(0));
    }

    private JButton navBtn(String text, int y) {
        JButton b = new JButton(text);
        b.setBounds(5, y, 140, 40);
        b.setFocusPainted(false);
        return b;
    }

    // ── Table panel ──────────────────────────────────────────────────────
    private void buildViewPanel() {
        JPanel panel = new JPanel(null);
        panel.setBounds(165, 5, 720, 550);
        panel.setBackground(java.awt.Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(java.awt.Color.LIGHT_GRAY));
        add(panel);

        JLabel title = new JLabel("View Students");
        title.setForeground(new java.awt.Color(0, 0, 200));
        title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        title.setBounds(20, 10, 200, 30);
        panel.add(title);

        // Total count label
        JLabel countLbl = new JLabel();
        countLbl.setBounds(500, 10, 200, 30);
        countLbl.setForeground(java.awt.Color.GRAY);
        panel.add(countLbl);

        // Table
        String[] cols = {"ID", "First Name", "Last Name", "Major", "GPA", "Email", "Phone", "Status", "Year"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);
        table.getTableHeader().setBackground(new java.awt.Color(0, 0, 153));
        table.getTableHeader().setForeground(java.awt.Color.WHITE);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(10, 50, 695, 440);
        panel.add(sp);

        // Refresh button
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(10, 500, 120, 38);
        btnRefresh.setBackground(new java.awt.Color(0, 0, 153));
        btnRefresh.setForeground(java.awt.Color.WHITE);
        btnRefresh.setFocusPainted(false);
        panel.add(btnRefresh);

        btnRefresh.addActionListener(e -> {
            loadStudents();
            int count = tableModel.getRowCount();
            countLbl.setText("Total: " + count + " student(s)");
        });
    }

    // ── Load from DB ──────────────────────────────────────────────────────
    private void loadStudents() {
        tableModel.setRowCount(0);
        List<DatabaseManager.Student> list = DatabaseManager.getInstance().getAllStudents();
        for (DatabaseManager.Student s : list) {
            tableModel.addRow(new Object[]{
                s.id, s.firstName, s.lastName, s.major,
                String.format("%.2f", s.gpa), s.email, s.phone, s.status, s.year
            });
        }
    }
}
