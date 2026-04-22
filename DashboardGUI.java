package banking_system;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.List;

public class DashboardGUI extends JFrame {

    private final Bank bank;
    private Account account;
    private final LoginGUI loginGUI;

    private JLabel nameLabel;
    private JLabel accNumLabel;
    private JLabel balanceLabel;
    private JTextArea transactionArea;
    private JLabel feedbackLabel;

    public DashboardGUI(Bank bank, Account account, LoginGUI loginGUI) {
        this.bank     = bank;
        this.account  = account;
        this.loginGUI = loginGUI;
        initUI();
    }

    private void initUI() {
        setTitle("SecureBank — Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(780, 660);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(new Color(15, 23, 42));
        setContentPane(root);

        root.add(buildTopBar(), BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 16, 0));
        centerPanel.setBackground(new Color(15, 23, 42));
        centerPanel.setBorder(new EmptyBorder(16, 20, 16, 20));
        centerPanel.add(buildLeftPanel());
        centerPanel.add(buildRightPanel());
        root.add(centerPanel, BorderLayout.CENTER);

        feedbackLabel = new JLabel(" ", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        feedbackLabel.setForeground(new Color(148, 163, 184));
        feedbackLabel.setBackground(new Color(15, 23, 42));
        feedbackLabel.setOpaque(true);
        feedbackLabel.setBorder(new EmptyBorder(8, 0, 8, 0));
        root.add(feedbackLabel, BorderLayout.SOUTH);

        refreshUI();
        setVisible(true);
    }

    private JPanel buildTopBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(new Color(30, 41, 59));
        bar.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel logo = new JLabel("🏦  SecureBank");
        logo.setFont(new Font("Serif", Font.BOLD, 22));
        logo.setForeground(new Color(250, 204, 21));
        bar.add(logo, BorderLayout.WEST);

        JButton logoutBtn = new JButton("Logout  ⏻");
        logoutBtn.setFont(new Font("SansSerif", Font.BOLD, 12));
        logoutBtn.setBackground(new Color(239, 68, 68));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorderPainted(false);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> handleLogout());
        logoutBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { logoutBtn.setBackground(new Color(220, 38, 38)); }
            public void mouseExited(MouseEvent e)  { logoutBtn.setBackground(new Color(239, 68, 68)); }
        });
        bar.add(logoutBtn, BorderLayout.EAST);
        return bar;
    }

    private JPanel buildLeftPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 14));
        panel.setBackground(new Color(15, 23, 42));

        JPanel card = new JPanel(new GridLayout(4, 1, 0, 6));
        card.setBackground(new Color(30, 41, 59));
        card.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 65, 85)),
            new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel cardTitle = new JLabel("Account Overview");
        cardTitle.setFont(new Font("SansSerif", Font.BOLD, 13));
        cardTitle.setForeground(new Color(148, 163, 184));

        nameLabel = new JLabel();
        nameLabel.setFont(new Font("Serif", Font.BOLD, 20));
        nameLabel.setForeground(Color.WHITE);

        accNumLabel = new JLabel();
        accNumLabel.setFont(new Font("Monospaced", Font.PLAIN, 13));
        accNumLabel.setForeground(new Color(148, 163, 184));

        balanceLabel = new JLabel();
        balanceLabel.setFont(new Font("Serif", Font.BOLD, 28));
        balanceLabel.setForeground(new Color(250, 204, 21));

        card.add(cardTitle);
        card.add(nameLabel);
        card.add(accNumLabel);
        card.add(balanceLabel);
        panel.add(card, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel(new GridLayout(4, 1, 0, 10));
        btnPanel.setBackground(new Color(15, 23, 42));

        JButton depositBtn  = makeActionButton("💰  Deposit Money",     new Color(34, 197, 94));
        JButton withdrawBtn = makeActionButton("💸  Withdraw Money",    new Color(239, 68, 68));
        JButton balanceBtn  = makeActionButton("📊  Check Balance",     new Color(59, 130, 246));
        JButton historyBtn  = makeActionButton("📋  View Transactions", new Color(168, 85, 247));

        depositBtn.addActionListener(e  -> handleDeposit());
        withdrawBtn.addActionListener(e -> handleWithdraw());
        balanceBtn.addActionListener(e  -> handleCheckBalance());
        historyBtn.addActionListener(e  -> refreshTransactions());

        btnPanel.add(depositBtn);
        btnPanel.add(withdrawBtn);
        btnPanel.add(balanceBtn);
        btnPanel.add(historyBtn);

        panel.add(btnPanel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildRightPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(new Color(15, 23, 42));

        JLabel title = new JLabel("Transaction History");
        title.setFont(new Font("SansSerif", Font.BOLD, 14));
        title.setForeground(new Color(203, 213, 225));
        title.setBorder(new EmptyBorder(0, 0, 6, 0));
        panel.add(title, BorderLayout.NORTH);

        transactionArea = new JTextArea();
        transactionArea.setEditable(false);
        transactionArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        transactionArea.setBackground(new Color(30, 41, 59));
        transactionArea.setForeground(new Color(203, 213, 225));
        transactionArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        transactionArea.setLineWrap(false);

        JScrollPane scroll = new JScrollPane(transactionArea);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(51, 65, 85)));
        scroll.getViewport().setBackground(new Color(30, 41, 59));
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private void handleDeposit() {
        String input = JOptionPane.showInputDialog(this,
            "Enter deposit amount (₹):", "Deposit Money", JOptionPane.PLAIN_MESSAGE);
        if (input == null) return;
        if (!Utils.isValidAmount(input)) {
            showFeedback("⚠ Invalid amount. Enter a positive number.", false);
            return;
        }
        double amount = Utils.parseAmount(input);
        try {
            bank.deposit(account.getAccountNumber(), amount);
            refreshAccount();
            showFeedback("✓ Deposited ₹" + Utils.formatCurrency(amount) + " successfully.", true);
            refreshTransactions();
        } catch (IllegalArgumentException ex) {
            showFeedback("⚠ " + ex.getMessage(), false);
        } catch (IOException ex) {
            showFeedback("⚠ Failed to save: " + ex.getMessage(), false);
        }
    }

    private void handleWithdraw() {
        String input = JOptionPane.showInputDialog(this,
            "Enter withdrawal amount (₹):", "Withdraw Money", JOptionPane.PLAIN_MESSAGE);
        if (input == null) return;
        if (!Utils.isValidAmount(input)) {
            showFeedback("⚠ Invalid amount. Enter a positive number.", false);
            return;
        }
        double amount = Utils.parseAmount(input);
        try {
            bank.withdraw(account.getAccountNumber(), amount);
            refreshAccount();
            showFeedback("✓ Withdrew ₹" + Utils.formatCurrency(amount) + " successfully.", true);
            refreshTransactions();
        } catch (IllegalArgumentException ex) {
            showFeedback("⚠ " + ex.getMessage(), false);
        } catch (IOException ex) {
            showFeedback("⚠ Failed to save: " + ex.getMessage(), false);
        }
    }

    private void handleCheckBalance() {
        JOptionPane.showMessageDialog(this,
            "Account Holder: " + account.getName() + "\n" +
            "Account Number: " + account.getAccountNumber() + "\n\n" +
            "Current Balance: ₹" + Utils.formatCurrency(account.getBalance()),
            "Balance Inquiry",
            JOptionPane.INFORMATION_MESSAGE);
        showFeedback("Balance checked for account " + account.getAccountNumber(), true);
    }

    private void handleLogout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            loginGUI.showLogin();
            dispose();
        }
    }

    private void refreshAccount() {
        Account updated = bank.getAccount(account.getAccountNumber());
        if (updated != null) account = updated;
        refreshUI();
    }

    private void refreshUI() {
        nameLabel.setText(account.getName());
        accNumLabel.setText("Account No:  " + account.getAccountNumber());
        balanceLabel.setText("₹ " + Utils.formatCurrency(account.getBalance()));
        refreshTransactions();
    }

    private void refreshTransactions() {
        List<Transaction> txns = account.getTransactions();
        if (txns == null || txns.isEmpty()) {
            transactionArea.setText("No transactions yet.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-21s %-16s %12s %14s%n",
            "Timestamp", "Type", "Amount (₹)", "Balance (₹)"));
        sb.append("─".repeat(66)).append("\n");
        for (int i = txns.size() - 1; i >= 0; i--) {
            Transaction t = txns.get(i);
            sb.append(String.format("%-21s %-16s %12.2f %14.2f%n",
                t.getTimestamp(), t.getType(), t.getAmount(), t.getBalanceAfter()));
        }
        transactionArea.setText(sb.toString());
        transactionArea.setCaretPosition(0);
        showFeedback("Showing " + txns.size() + " transaction(s).", true);
    }

    private void showFeedback(String message, boolean success) {
        feedbackLabel.setForeground(success
            ? new Color(74, 222, 128)
            : new Color(248, 113, 113));
        feedbackLabel.setText(message);
    }

    private JButton makeActionButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(new EmptyBorder(0, 16, 0, 0));
        btn.setPreferredSize(new Dimension(0, 48));
        Color darker = color.darker();
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(darker); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(color); }
        });
        return btn;
    }
}