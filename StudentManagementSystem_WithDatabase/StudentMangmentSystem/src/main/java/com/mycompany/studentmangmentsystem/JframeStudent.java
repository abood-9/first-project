package com.mycompany.studentmangmentsystem;

import javax.swing.*;

/**
 * Add Student screen – saves data to the SQLite database.
 */
public class JframeStudent extends JFrame {

    // ── Left nav panel ──────────────────────────────────────────────────
    private JPanel navPanel;
    private JTextField navTitle;
    private JButton btnAdd, btnView, btnSearch, btnUpdate,
                    btnDelete, btnReports, btnSettings, btnExit;

    // ── Form fields ─────────────────────────────────────────────────────
    private JTextField fldId, fldFirstName, fldLastName, fldEmail,
                       fldPhone, fldMajor, fldGpa, fldNationality;
    private JTextArea  fldAddress;
    private JComboBox<String> cbGender, cbYear, cbStatus, cbStudentType;

    public JframeStudent() {
        setTitle("Student Management System – Add Student");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setSize(900, 580);
        setResizable(false);
        getContentPane().setBackground(java.awt.Color.WHITE);

        buildNavPanel();
        buildFormPanel();

        setLocationRelativeTo(null);
    }

    // ── Navigation panel (left side) ────────────────────────────────────
    private void buildNavPanel() {
        navPanel = new JPanel(null);
        navPanel.setBounds(5, 5, 155, 540);
        navPanel.setBackground(java.awt.Color.WHITE);
        add(navPanel);

        navTitle = new JTextField("Main Menu");
        navTitle.setEditable(false);
        navTitle.setBackground(new java.awt.Color(0, 0, 153));
        navTitle.setForeground(java.awt.Color.WHITE);
        navTitle.setHorizontalAlignment(JTextField.CENTER);
        navTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        navTitle.setBounds(5, 5, 140, 38);
        navPanel.add(navTitle);

        btnAdd     = navBtn("Add Student",    60, true);
        btnView    = navBtn("View Students",  115, false);
        btnSearch  = navBtn("Search Student", 170, false);
        btnUpdate  = navBtn("Update Student", 225, false);
        btnDelete  = navBtn("Delete Student", 280, false);
        btnReports = navBtn("Reports",        335, false);
        btnSettings= navBtn("Settings",       390, false);
        btnExit    = navBtn("Exit",           445, false);

        // Wire navigation
        btnView.addActionListener(e -> { new JFrameView().setVisible(true); dispose(); });
        btnSearch.addActionListener(e -> { new JframeSearch().setVisible(true); dispose(); });
        btnUpdate.addActionListener(e -> { new JFrameUpdate().setVisible(true); dispose(); });
        btnDelete.addActionListener(e -> { new JFrameUpdate().setVisible(true); dispose(); });
        btnExit.addActionListener(e -> System.exit(0));
    }

    private JButton navBtn(String text, int y, boolean active) {
        JButton b = new JButton(text);
        b.setBounds(5, y, 140, 40);
        b.setFocusPainted(false);
        if (active) {
            b.setBackground(new java.awt.Color(51, 102, 255));
            b.setForeground(java.awt.Color.WHITE);
        }
        navPanel.add(b);
        return b;
    }

    // ── Form panel (right side) ──────────────────────────────────────────
    private void buildFormPanel() {
        JPanel form = new JPanel(null);
        form.setBounds(165, 5, 720, 550);
        form.setBackground(java.awt.Color.WHITE);
        form.setBorder(BorderFactory.createLineBorder(java.awt.Color.LIGHT_GRAY));
        add(form);

        JLabel title = new JLabel("Add Student");
        title.setForeground(new java.awt.Color(0, 0, 200));
        title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        title.setBounds(20, 10, 200, 30);
        form.add(title);

        // Column 1 labels & fields
        int lx = 15, fx = 120, fw = 165, gy = 55, rowH = 42;

        form.add(lbl("ID :", lx, gy));
        fldId = field(fx, gy, fw); form.add(fldId);

        form.add(lbl("First Name :", lx, gy + rowH));
        fldFirstName = field(fx, gy + rowH, fw); form.add(fldFirstName);

        form.add(lbl("Last Name :", lx, gy + 2*rowH));
        fldLastName = field(fx, gy + 2*rowH, fw); form.add(fldLastName);

        form.add(lbl("Gender :", lx, gy + 3*rowH));
        cbGender = new JComboBox<>(new String[]{"Male", "Female"});
        cbGender.setBounds(fx, gy + 3*rowH, fw, 26); form.add(cbGender);

        form.add(lbl("Major :", lx, gy + 4*rowH));
        fldMajor = field(fx, gy + 4*rowH, fw); form.add(fldMajor);

        form.add(lbl("Year :", lx, gy + 5*rowH));
        cbYear = new JComboBox<>(new String[]{"2022","2023","2024","2025","2026"});
        cbYear.setBounds(fx, gy + 5*rowH, fw, 26); form.add(cbYear);

        form.add(lbl("GPA :", lx, gy + 6*rowH));
        fldGpa = field(fx, gy + 6*rowH, fw); form.add(fldGpa);

        // Column 2
        int lx2 = 320, fx2 = 420, fw2 = 200;

        form.add(lbl("Email :", lx2, gy));
        fldEmail = field(fx2, gy, fw2); form.add(fldEmail);

        form.add(lbl("Phone :", lx2, gy + rowH));
        fldPhone = field(fx2, gy + rowH, fw2); form.add(fldPhone);

        form.add(lbl("Address :", lx2, gy + 2*rowH));
        fldAddress = new JTextArea();
        fldAddress.setLineWrap(true);
        JScrollPane sp = new JScrollPane(fldAddress);
        sp.setBounds(fx2, gy + 2*rowH, fw2, 55); form.add(sp);

        form.add(lbl("Status :", lx2, gy + 4*rowH));
        cbStatus = new JComboBox<>(new String[]{"Active","Inactive","Graduated","Suspended"});
        cbStatus.setBounds(fx2, gy + 4*rowH, fw2, 26); form.add(cbStatus);

        form.add(lbl("Nationality :", lx2, gy + 5*rowH));
        fldNationality = field(fx2, gy + 5*rowH, fw2); form.add(fldNationality);

        form.add(lbl("Student Type :", lx2, gy + 6*rowH));
        cbStudentType = new JComboBox<>(new String[]{"Regular","Transfer","International","Part-Time"});
        cbStudentType.setBounds(fx2, gy + 6*rowH, fw2, 26); form.add(cbStudentType);

        // Buttons
        int by = gy + 7*rowH + 10;
        JButton btnSave  = new JButton("Save");
        btnSave.setBounds(lx, by, 110, 38);
        btnSave.setBackground(new java.awt.Color(0, 153, 0));
        btnSave.setForeground(java.awt.Color.WHITE);
        btnSave.setFocusPainted(false);
        form.add(btnSave);

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(lx + 120, by, 110, 38);
        btnClear.setBackground(new java.awt.Color(0, 102, 204));
        btnClear.setForeground(java.awt.Color.WHITE);
        btnClear.setFocusPainted(false);
        form.add(btnClear);

        JButton btnCancel = new JButton("Cancel");
        btnCancel.setBounds(lx + 240, by, 110, 38);
        btnCancel.setFocusPainted(false);
        form.add(btnCancel);

        // ── Save action ──────────────────────────────────────────────────
        btnSave.addActionListener(e -> {
            // Validate required fields
            if (fldId.getText().trim().isEmpty() ||
                fldFirstName.getText().trim().isEmpty() ||
                fldLastName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "ID, First Name and Last Name are required.",
                        "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int studentId;
            try {
                studentId = Integer.parseInt(fldId.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID must be a number.",
                        "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            double gpa = 0.0;
            if (!fldGpa.getText().trim().isEmpty()) {
                try {
                    gpa = Double.parseDouble(fldGpa.getText().trim());
                    if (gpa < 0 || gpa > 4.0) throw new NumberFormatException();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "GPA must be a number between 0 and 4.",
                            "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            }
            DatabaseManager.Student s = new DatabaseManager.Student(
                    studentId,
                    fldFirstName.getText().trim(),
                    fldLastName.getText().trim(),
                    fldEmail.getText().trim(),
                    fldPhone.getText().trim(),
                    fldAddress.getText().trim(),
                    fldMajor.getText().trim(),
                    (String) cbGender.getSelectedItem(),
                    fldNationality.getText().trim(),
                    (String) cbStatus.getSelectedItem(),
                    (String) cbStudentType.getSelectedItem(),
                    (String) cbYear.getSelectedItem(),
                    gpa
            );
            if (DatabaseManager.getInstance().addStudent(s)) {
                JOptionPane.showMessageDialog(this,
                        "Student saved successfully!\nID: " + studentId,
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
            }
        });

        // ── Clear action ─────────────────────────────────────────────────
        btnClear.addActionListener(e -> clearForm());

        // ── Cancel action ────────────────────────────────────────────────
        btnCancel.addActionListener(e -> clearForm());
    }

    private void clearForm() {
        fldId.setText("");
        fldFirstName.setText("");
        fldLastName.setText("");
        fldEmail.setText("");
        fldPhone.setText("");
        fldAddress.setText("");
        fldMajor.setText("");
        fldGpa.setText("");
        fldNationality.setText("");
        cbGender.setSelectedIndex(0);
        cbYear.setSelectedIndex(4);
        cbStatus.setSelectedIndex(0);
        cbStudentType.setSelectedIndex(0);
    }

    // ── Helpers ──────────────────────────────────────────────────────────
    private JLabel lbl(String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 110, 26);
        return l;
    }

    private JTextField field(int x, int y, int w) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, w, 26);
        return tf;
    }
}
