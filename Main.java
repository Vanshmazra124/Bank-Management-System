package banking_system;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("[Main] Nimbus L&F not found, using system default.");
        }

        Bank bank = new Bank();
        System.out.println("[Main] Bank initialised. Accounts loaded: " + bank.getTotalAccounts());
        System.out.println("[Main] Data file: " + FileHandler.getDataFilePath());

        SwingUtilities.invokeLater(() -> new LoginGUI(bank));
    }
}