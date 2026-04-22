package banking_system;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class LoginGUI extends JFrame {

    private final Bank bank;
    private JTextField accountField;
    private JPasswordField passwordField;
    private JLabel statusLabel;

    public LoginGUI(Bank bank) {
        this.bank = bank;
        initUI();
    }

    private void initUI() {
        setTitle("SecureBank — Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(460, 520);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(15, 23, 42));
        setContentPane(mainPanel);

        JPanel headerPanel = new JPanel(new GridLayout(2, 1, 0, 6));
        headerPanel.setBackground(new Color(15, 23, 42));
        headerPanel.setBorder(new EmptyBorder(40, 40, 20, 40));

        JLabel bankIcon = new JLabel("🏦 SecureBank", SwingConstants.CENTER);
        bankIcon.setFont(new Font("Serif", Font.BOLD, 32));
        bankIcon.setForeground(new Color(250, 204, 21));

        JLabel subtitle = new JLabel("Your trusted banking partner", SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(new Color(148, 163, 184));

        headerPanel.add(bankIcon);
        headerPanel.add(subtitle);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(30, 41, 59));
        formPanel.setBorder(new CompoundBorder(
            new EmptyBorder(0, 30, 0, 30),
            new CompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85), 1),
                new EmptyBorder(30, 30, 30, 30)
            )
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        gbc.gridy = 0;
        formPanel.add(createLabel("Account Number"), gbc);
        gbc.gridy = 1;
        accountField = createTextField("Enter your account number");
        formPanel.add(accountField, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(16, 0, 6, 0);
        formPanel.add(createLabel("Password"), gbc);
        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.gridy = 3;
        passwordField = new JPasswordField();
        stylePasswordField(passwordField);
        formPanel.add(passwordField, gbc);

        gbc.gridy = 4;
        gbc.insets = new Insets(10, 0, 10, 0);
        statusLabel = new JLabel(" ", SwingConstants.CENTER);
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(248, 113, 113));
        formPanel.add(statusLabel, gbc);

        gbc.gridy = 5;
        gbc.insets = new Insets(4, 0, 8, 0);
        JButton loginBtn = createPrimaryButton("Login");
        loginBtn.addActionListener(e -> handleLogin());
        formPanel.add(loginBtn, gbc);

        gbc.gridy = 6;
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(51, 65, 85));
        formPanel.add(sep, gbc);

        gbc.gridy = 7;
        gbc.insets = new Insets(8, 0, 0, 0);
        JButton registerBtn = createSecondaryButton("Create New Account");
        registerBtn.addActionListener(e -> openRegister());
        formPanel.add(registerBtn, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        JLabel footer = new JLabel("© 2024 SecureBank  •  All rights reserved", SwingConstants.CENTER);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footer.setForeground(new Color(71, 85, 105));
        footer.setBorder(new EmptyBorder(16, 0, 16, 0));
        footer.setBackground(new Color(15, 23, 42));
        footer.setOpaque(true);
        mainPanel.add(footer, BorderLayout.SOUTH);

        passwordField.addActionListener(e -> handleLogin());
        setVisible(true);
    }

    private void handleLogin() {
        String accountNum = accountField.getText().trim();
        String password   = new String(passwordField.getPassword());

        if (accountNum.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please fill in all fields.");
            return;
        }

        Account account = bank.authenticate(accountNum, password);

        if (account != null) {
            statusLabel.setForeground(new Color(74, 222, 128));
            statusLabel.setText("Login successful! Redirecting...");
            passwordField.setText("");
            Timer timer = new Timer(600, e -> {
                new DashboardGUI(bank, account, this);
                setVisible(false);
            });
            timer.setRepeats(false);
            timer.start();
        } else {
            statusLabel.setForeground(new Color(248, 113, 113));
            statusLabel.setText("Invalid account number or password.");
            passwordField.setText("");
        }
    }

    private void openRegister() {
        new RegisterGUI(bank, this);
        setVisible(false);
    }

    public void showLogin() {
        accountField.setText("");
        passwordField.setText("");
        statusLabel.setText(" ");
        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        lbl.setForeground(new Color(203, 213, 225));
        return lbl;
    }

    private JTextField createTextField(String placeholder) {
        JTextField field = new JTextField();
        field.setFont(new Font("Monospaced", Font.PLAIN, 14));
        field.setBackground(new Color(51, 65, 85));
        field.setForeground(Color.WHITE);
        field.setCaretColor(new Color(250, 204, 21));
        field.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(new Color(71, 85, 105), 1),
            new EmptyBorder(8, 10, 8, 10)
        ));
        return field;
    }

    private void stylePasswordField(JPasswordField field) {
        field.setFont(new Font("Monospaced", Font.PLAIN, 14));
        field.setBackground(new Color(51, 65, 85));
        field.setForeground(Color.WHITE);
        field.setCaretColor(new Color(250, 204, 21));
        field.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(new Color(71, 85, 105), 1),
            new EmptyBorder(8, 10, 8, 10)
        ));
    }

    private JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setBackground(new Color(250, 204, 21));
        btn.setForeground(new Color(15, 23, 42));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 42));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(new Color(234, 179, 8)); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(new Color(250, 204, 21)); }
        });
        return btn;
    }

    private JButton createSecondaryButton(String text) {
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