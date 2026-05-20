package gui;

import service.BankService;

import javax.swing.*;
import java.awt.*;

public class TransactionFrame extends JFrame {

    private JTextField txtAccountNumber;
    private JTextField txtToAccount;
    private JTextField txtAmount;

    private JComboBox<String> cmbTransactionType;

    private JTextArea txtDisplay;
    private JLabel lblSelectedCustomer;

    private JButton btnAddTransaction;
    private JButton btnBack;

    private BankService bankService;

    public TransactionFrame(BankService bankService) {

        this.bankService = bankService;

        setTitle("Banking Management System - Transaction Management");
        setSize(820, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(235, 245, 255));

        JLabel lblTitle = new JLabel("Transaction Management");
        lblTitle.setBounds(230, 20, 420, 40);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitle.setForeground(new Color(25, 70, 140));
        add(lblTitle);

        lblSelectedCustomer = new JLabel("Selected Customer : None");
        lblSelectedCustomer.setBounds(220, 65, 500, 30);
        lblSelectedCustomer.setFont(new Font("Arial", Font.BOLD, 18));
        lblSelectedCustomer.setForeground(new Color(192, 57, 43));
        add(lblSelectedCustomer);

        JPanel panel = new JPanel();
        panel.setBounds(70, 110, 660, 230);
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(52, 152, 219), 3));
        add(panel);

        JLabel lblAccNo = new JLabel("From Account:");
        lblAccNo.setBounds(40, 30, 150, 30);
        lblAccNo.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(lblAccNo);

        txtAccountNumber = new JTextField();
        txtAccountNumber.setBounds(220, 30, 300, 30);
        panel.add(txtAccountNumber);

        JLabel lblToAcc = new JLabel("To Account:");
        lblToAcc.setBounds(40, 75, 150, 30);
        lblToAcc.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(lblToAcc);

        txtToAccount = new JTextField();
        txtToAccount.setBounds(220, 75, 300, 30);
        panel.add(txtToAccount);

        JLabel lblAmount = new JLabel("Amount:");
        lblAmount.setBounds(40, 120, 150, 30);
        lblAmount.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(lblAmount);

        txtAmount = new JTextField();
        txtAmount.setBounds(220, 120, 300, 30);
        panel.add(txtAmount);

        JLabel lblType = new JLabel("Transaction Type:");
        lblType.setBounds(40, 165, 150, 30);
        lblType.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(lblType);

        String[] types = {
                "Deposit",
                "Withdraw",
                "Transfer"
        };

        cmbTransactionType = new JComboBox<>(types);
        cmbTransactionType.setBounds(220, 165, 300, 30);
        panel.add(cmbTransactionType);

        btnAddTransaction = new JButton("Add Transaction");
        btnAddTransaction.setBounds(210, 370, 190, 45);
        btnAddTransaction.setBackground(new Color(46, 204, 113));
        btnAddTransaction.setForeground(Color.WHITE);
        btnAddTransaction.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnAddTransaction);

        btnBack = new JButton("⬅ Back");
        btnBack.setBounds(430, 370, 140, 45);
        btnBack.setBackground(new Color(44, 62, 80));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnBack);

        txtDisplay = new JTextArea();
        txtDisplay.setEditable(false);
        txtDisplay.setFont(new Font("Consolas", Font.PLAIN, 14));
        txtDisplay.setBackground(new Color(255, 255, 240));

        JScrollPane scrollPane = new JScrollPane(txtDisplay);
        scrollPane.setBounds(70, 450, 660, 100);
        add(scrollPane);

        btnAddTransaction.addActionListener(e -> addTransaction());

        btnBack.addActionListener(e -> {
            DashboardFrame dashboard = new DashboardFrame(bankService);
            dashboard.setVisible(true);
            this.dispose();
        });
    }

    public TransactionFrame(BankService bankService, String selectedCustomer) {

        this(bankService);

        lblSelectedCustomer.setText("Selected Customer : " + selectedCustomer);

        txtDisplay.setText(
                "Selected customer is ready for transaction.\n\n"
                        + selectedCustomer
        );
    }

    public TransactionFrame() {
        this(new BankService());
    }

    private void addTransaction() {

        try {
            String fromAcc = txtAccountNumber.getText().trim();
            String toAcc = txtToAccount.getText().trim();
            String amountText = txtAmount.getText().trim();

            if (fromAcc.isEmpty() || amountText.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Error! Please fill account number and amount.",
                        "Transaction Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            double amount = Double.parseDouble(amountText);

            String transactionType =
                    cmbTransactionType.getSelectedItem().toString();

            boolean success;

            if (transactionType.equals("Deposit")) {

                success = bankService.deposit(fromAcc, amount);

            } else if (transactionType.equals("Withdraw")) {

                success = bankService.withdraw(fromAcc, amount);

            } else {

                if (toAcc.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Error! Please enter To Account for transfer.",
                            "Transaction Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                success = bankService.transfer(fromAcc, toAcc, amount);
            }

            if (success) {
                JOptionPane.showMessageDialog(this,
                        "Transaction Successfully Completed!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                txtDisplay.setText(
                        "Transaction Successfully Completed!\n\n"
                                + "Type: " + transactionType
                                + "\nFrom Account: " + fromAcc
                                + "\nTo Account: "
                                + (transactionType.equals("Transfer") ? toAcc : "N/A")
                                + "\nAmount: " + amount
                );

                clearFields();

            } else {
                JOptionPane.showMessageDialog(this,
                        "Transaction Error! Check account number, balance or amount.",
                        "Transaction Error",
                        JOptionPane.ERROR_MESSAGE);

                txtDisplay.setText("Transaction Error!");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Transaction Error! Invalid input.",
                    "Transaction Error",
                    JOptionPane.ERROR_MESSAGE);

            txtDisplay.setText("Transaction Error! Invalid input.");
        }
    }

    private void clearFields() {
        txtAccountNumber.setText("");
        txtToAccount.setText("");
        txtAmount.setText("");
        cmbTransactionType.setSelectedIndex(0);
    }
}