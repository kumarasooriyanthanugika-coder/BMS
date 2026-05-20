package gui;

import service.BankService;
import javax.swing.*;
import java.awt.*;

public class HistoryFrame extends JFrame {

    private JTextArea txtHistory;
    private JButton btnViewHistory, btnUndo, btnClear, btnBack;
    private BankService bankService;

    public HistoryFrame(BankService bankService) {
        this.bankService = bankService;

        setTitle("Banking Management System - Transaction History");
        setSize(780, 580);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 238, 255));

        JLabel lblTitle = new JLabel("Transaction History & Undo");
        lblTitle.setBounds(200, 20, 420, 40);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitle.setForeground(new Color(90, 40, 130));
        add(lblTitle);

        JPanel panel = new JPanel();
        panel.setBounds(50, 80, 670, 310);
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(120, 80, 180), 3));
        add(panel);

        txtHistory = new JTextArea();
        txtHistory.setEditable(false);
        txtHistory.setFont(new Font("Consolas", Font.PLAIN, 14));
        txtHistory.setBackground(new Color(255, 252, 240));
        txtHistory.setForeground(new Color(40, 40, 40));

        JScrollPane scrollPane = new JScrollPane(txtHistory);
        panel.add(scrollPane, BorderLayout.CENTER);

        btnViewHistory = new JButton("View History");
        btnViewHistory.setBounds(70, 415, 140, 40);
        btnViewHistory.setBackground(new Color(52, 152, 219));
        btnViewHistory.setForeground(Color.WHITE);
        btnViewHistory.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnViewHistory);

        btnUndo = new JButton("Undo Last");
        btnUndo.setBounds(230, 415, 140, 40);
        btnUndo.setBackground(new Color(231, 76, 60));
        btnUndo.setForeground(Color.WHITE);
        btnUndo.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnUndo);

        btnClear = new JButton("Clear");
        btnClear.setBounds(390, 415, 140, 40);
        btnClear.setBackground(new Color(46, 204, 113));
        btnClear.setForeground(Color.WHITE);
        btnClear.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnClear);

        btnBack = new JButton("⬅ Back");
        btnBack.setBounds(550, 415, 150, 40);
        btnBack.setBackground(new Color(44, 62, 80));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Arial", Font.BOLD, 16));
        btnBack.setFocusPainted(false);
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.setBorder(BorderFactory.createLineBorder(new Color(155, 89, 182), 3));
        add(btnBack);

        btnViewHistory.addActionListener(e -> {
            txtHistory.setText(bankService.viewTransactionHistory());
        });

        btnUndo.addActionListener(e -> {
            var transaction = bankService.undoLastTransaction();

            if (transaction != null) {
                txtHistory.setText("Undo Successful!\n\nRemoved Transaction:\n"
                        + transaction.toString()
                        + "\n\nUpdated History:\n"
                        + bankService.viewTransactionHistory());
            } else {
                txtHistory.setText("No transaction available to undo.");
            }
        });

        btnClear.addActionListener(e -> txtHistory.setText(""));

        btnBack.addActionListener(e -> {
            DashboardFrame dashboard = new DashboardFrame();
            dashboard.setVisible(true);
            this.dispose();
        });
    }

    public HistoryFrame() {
        this(new BankService());
    }
}