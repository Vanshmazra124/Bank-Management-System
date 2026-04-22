package banking_system;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;

public class RegisterGUI extends JFrame {

    private final Bank bank;
    private final LoginGUI loginGUI;

    private JTextField nameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JTextField initialBalanceField;
    private JLabel statusLabel;

    public RegisterGUI(Bank bank, LoginGUI loginGUI) {
        this.bank     = bank;
        this.loginGUI = loginGUI;
        initUI();
    }

    private void initUI() {
        setTitle("SecureBank — Create Account");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(480, 620);
        setLocationRelativeTo(null);
        setResizable(false);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { goBack(); }
        });

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(15, 23, 42));
        setContentPane(root);

        JPanel header = new JPanel(new GridLayout(2, 1, 0, 4));
        header.setBackground(new Color(15, 23, 42));
        header.setBorder(new EmptyBorder(30, 40, 20, 40));

        JLabel title = new JLabel("Create New Account", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 26));
        title.setForeground(new Color(250, 204, 21));

        JLabel sub = new JLabel("Fill in your details below", SwingConstants.CENTER);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        sub.setForeground(new Color(148, 163, 184));

        header.add(title);
        header.add(sub);
        root.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(new Color(30, 41, 59));
        form.setBorder(new CompoundBorder(
            new EmptyBorder(0, 30, 0, 30),
            new CompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85)),
                new EmptyBorder(28, 28, 28, 28)
            )
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        addFormRow(form, gbc, 0, "Full Name");
        nameField = makeTextField();
        addFormField(form, gbc, 1, nameField);

        addFormRow(form, gbc, 2, "Password (min 4 characters)");
        passwordField = makePasswordField();
        addFormField(form, gbc, 3, passwordField);

        addFormRow(form, gbc, 4, "Confirm Password");
        confirmPasswordField = makePasswordField();
        addFormField(form, gbc, 5, confirmPasswordField);

        addFormRow(form, gbc, 6, "Opening Balance (₹)");
        initialBalanceField = makeTextField();
        addFormField(form, gbc, 7, initialBalanceField);

        gbc.gridy = 8;
        gbc.insets = new Insets(12, 0, 4, 0);
        statusLabel = new JLabel(" ", SwingConstants.CENTER);
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(248, 113, 113));
        form.add(statusLabel, gbc);

        gbc.gridy = 9;
        gbc.insets = new Insets(4, 0, 10, 0);
        JButton registerBtn = makePrimaryButton("Create Account");
        registerBtn.addActionListener(e -> handleRegister());
        form.add(registerBtn, gbc);

        gbc.gridy = 10;
        gbc.insets = new Insets(4, 0, 0, 0);
        JButton backBtn = makeSecondaryButton("← Back to Login");
        backBtn.addActionListener(e -> goBack());
        form.add(backBtn, gbc);

        root.add(form, BorderLayout.CENTER);

        JLabel footer = new JLabel("© 2024 SecureBank", SwingConstants.CENTER);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footer.setForeground(new Color(71, 85, 105));
        footer.setBorder(new EmptyBorder(14, 0, 14, 0));
        footer.setBackground(new Color(15, 23, 42));
        footer.setOpaque(true);
        root.add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void handleRegister() {
        String name    = nameField.getText().trim();
        String pass    = new String(passwordField.getPassword());
        String confirm = new String(confirmPasswordField.getPassword());
        String balStr  = initialBalanceField.getText().trim();

        if (name.isEmpty() || pass.isEmpty() || confirm.isEmpty() || balStr.isEmpty()) {
            showError("All fields are required.");
            return;
        }
        if (!Utils.isValidName(name)) {
            showError("Name must contain letters and spaces only.");
            return;
        }
        if (!Utils.isValidPassword(pass)) {
            showError("Password must be at least 4 characters.");
            return;
        }
        if (!pass.equals(confirm)) {
            showError("Passwords do not match.");
            return;
        }
        if (!Utils.isValidAmount(balStr)) {
            showError("Enter a valid opening balance (> 0).");
            return;
        }

        double initialBalance = Utils.parseAmount(balStr);

        try {
            Account newAccount = bank.createAccount(name, pass, initialBalance);
            JOptionPane.showMessageDialog(this,
                "Account created successfully!\n\n" +
                "Your Account Number: " + newAccount.getAccountNumber() + "\n" +
                "Please save this number — you need it to login.\n\n" +
                "Initial Balance: ₹" + Utils.formatCurrency(initialBalance),
                "Account Created",
                JOptionPane.INFORMATION_MESSAGE);
            goBack();
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        } catch (IOException ex) {
            showError("Failed to save account. Please try again.\n(" + ex.getMessage() + ")");
        }
    }

    private void goBack() {
        loginGUI.showLogin();
        dispose();
    }

    private void showError(String msg) {
        statusLabel.setForeground(new Color(248, 113, 113));
        statusLabel.setText(msg);
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String labelText) {
        gbc.gridy = row;
        gbc.insets = (row == 0) ? new Insets(0, 0, 4, 0) : new Insets(12, 0, 4, 0);
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        lbl.setForeground(new Color(203, 213, 225));
        panel.add(lbl, gbc);
    }

    private void addFormField(JPanel panel, GridBagConstraints gbc, int row, JComponent field) {
        gbc.gridy = row;
        gbc.insets = new Insets(0, 0, 0, 0);
        panel.add(field, gbc);
    }

    private JTextField makeTextField() {
        JTextField f = new JTextField();
        f.setFont(new Font("SansSerif", Font.PLAIN, 13));
        f.setBackground(new Color(51, 65, 85));
        f.setForeground(Color.WHITE);
        f.setCaretColor(new Color(250, 204, 21));
        f.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(new Color(71, 85, 105)),
            new EmptyBorder(7, 10, 7, 10)
        ));
        return f;
    }

    private JPasswordField makePasswordField() {
        JPasswordField f = new JPasswordField();
        f.setFont(new Font("SansSerif", Font.PLAIN, 13));
        f.setBackground(new Color(51, 65, 85));
        f.setForeground(Color.WHITE);
        f.setCaretColor(new Color(250, 204, 21));
        f.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(new Color(71, 85, 105)),
            new EmptyBorder(7, 10, 7, 10)
        ));
        return f;
    }

    private JButton makePrimaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setBackground(new Color(250, 204, 21));
        btn.setForeground(new Color(15, 23, 42));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 40));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(new Color(234, 179, 8)); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(new Color(250, 204, 21)); }
        });
        return btn;
    }

    private JButton makeSecondaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        btn.setBackground(new Color(51, 65, 85));
        btn.setForeground(new Color(203, 213, 225));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 36));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(new Color(71, 85, 105)); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(new Color(51, 65, 85)); }
        });
        return btn;
    }
}