package com.mycompany.studentmangmentsystem;

import javax.swing.*;

/**
 * Update / Delete Student screen.
 * Enter the student ID, click Load to populate fields, then Update or Delete.
 */
public class JFrameUpdate extends JFrame {

    private JTextField fldId, fldFirstName, fldLastName, fldEmail,
                       fldPhone, fldMajor, fldGpa;
    private JComboBox<String> cbStatus;
    private JTextField fldSearchId;

    public JFrameUpdate() {
        setTitle("Student Management System – Update / Delete");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setSize(900, 540);
        setResizable(false);
        getContentPane().setBackground(java.awt.Color.WHITE);

        buildNavPanel();
        buildFormPanel();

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
        btns[3].setBackground(new java.awt.Color(51, 102, 255));
        btns[3].setForeground(java.awt.Color.WHITE);
        for (JButton b : btns) nav.add(b);

        btns[0].addActionListener(e -> { new JframeStudent().setVisible(true); dispose(); });
        btns[1].addActionListener(e -> { new JFrameView().setVisible(true); dispose(); });
        btns[2].addActionListener(e -> { new JframeSearch().setVisible(true); dispose(); });
        btns[7].addActionListener(e -> System.exit(0));
    }

    private JButton navBtn(String text, int y) {
        JButton b = new JButton(text);
        b.setBounds(5, y, 140, 40);
        b.setFocusPainted(false);
        return b;
    }

    // ── Form panel ────────────────────────────────────────────────────────
    private void buildFormPanel() {
        JPanel panel = new JPanel(null);
        panel.setBounds(165, 5, 720, 520);
        panel.setBackground(java.awt.Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(java.awt.Color.LIGHT_GRAY));
        add(panel);

        JLabel title = new JLabel("Update / Delete Student");
        title.setForeground(new java.awt.Color(0, 0, 200));
        title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        title.setBounds(20, 10, 280, 30);
        panel.add(title);

        // Load by ID
        panel.add(lbl("Enter ID:", 10, 52));
        fldSearchId = new JTextField();
        fldSearchId.setBounds(90, 52, 140, 26);
        panel.add(fldSearchId);

        JButton btnLoad = new JButton("Load Student");
        btnLoad.setBounds(245, 52, 130, 26);
        btnLoad.setBackground(new java.awt.Color(0, 0, 153));
        btnLoad.setForeground(java.awt.Color.WHITE);
        btnLoad.setFocusPainted(false);
        panel.add(btnLoad);

        JSeparator sep = new JSeparator();
        sep.setBounds(10, 90, 695, 2);
        panel.add(sep);

        // Fields
        int lx1 = 10, fx1 = 110, fw1 = 165;
        int lx2 = 320, fx2 = 420, fw2 = 190;
        int gy = 105, rowH = 40;

        panel.add(lbl("ID :", lx1, gy));
        fldId = field(fx1, gy, fw1); fldId.setEditable(false);
        fldId.setBackground(new java.awt.Color(240,240,240)); panel.add(fldId);

        panel.add(lbl("First Name :", lx1, gy + rowH));
        fldFirstName = field(fx1, gy + rowH, fw1); panel.add(fldFirstName);

        panel.add(lbl("Last Name :", lx1, gy + 2*rowH));
        fldLastName = field(fx1, gy + 2*rowH, fw1); panel.add(fldLastName);

        panel.add(lbl("Major :", lx1, gy + 3*rowH));
        fldMajor = field(fx1, gy + 3*rowH, fw1); panel.add(fldMajor);

        panel.add(lbl("GPA :", lx1, gy + 4*rowH));
        fldGpa = field(fx1, gy + 4*rowH, fw1); panel.add(fldGpa);

        panel.add(lbl("Email :", lx2, gy));
        fldEmail = field(fx2, gy, fw2); panel.add(fldEmail);

        panel.add(lbl("Phone :", lx2, gy + rowH));
        fldPhone = field(fx2, gy + rowH, fw2); panel.add(fldPhone);

        panel.add(lbl("Status :", lx2, gy + 2*rowH));
        cbStatus = new JComboBox<>(new String[]{"Active","Inactive","Graduated","Suspended"});
        cbStatus.setBounds(fx2, gy + 2*rowH, fw2, 26); panel.add(cbStatus);

        // Buttons
        int by = gy + 5*rowH + 15;
        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(lx1, by, 130, 40);
        btnUpdate.setBackground(new java.awt.Color(0, 0, 204));
        btnUpdate.setForeground(java.awt.Color.WHITE);
        btnUpdate.setFocusPainted(false);
        panel.add(btnUpdate);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(lx1 + 150, by, 130, 40);
        btnDelete.setBackground(new java.awt.Color(204, 0, 0));
        btnDelete.setForeground(java.awt.Color.WHITE);
        btnDelete.setFocusPainted(false);
        panel.add(btnDelete);

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(lx1 + 300, by, 110, 40);
        btnClear.setFocusPainted(false);
        panel.add(btnClear);

        // ── Load action ───────────────────────────────────────────────────
        btnLoad.addActionListener(e -> {
            String txt = fldSearchId.getText().trim();
            if (txt.isEmpty()) { JOptionPane.showMessageDialog(this,
                    "Enter a student ID.", "Input Required", JOptionPane.WARNING_MESSAGE); return; }
            try {
                int id = Integer.parseInt(txt);
                DatabaseManager.Student s = DatabaseManager.getInstance().getStudentById(id);
                if (s != null) {
                    populate(s);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "No student found with ID: " + id, "Not Found",
                            JOptionPane.INFORMATION_MESSAGE);
                    clearForm();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID must be a number.",
                        "Validation", JOptionPane.WARNING_MESSAGE);
            }
        });

        fldSearchId.addActionListener(e -> btnLoad.doClick());

        // ── Update action ─────────────────────────────────────────────────
        btnUpdate.addActionListener(e -> {
            if (fldId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Load a student first.",
                        "No Data", JOptionPane.WARNING_MESSAGE); return;
            }
            double gpa = 0.0;
            try {
                if (!fldGpa.getText().trim().isEmpty())
                    gpa = Double.parseDouble(fldGpa.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "GPA must be a number.",
                        "Validation", JOptionPane.WARNING_MESSAGE); return;
            }

            DatabaseManager.Student s = new DatabaseManager.Student();
            s.id          = Integer.parseInt(fldId.getText().trim());
            s.firstName   = fldFirstName.getText().trim();
            s.lastName    = fldLastName.getText().trim();
            s.email       = fldEmail.getText().trim();
            s.phone       = fldPhone.getText().trim();
            s.major       = fldMajor.getText().trim();
            s.gpa         = gpa;
            s.status      = (String) cbStatus.getSelectedItem();
            // Preserve fields not on this screen by re-loading them from DB
            DatabaseManager.Student orig =
                    DatabaseManager.getInstance().getStudentById(s.id);
            if (orig != null) {
                s.address     = orig.address;
                s.gender      = orig.gender;
                s.nationality = orig.nationality;
                s.studentType = orig.studentType;
                s.year        = orig.year;
            }

            if (DatabaseManager.getInstance().updateStudent(s)) {
                JOptionPane.showMessageDialog(this, "Student updated successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // ── Delete action ─────────────────────────────────────────────────
        btnDelete.addActionListener(e -> {
            if (fldId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Load a student first.",
                        "No Data", JOptionPane.WARNING_MESSAGE); return;
            }
            int id = Integer.parseInt(fldId.getText().trim());
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to DELETE student ID " + id + "?\nThis cannot be undone.",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                if (DatabaseManager.getInstance().deleteStudent(id)) {
                    JOptionPane.showMessageDialog(this,
                            "Student ID " + id + " deleted.", "Deleted",
                            JOptionPane.INFORMATION_MESSAGE);
                    clearForm();
                    fldSearchId.setText("");
                }
            }
        });

        btnClear.addActionListener(e -> { clearForm(); fldSearchId.setText(""); });
    }

    private void populate(DatabaseManager.Student s) {
        fldId.setText(String.valueOf(s.id));
        fldFirstName.setText(s.firstName);
        fldLastName.setText(s.lastName);
        fldEmail.setText(s.email);
        fldPhone.setText(s.phone);
        fldMajor.setText(s.major);
        fldGpa.setText(String.format("%.2f", s.gpa));
        cbStatus.setSelectedItem(s.status);
    }

    private void clearForm() {
        fldId.setText(""); fldFirstName.setText(""); fldLastName.setText("");
        fldEmail.setText(""); fldPhone.setText(""); fldMajor.setText(""); fldGpa.setText("");
        cbStatus.setSelectedIndex(0);
    }

    private JLabel lbl(String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 115, 26);
        return l;
    }

    private JTextField field(int x, int y, int w) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, w, 26);
        return tf;
    }
}
