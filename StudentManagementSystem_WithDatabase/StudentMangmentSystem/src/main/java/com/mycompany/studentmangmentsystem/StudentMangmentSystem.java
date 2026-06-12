package com.mycompany.studentmangmentsystem;

public class StudentMangmentSystem {
    public static void main(String[] args) {
        // Ensure Nimbus look-and-feel for a modern appearance
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info :
                    javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {}

        java.awt.EventQueue.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
