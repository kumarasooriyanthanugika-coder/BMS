package gui;

import javax.swing.*;
import java.awt.*;
import service.BankService;

public class DashboardFrame extends JFrame {

    private JButton btnManageAccounts;
    private JButton btnCustomerQueue;
    private JButton btnHistory;
    private JButton btnSearch;
    private JButton btnRefresh;
    private JButton btnLogout;

    private JLabel lblAccountCount;
    private JLabel lblTransactionCount;
    private JLabel lblQueueCount;
    private JLabel lblPriorityCount;

    private BankService bankService;

    public DashboardFrame(BankService bankService) {

        this.bankService = bankService;

        setTitle("Banking Management System - Dashboard");
        setSize(950, 660);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(235, 245, 255));

        JPanel leftPanel = new JPanel();
        leftPanel.setBounds(0, 0, 250, 660);
        leftPanel.setLayout(null);
        leftPanel.setBackground(new Color(25, 55, 100));
        add(leftPanel);

        JLabel lblMenu = new JLabel("BANK SYSTEM");
        lblMenu.setBounds(45, 35, 180, 35);
        lblMenu.setFont(new Font("Arial", Font.BOLD, 22));
        lblMenu.setForeground(Color.WHITE);
        leftPanel.add(lblMenu);

        btnManageAccounts = menuButton("Manage Accounts", 105);
        btnCustomerQueue = menuButton("Customer Queue", 165);
        btnHistory = menuButton("Transaction History", 225);
        btnSearch = menuButton("Search Account", 285);
        btnRefresh = menuButton("Refresh Dashboard", 345);
        btnLogout = menuButton("Logout", 500);

        leftPanel.add(btnManageAccounts);
        leftPanel.add(btnCustomerQueue);
        leftPanel.add(btnHistory);
        leftPanel.add(btnSearch);
        leftPanel.add(btnRefresh);
        leftPanel.add(btnLogout);

        JLabel lblTitle = new JLabel("Dashboard Overview");
        lblTitle.setBounds(320, 35, 400, 40);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 30));
        lblTitle.setForeground(new Color(25, 55, 100));
        add(lblTitle);

        lblAccountCount =
                createCard("Total Accounts", 310, 120,
                        new Color(52, 152, 219));

        lblTransactionCount =
                createCard("Total Transactions", 610, 120,
                        new Color(46, 204, 113));

        lblQueueCount =
                createCard("Pending Queue", 310, 320,
                        new Color(155, 89, 182));

        lblPriorityCount =
                createCard("VIP Requests", 610, 320,
                        new Color(230, 126, 34));

        updateDashboardCounts();

        btnManageAccounts.addActionListener(e -> {
            new AccountFrame(bankService).setVisible(true);
            this.dispose();
        });

        btnCustomerQueue.addActionListener(e -> {
            new CustomerQueueFrame(bankService).setVisible(true);
            this.dispose();
        });

        btnHistory.addActionListener(e -> {
            new HistoryFrame(bankService).setVisible(true);
            this.dispose();
        });

        btnSearch.addActionListener(e -> {
            new SearchFrame(bankService).setVisible(true);
            this.dispose();
        });

        btnRefresh.addActionListener(e -> {
            updateDashboardCounts();
            JOptionPane.showMessageDialog(this,
                    "Dashboard Refreshed Successfully!");
        });

        btnLogout.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {

                new LoginFrame().setVisible(true);
                this.dispose();
            }
        });
    }

    public DashboardFrame() {
        this(new BankService());
    }

    private JButton menuButton(String text, int y) {

        JButton button = new JButton(text);
        button.setBounds(25, y, 200, 42);
        button.setBackground(new Color(52, 152, 219));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private JLabel createCard(String title, int x, int y, Color color) {

        JPanel card = new JPanel();
        card.setBounds(x, y, 250, 150);
        card.setLayout(null);
        card.setBackground(color);
        card.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
        add(card);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setBounds(30, 20, 200, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setForeground(Color.WHITE);
        card.add(lblTitle);

        JLabel lblCount = new JLabel("0");
        lblCount.setBounds(95, 65, 100, 50);
        lblCount.setFont(new Font("Arial", Font.BOLD, 38));
        lblCount.setForeground(Color.WHITE);
        card.add(lblCount);

        return lblCount;
    }

    private void updateDashboardCounts() {

        lblAccountCount.setText(
                String.valueOf(bankService.getTotalAccounts()));

        lblTransactionCount.setText(
                String.valueOf(bankService.getTotalTransactions()));

        lblQueueCount.setText(
                String.valueOf(bankService.getPendingTransactions()));

        lblPriorityCount.setText(
                String.valueOf(bankService.getPriorityRequestCount()));
    }
}