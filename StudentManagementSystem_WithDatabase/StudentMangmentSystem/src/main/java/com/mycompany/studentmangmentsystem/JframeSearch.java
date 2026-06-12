package com.mycompany.studentmangmentsystem;

import javax.swing.*;

/**
 * Search Student screen – looks up a student by ID in the database.
 */
public class JframeSearch extends JFrame {

    // Result fields
    private JTextField fldId, fldFirstName, fldLastName, fldMajor,
                       fldGpa, fldEmail, fldPhone, fldNationality;
    private JComboBox<String> cbStatus, cbYear;
    private JTextField fldSearch;

    public JframeSearch() {
        setTitle("Student Management System – Search Student");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setSize(900, 540);
        setResizable(false);
        getContentPane().setBackground(java.awt.Color.WHITE);

        buildNavPanel();
        buildSearchPanel();

        setLocationRelativeTo(null);
    }

    // ── Navigation panel ──────────────────────────────────────────────────
    private void buildNavPanel() {
        JPanel nav = new JPanel(null);
        nav.setBounds(5, 5, 155, 520);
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
        btns[2].setBackground(new java.awt.Color(51, 102, 255));
        btns[2].setForeground(java.awt.Color.WHITE);
        for (JButton b : btns) nav.add(b);

        btns[0].addActionListener(e -> { new JframeStudent().setVisible(true); dispose(); });
        btns[1].addActionListener(e -> { new JFrameView().setVisible(true); dispose(); });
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

    // ── Search panel ──────────────────────────────────────────────────────
    private void buildSearchPanel() {
        JPanel panel = new JPanel(null);
        panel.setBounds(165, 5, 720, 520);
        panel.setBackground(java.awt.Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(java.awt.Color.LIGHT_GRAY));
        add(panel);

        JLabel title = new JLabel("Search Student");
        title.setForeground(new java.awt.Color(0, 0, 200));
        title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        title.setBounds(20, 10, 200, 30);
        panel.add(title);

        // Search bar
        panel.add(lbl("Search By:", 10, 55));
        JComboBox<String> cbSearchBy = new JComboBox<>(new String[]{"ID"});
        cbSearchBy.setBounds(90, 55, 120, 26);
        panel.add(cbSearchBy);

        panel.add(lbl("Search Text:", 225, 55));
        fldSearch = new JTextField();
        fldSearch.setBounds(320, 55, 200, 26);
        panel.add(fldSearch);

        JButton btnSearch = new JButton("Search");
        btnSearch.setBounds(535, 55, 100, 26);
        btnSearch.setBackground(new java.awt.Color(0, 0, 153));
        btnSearch.setForeground(java.awt.Color.WHITE);
        btnSearch.setFocusPainted(false);
        panel.add(btnSearch);

        // Result fields
        int lx1 = 10, fx1 = 110, fw1 = 165;
        int lx2 = 320, fx2 = 420, fw2 = 190;
        int gy = 105, rowH = 40;

        panel.add(lbl("ID :", lx1, gy));
        fldId = readOnly(fx1, gy, fw1); panel.add(fldId);
        panel.add(lbl("Email :", lx2, gy));
        fldEmail = readOnly(fx2, gy, fw2); panel.add(fldEmail);

        panel.add(lbl("First Name :", lx1, gy + rowH));
        fldFirstName = readOnly(fx1, gy + rowH, fw1); panel.add(fldFirstName);
        panel.add(lbl("Phone :", lx2, gy + rowH));
        fldPhone = readOnly(fx2, gy + rowH, fw2); panel.add(fldPhone);

        panel.add(lbl("Last Name :", lx1, gy + 2*rowH));
        fldLastName = readOnly(fx1, gy + 2*rowH, fw1); panel.add(fldLastName);
        panel.add(lbl("Status :", lx2, gy + 2*rowH));
        cbStatus = new JComboBox<>(new String[]{"Active","Inactive","Graduated","Suspended"});
        cbStatus.setBounds(fx2, gy + 2*rowH, fw2, 26);
        cbStatus.setEnabled(false); panel.add(cbStatus);

        panel.add(lbl("Major :", lx1, gy + 3*rowH));
        fldMajor = readOnly(fx1, gy + 3*rowH, fw1); panel.add(fldMajor);
        panel.add(lbl("Year :", lx2, gy + 3*rowH));
        cbYear = new JComboBox<>(new String[]{"2022","2023","2024","2025","2026"});
        cbYear.setBounds(fx2, gy + 3*rowH, fw2, 26);
        cbYear.setEnabled(false); panel.add(cbYear);

        panel.add(lbl("GPA :", lx1, gy + 4*rowH));
        fldGpa = readOnly(fx1, gy + 4*rowH, fw1); panel.add(fldGpa);
        panel.add(lbl("Nationality :", lx2, gy + 4*rowH));
        fldNationality = readOnly(fx2, gy + 4*rowH, fw2); panel.add(fldNationality);

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(10, gy + 5*rowH + 10, 110, 36);
        btnClear.setForeground(new java.awt.Color(0, 51, 204));
        btnClear.setFocusPainted(false);
        panel.add(btnClear);

        // ── Search logic ──────────────────────────────────────────────────
        btnSearch.addActionListener(e -> {
            String txt = fldSearch.getText().trim();
            if (txt.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a search value.", "Input Required",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                int id = Integer.parseInt(txt);
                DatabaseManager.Student s = DatabaseManager.getInstance().getStudentById(id);
                if (s != null) {
                    populateFields(s);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "No student found with ID: " + id, "Not Found",
                            JOptionPane.INFORMATION_MESSAGE);
                    clearFields();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID must be a number.", "Validation Error",
                        JOptionPane.WARNING_MESSAGE);
            }
        });

        fldSearch.addActionListener(e -> btnSearch.doClick());
        btnClear.addActionListener(e -> { clearFields(); fldSearch.setText(""); });
    }

    private void populateFields(DatabaseManager.Student s) {
        fldId.setText(String.valueOf(s.id));
        fldFirstName.setText(s.firstName);
        fldLastName.setText(s.lastName);
        fldEmail.setText(s.email);
        fldPhone.setText(s.phone);
        fldMajor.setText(s.major);
        fldGpa.setText(String.format("%.2f", s.gpa));
        fldNationality.setText(s.nationality);
        cbStatus.setSelectedItem(s.status);
        cbYear.setSelectedItem(s.year);
    }

    private void clearFields() {
        fldId.setText(""); fldFirstName.setText(""); fldLastName.setText("");
        fldEmail.setText(""); fldPhone.setText(""); fldMajor.setText("");
        fldGpa.setText(""); fldNationality.setText("");
    }

    private JLabel lbl(String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 110, 26);
        return l;
    }

    private JTextField readOnly(int x, int y, int w) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, w, 26);
        tf.setEditable(false);
        tf.setBackground(new java.awt.Color(240, 240, 240));
        return tf;
    }
}
